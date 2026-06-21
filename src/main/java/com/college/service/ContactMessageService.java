package com.college.service;

import com.college.model.ContactMessage;
import com.college.repository.ContactMessageRepository;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Sort;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ContactMessageService {
    private final ContactMessageRepository repo;
    private final SmsNotificationService smsNotificationService;

    public ContactMessageService(ContactMessageRepository repo, SmsNotificationService smsNotificationService) {
        this.repo = repo;
        this.smsNotificationService = smsNotificationService;
    }

    public List<ContactMessage> listAll() { return repo.findAll(Sort.by(Sort.Direction.DESC, "sentAt")); }
    public ContactMessage get(Long id) { return repo.findById(id).orElse(null); }

    public ContactMessage save(ContactMessage m) {
        if (m.getSentAt()==null) m.setSentAt(LocalDateTime.now());
        ContactMessage saved = repo.save(m);
        smsNotificationService.sendComplaintAlert(saved);
        return saved;
    }

    public void delete(Long id) { repo.deleteById(id); }
}
