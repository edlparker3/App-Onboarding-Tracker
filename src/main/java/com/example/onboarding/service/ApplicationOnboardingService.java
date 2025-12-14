package com.example.onboarding.service;

import com.example.onboarding.repository.ApplicationOnboardingRepository;
import com.example.onboarding.model.ApplicationOnboardingRecord;
import jakarta.transaction.Transactional;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class ApplicationOnboardingService {

    private final ApplicationOnboardingRepository repository;

    public ApplicationOnboardingService(ApplicationOnboardingRepository repository) {
        this.repository = repository;
    }

    public List<ApplicationOnboardingRecord> findAll() {
        return repository.findAll();
    }

    public Optional<ApplicationOnboardingRecord> findById(Long appId) {
        return repository.findById(appId);
    }

    public ApplicationOnboardingRecord save(ApplicationOnboardingRecord record) {
        return repository.save(record);
    }

    public void delete(Long appId) {
        repository.deleteById(appId);
    }
}
