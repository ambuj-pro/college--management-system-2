package com.college.service;

import com.college.model.Department;
import com.college.repository.DepartmentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DepartmentService {
    private final DepartmentRepository repo;
    public DepartmentService(DepartmentRepository repo) { this.repo = repo; }
    public List<Department> listAll() { return repo.findAll(); }
    public Department get(Long id) { return repo.findById(id).orElse(null); }
    public Department save(Department d) { return repo.save(d); }
    public void delete(Long id) { repo.deleteById(id); }
}
