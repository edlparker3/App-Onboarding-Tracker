package com.example.onboarding.service;

import com.example.onboarding.model.OnboardingRecord;
import com.example.onboarding.repository.OnboardingRecordRepository;
import jakarta.transaction.Transactional;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class OnboardingRecordService {

    private final OnboardingRecordRepository repository;

    public OnboardingRecordService(OnboardingRecordRepository repository) {
        this.repository = repository;
    }

    public List<OnboardingRecord> findAll() {
        return repository.findAll();
    }

    public Optional<OnboardingRecord> findById(String itap) {
        return repository.findById(itap);
    }

    public OnboardingRecord save(OnboardingRecord record) {
        return repository.save(record);
    }

    public void delete(String itap) {
        repository.deleteById(itap);
    }
}
