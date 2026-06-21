package com.college.service;

import com.college.model.Result;
import com.college.repository.ResultRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class ResultService {
    private final ResultRepository repo;
    public ResultService(ResultRepository repo) { this.repo = repo; }
    public List<Result> listAll() { return repo.findAllByOrderByIdDesc(); }
    public Result get(Long id) { return repo.findById(id).orElse(null); }
    public Result save(Result r) { return repo.save(r); }
    public void delete(Long id) { repo.deleteById(id); }
    public List<Result> findByStudentIdAndCourse(Long studentId, String course) {
        return repo.findByStudentIdAndCourseIgnoreCaseOrderByIdDesc(studentId, course);
    }
    public List<Result> findByStudentIdAndCourseAndDob(Long studentId, String course, LocalDate dob) {
        return repo.findByStudentIdAndCourseIgnoreCaseAndStudent_DobOrderByIdDesc(studentId, course, dob);
    }
}
