package com.college.controller;

import com.college.model.Student;
import com.college.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/students")
public class StudentController {
    private final StudentService service;
    public StudentController(StudentService service) { this.service = service; }

    @GetMapping
    public String list(Model model){ model.addAttribute("students", service.listAll()); return "students/list"; }

    @GetMapping("/add")
    public String addForm(Model model){ model.addAttribute("student", new Student()); return "students/form"; }

    @PostMapping("/save")
    public String save(@Valid @ModelAttribute("student") Student student, BindingResult result){
        if (result.hasErrors()) {
            return "students/form";
        }
        service.save(student);
        return "redirect:/students?saved";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model){
        Student student = service.get(id);
        if (student == null) {
            return "redirect:/students?missing";
        }
        model.addAttribute("student", student);
        return "students/form";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Long id){ service.delete(id); return "redirect:/students?deleted"; }
}
