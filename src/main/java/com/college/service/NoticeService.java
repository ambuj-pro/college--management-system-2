package com.college.service;

import com.college.model.Notice;
import com.college.repository.NoticeRepository;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NoticeService {
    private final NoticeRepository repo;
    public NoticeService(NoticeRepository repo) { this.repo = repo; }
    public List<Notice> listAll() { return repo.findAll(Sort.by(Sort.Direction.DESC, "date")); }
    public Notice get(Long id) { return repo.findById(id).orElse(null); }
    public Notice save(Notice n) { return repo.save(n); }
    public void delete(Long id) { repo.deleteById(id); }
}
