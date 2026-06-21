package com.college.service;

import com.college.model.Admin;
import com.college.repository.AdminRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AdminService {
    private final AdminRepository repo;
    public AdminService(AdminRepository repo) { this.repo = repo; }
    public List<Admin> listAll() { return repo.findAll(); }
    public Admin get(Long id) { return repo.findById(id).orElse(null); }
    public Admin save(Admin a) { return repo.save(a); }
    public void delete(Long id) { repo.deleteById(id); }
    public Admin findByUsername(String username) { return repo.findByUsername(username).orElse(null); }
}
