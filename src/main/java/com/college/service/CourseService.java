package com.college.service;

import com.college.model.Course;
import com.college.repository.CourseRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseService {
    private final CourseRepository repo;
    public CourseService(CourseRepository repo) { this.repo = repo; }
    public List<Course> listAll() { return repo.findAll(); }
    public Course get(Long id) { return repo.findById(id).orElse(null); }
    public Course save(Course c) { return repo.save(c); }
    public void delete(Long id) { repo.deleteById(id); }
}
