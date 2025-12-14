package com.example.onboarding.service;

import com.example.onboarding.model.RaidLogEntry;
import com.example.onboarding.repository.RaidLogRepository;
import jakarta.transaction.Transactional;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class RaidLogService {

    private final RaidLogRepository repository;

    public RaidLogService(RaidLogRepository repository) {
        this.repository = repository;
    }

    public List<RaidLogEntry> findAll() {
        return repository.findAll();
    }

    public Optional<RaidLogEntry> findById(Long id) {
        return repository.findById(id);
    }

    public RaidLogEntry save(RaidLogEntry entry) {
        return repository.save(entry);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
