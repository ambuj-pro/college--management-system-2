package com.college.service;

import com.college.model.Student;
import com.college.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {
    private final StudentRepository repo;
    public StudentService(StudentRepository repo) { this.repo = repo; }

    public List<Student> listAll() { return repo.findAll(); }
    public Student get(Long id) { return repo.findById(id).orElse(null); }
    public Student save(Student s) { return repo.save(s); }
    public void delete(Long id) { repo.deleteById(id); }
}
