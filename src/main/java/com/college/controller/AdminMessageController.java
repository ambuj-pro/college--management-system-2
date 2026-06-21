package com.college.controller;

import com.college.service.ContactMessageService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/admin/messages")
public class AdminMessageController {
    private final ContactMessageService contactMessageService;

    public AdminMessageController(ContactMessageService contactMessageService) {
        this.contactMessageService = contactMessageService;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("messages", contactMessageService.listAll());
        return "messages/list";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        contactMessageService.delete(id);
        return "redirect:/admin/messages?deleted";
    }
}
