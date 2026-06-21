package com.college.controller;

import com.college.model.ContactMessage;
import com.college.service.ContactMessageService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
public class ContactController {
    private final ContactMessageService service;
    public ContactController(ContactMessageService service) { this.service = service; }

    @GetMapping("/contact")
    public String contactForm(Model model){ model.addAttribute("message", new ContactMessage()); return "contact"; }

    @PostMapping("/contact/send")
    public String send(@Valid @ModelAttribute("message") ContactMessage message, BindingResult result){
        if (result.hasErrors()) {
            return "contact";
        }
        service.save(message);
        return "redirect:/contact?sent";
    }
}
