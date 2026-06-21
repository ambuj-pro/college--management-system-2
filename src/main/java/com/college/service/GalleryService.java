package com.college.service;

import com.college.model.Gallery;
import com.college.repository.GalleryRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GalleryService {
    private final GalleryRepository repo;
    public GalleryService(GalleryRepository repo) { this.repo = repo; }
    public List<Gallery> listAll() { return repo.findAll(); }
    public Gallery get(Long id) { return repo.findById(id).orElse(null); }
    public Gallery save(Gallery g) { return repo.save(g); }
    public void delete(Long id) { repo.deleteById(id); }
}
