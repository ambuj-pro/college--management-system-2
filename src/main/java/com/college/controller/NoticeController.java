package com.college.controller;

import com.college.model.Notice;
import com.college.service.NoticeService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@Controller
@RequestMapping("/admin/notices")
public class NoticeController {
    private final NoticeService service;
    public NoticeController(NoticeService service) { this.service = service; }
    @GetMapping
    public String list(Model model){ model.addAttribute("notices", service.listAll()); return "notices/list"; }
    @GetMapping("/add")
    public String add(Model model){ model.addAttribute("notice", new Notice()); return "notices/form"; }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {
        Notice notice = service.get(id);
        if (notice == null) {
            return "redirect:/admin/notices?missing";
        }
        model.addAttribute("notice", notice);
        return "notices/form";
    }

    @PostMapping("/save")
    public String save(@Valid @ModelAttribute("notice") Notice n, BindingResult result){
        if (result.hasErrors()) {
            return "notices/form";
        }
        if (n.getDate() == null) {
            n.setDate(LocalDate.now());
        }
        service.save(n);
        return "redirect:/admin/notices?saved";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "redirect:/admin/notices?deleted";
    }
}
