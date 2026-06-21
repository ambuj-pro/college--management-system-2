package com.college.controller;

import com.college.model.Gallery;
import com.college.service.GalleryService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.StringUtils;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.time.LocalDate;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.Locale;
import java.util.Set;
import java.util.UUID;

@Controller
@RequestMapping("/admin/gallery")
public class GalleryController {
    private static final long MAX_FILE_SIZE_BYTES = 2 * 1024 * 1024;
    private static final Set<String> ALLOWED_EXTENSIONS = Set.of("jpg", "jpeg", "png");
    private static final Set<String> ALLOWED_CONTENT_TYPES = Set.of("image/jpeg", "image/png");

    private final GalleryService service;
    public GalleryController(GalleryService service) { this.service = service; }

    @GetMapping
    public String list(Model model){ model.addAttribute("items", service.listAll()); return "gallery-admin/list"; }

    @GetMapping("/add")
    public String addForm(Model model){ model.addAttribute("item", new Gallery()); return "gallery-admin/form"; }

    // Save gallery item when URL provided directly
    @PostMapping("/save")
    public String save(@Valid @ModelAttribute("item") Gallery g, BindingResult result){
        if (result.hasErrors()) {
            return "gallery-admin/form";
        }
        if (g.getUploadedAt() == null) {
            g.setUploadedAt(LocalDate.now());
        }
        service.save(g);
        return "redirect:/admin/gallery?saved";
    }

    // Save gallery item with uploaded file (photo/video)
    @PostMapping("/save-file")
    public String saveWithFile(@Valid @ModelAttribute("item") Gallery g,
                               BindingResult result,
                               @RequestParam("file") MultipartFile file,
                               Model model){
        if (result.hasErrors()) {
            return "gallery-admin/form";
        }

        if (file != null && !file.isEmpty()){
            String uploadError = validateImageFile(file);
            if (uploadError != null) {
                model.addAttribute("uploadError", uploadError);
                return "gallery-admin/form";
            }

            try {
                String extension = getExtension(file.getOriginalFilename());
                String filename = UUID.randomUUID() + "." + extension;

                Path uploadsDir = Paths.get("src", "main", "resources", "static", "uploads").toAbsolutePath().normalize();
                Files.createDirectories(uploadsDir);
                Files.copy(file.getInputStream(), uploadsDir.resolve(filename), StandardCopyOption.REPLACE_EXISTING);

                Path runtimeUploads = Paths.get("target", "classes", "static", "uploads").toAbsolutePath().normalize();
                Files.createDirectories(runtimeUploads);
                Files.copy(file.getInputStream(), runtimeUploads.resolve(filename), StandardCopyOption.REPLACE_EXISTING);

                g.setUrl("/uploads/" + filename);
                g.setType("photo");
            } catch (IOException e){
                model.addAttribute("uploadError", "File upload failed. Please try again.");
                return "gallery-admin/form";
            }
        } else if (!StringUtils.hasText(g.getUrl())) {
            model.addAttribute("uploadError", "Upload a JPG, JPEG, PNG file or enter an external URL.");
            return "gallery-admin/form";
        }
        if (g.getUploadedAt() == null) {
            g.setUploadedAt(LocalDate.now());
        }
        service.save(g);
        return "redirect:/admin/gallery?saved";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Long id){
        service.delete(id);
        return "redirect:/admin/gallery?deleted";
    }

    private String validateImageFile(MultipartFile file) {
        if (file.getSize() > MAX_FILE_SIZE_BYTES) {
            return "File size must be 2 MB or less.";
        }

        String contentType = file.getContentType();
        if (!ALLOWED_CONTENT_TYPES.contains(contentType)) {
            return "Only JPG, JPEG, and PNG files are allowed.";
        }

        String extension = getExtension(file.getOriginalFilename());
        if (!ALLOWED_EXTENSIONS.contains(extension)) {
            return "Only JPG, JPEG, and PNG files are allowed.";
        }
        return null;
    }

    private String getExtension(String originalFilename) {
        String filename = originalFilename == null ? "" : Paths.get(originalFilename).getFileName().toString();
        int dotIndex = filename.lastIndexOf('.');
        return dotIndex == -1 ? "" : filename.substring(dotIndex + 1).toLowerCase(Locale.ROOT);
    }
}
