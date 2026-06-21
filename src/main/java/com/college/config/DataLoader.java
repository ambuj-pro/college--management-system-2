package com.college.config;

import com.college.model.Admin;
import com.college.repository.AdminRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

@Component
public class DataLoader implements CommandLineRunner {
    private final AdminRepository adminRepo;
    private final PasswordEncoder passwordEncoder;
    private final String adminUsername;
    private final String adminPassword;

    public DataLoader(AdminRepository adminRepo,
                      PasswordEncoder passwordEncoder,
                      @Value("${app.admin.username}") String adminUsername,
                      @Value("${app.admin.password}") String adminPassword) {
        this.adminRepo = adminRepo;
        this.passwordEncoder = passwordEncoder;
        this.adminUsername = adminUsername;
        this.adminPassword = adminPassword;
    }

    @Override
    public void run(String... args) {
        var existing = adminRepo.findByUsername(adminUsername);
        if (existing.isEmpty()) {
            Admin admin = new Admin();
            admin.setUsername(adminUsername);
            admin.setPassword(passwordEncoder.encode(adminPassword));
            admin.setRole("ADMIN");
            adminRepo.save(admin);
            System.out.println("Default admin user created: username=" + adminUsername + " password configured from APP_ADMIN_PASSWORD");
            return;
        }

        Admin admin = existing.get();
        boolean changed = false;
        if (!StringUtils.hasText(admin.getRole())) {
            admin.setRole("ADMIN");
            changed = true;
        }
        if (StringUtils.hasText(admin.getPassword()) && !isBcryptHash(admin.getPassword())) {
            admin.setPassword(passwordEncoder.encode(admin.getPassword()));
            changed = true;
            System.out.println("Existing admin password was converted to BCrypt hash.");
        }
        if (changed) {
            adminRepo.save(admin);
        }
    }

    private boolean isBcryptHash(String value) {
        return value.startsWith("$2a$") || value.startsWith("$2b$") || value.startsWith("$2y$");
    }
}
