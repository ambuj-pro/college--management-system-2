package com.college.service;

import com.college.model.Admission;
import com.college.repository.AdmissionRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AdmissionService {
    private final AdmissionRepository repo;
    public AdmissionService(AdmissionRepository repo) { this.repo = repo; }
    public List<Admission> listAll() { return repo.findAll(); }
    public Admission get(Long id) { return repo.findById(id).orElse(null); }
    public Admission save(Admission a) { return repo.save(a); }
    public void delete(Long id) { repo.deleteById(id); }
}
