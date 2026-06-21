package com.college.controller;

import com.college.model.Result;
import com.college.service.ResultService;
import com.college.service.StudentService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/admin/results")
public class ResultController {
    private final ResultService resultService;
    private final StudentService studentService;

    public ResultController(ResultService resultService, StudentService studentService) {
        this.resultService = resultService;
        this.studentService = studentService;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("results", resultService.listAll());
        return "results/list";
    }

    @GetMapping("/add")
    public String addForm(Model model) {
        addFormData(model, new Result());
        return "results/form";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute Result result) {
        resultService.save(result);
        return "redirect:/admin/results?saved";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {
        Result result = resultService.get(id);
        if (result == null) {
            return "redirect:/admin/results?missing";
        }
        addFormData(model, result);
        return "results/form";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        resultService.delete(id);
        return "redirect:/admin/results?deleted";
    }

    private void addFormData(Model model, Result result) {
        model.addAttribute("result", result);
        model.addAttribute("students", studentService.listAll());
    }
}
