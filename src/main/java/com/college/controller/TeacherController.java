package com.college.controller;

import com.college.model.Teacher;
import com.college.service.TeacherService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/teachers")
public class TeacherController {
    private final TeacherService service;
    public TeacherController(TeacherService service) { this.service = service; }
    @GetMapping
    public String list(Model model){ model.addAttribute("teachers", service.listAll()); return "teachers/list"; }
    @GetMapping("/add")
    public String addForm(Model model){ model.addAttribute("teacher", new Teacher()); return "teachers/form"; }
    @PostMapping("/save")
    public String save(@Valid @ModelAttribute("teacher") Teacher t, BindingResult result){
        if (result.hasErrors()) {
            return "teachers/form";
        }
        service.save(t);
        return "redirect:/teachers?saved";
    }
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model){
        Teacher teacher = service.get(id);
        if (teacher == null) {
            return "redirect:/teachers?missing";
        }
        model.addAttribute("teacher", teacher);
        return "teachers/form";
    }
    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Long id){ service.delete(id); return "redirect:/teachers?deleted"; }
}
