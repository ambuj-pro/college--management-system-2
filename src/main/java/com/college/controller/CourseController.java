package com.college.controller;

import com.college.model.Course;
import com.college.service.CourseService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/courses-admin")
public class CourseController {
    private final CourseService service;
    public CourseController(CourseService service) { this.service = service; }
    @GetMapping
    public String list(Model model){ model.addAttribute("courses", service.listAll()); return "courses/list"; }
    @GetMapping("/add")
    public String addForm(Model model){ model.addAttribute("course", new Course()); return "courses/form"; }
    @PostMapping("/save")
    public String save(@Valid @ModelAttribute("course") Course c, BindingResult result){
        if (result.hasErrors()) {
            return "courses/form";
        }
        service.save(c);
        return "redirect:/courses-admin?saved";
    }
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model){
        Course course = service.get(id);
        if (course == null) {
            return "redirect:/courses-admin?missing";
        }
        model.addAttribute("course", course);
        return "courses/form";
    }
    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Long id){ service.delete(id); return "redirect:/courses-admin?deleted"; }
}
