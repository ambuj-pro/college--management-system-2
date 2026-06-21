package com.college.service;

import com.college.model.Fees;
import com.college.repository.FeesRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FeesService {
    private final FeesRepository repo;
    public FeesService(FeesRepository repo) { this.repo = repo; }
    public List<Fees> listAll() { return repo.findAll(); }
    public Fees get(Long id) { return repo.findById(id).orElse(null); }
    public Fees save(Fees f) { return repo.save(f); }
    public void delete(Long id) { repo.deleteById(id); }
}
