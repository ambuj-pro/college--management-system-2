package com.college.service;

import com.college.model.Admin;
import com.college.repository.AdminRepository;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

@Service
public class DatabaseUserDetailsService implements UserDetailsService {
    private final AdminRepository adminRepository;

    public DatabaseUserDetailsService(AdminRepository adminRepository) {
        this.adminRepository = adminRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Admin admin = adminRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

        String role = StringUtils.hasText(admin.getRole()) ? admin.getRole() : "ADMIN";
        role = role.startsWith("ROLE_") ? role.substring("ROLE_".length()) : role;

        return User.withUsername(admin.getUsername())
                .password(admin.getPassword())
                .roles(role)
                .build();
    }
}
