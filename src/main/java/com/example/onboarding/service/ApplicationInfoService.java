package com.example.onboarding.service;

import com.example.onboarding.model.ApplicationInfo;
import com.example.onboarding.repository.ApplicationInfoRepository;
import jakarta.transaction.Transactional;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class ApplicationInfoService {

    private final ApplicationInfoRepository repository;

    public ApplicationInfoService(ApplicationInfoRepository repository) {
        this.repository = repository;
    }

    public List<ApplicationInfo> findAll() {
        return repository.findAll();
    }

    public Optional<ApplicationInfo> findById(Long id) {
        return repository.findById(id);
    }

    public Optional<ApplicationInfo> itapExists(String itapid) {
        return repository.findByitapid(itapid);
    }

    public ApplicationInfo save(ApplicationInfo info) {
        return repository.save(info);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
