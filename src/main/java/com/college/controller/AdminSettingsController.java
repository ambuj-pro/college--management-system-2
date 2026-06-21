package com.college.controller;

import com.college.model.Admin;
import com.college.repository.AdminRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.security.Principal;

@Controller
@RequestMapping("/admin")
public class AdminSettingsController {

    private final AdminRepository adminRepository;
    private final PasswordEncoder passwordEncoder;

    public AdminSettingsController(AdminRepository adminRepository, PasswordEncoder passwordEncoder) {
        this.adminRepository = adminRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @GetMapping("/change-password")
    public String changePasswordForm() {
        return "admin/change-password";
    }

    @PostMapping("/change-password")
    public String changePassword(@RequestParam String oldPassword,
                                 @RequestParam String newPassword,
                                 Principal principal,
                                 Model model) {
        var opt = adminRepository.findByUsername(principal.getName());
        if (opt.isEmpty()) {
            model.addAttribute("error", "User not found");
            return "admin/change-password";
        }
        Admin admin = opt.get();
        if (!passwordEncoder.matches(oldPassword, admin.getPassword())) {
            model.addAttribute("error", "Current password is incorrect");
            return "admin/change-password";
        }
        admin.setPassword(passwordEncoder.encode(newPassword));
        adminRepository.save(admin);
        model.addAttribute("success", "Password changed successfully");
        return "admin/change-password";
    }
}
