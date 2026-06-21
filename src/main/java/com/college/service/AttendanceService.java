package com.college.service;

import com.college.model.Attendance;
import com.college.repository.AttendanceRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AttendanceService {
    private final AttendanceRepository repo;
    public AttendanceService(AttendanceRepository repo) { this.repo = repo; }
    public List<Attendance> listAll() { return repo.findAll(); }
    public Attendance get(Long id) { return repo.findById(id).orElse(null); }
    public Attendance save(Attendance a) { return repo.save(a); }
    public void delete(Long id) { repo.deleteById(id); }
}
