package com.college.service;

import com.college.model.Teacher;
import com.college.repository.TeacherRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TeacherService {
    private final TeacherRepository repo;
    public TeacherService(TeacherRepository repo) { this.repo = repo; }
    public List<Teacher> listAll() { return repo.findAll(); }
    public Teacher get(Long id) { return repo.findById(id).orElse(null); }
    public Teacher save(Teacher t) { return repo.save(t); }
    public void delete(Long id) { repo.deleteById(id); }
}
