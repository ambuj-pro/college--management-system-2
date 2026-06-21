package com.college.controller;

import com.college.model.Admission;
import com.college.service.AdmissionService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admissions")
public class AdmissionController {
    private final AdmissionService service;
    public AdmissionController(AdmissionService service) { this.service = service; }
    @GetMapping
    public String admissions(Model model){
        model.addAttribute("admission", new Admission());
        model.addAttribute("admissions", service.listAll());
        return "admission";
    }
    @GetMapping("/apply")
    public String applyForm(Model model){ model.addAttribute("admission", new Admission()); return "admissions/form"; }
    @PostMapping("/save")
    public String save(@Valid @ModelAttribute("admission") Admission a, BindingResult result){
        if (result.hasErrors()) {
            return "admissions/form";
        }
        service.save(a);
        return "redirect:/admissions/apply?success";
    }
}
