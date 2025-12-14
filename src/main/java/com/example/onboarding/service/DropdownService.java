package com.example.onboarding.service;

import com.example.onboarding.repository.DropdownDataRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class DropdownService {

    private final DropdownDataRepository repository;

    public DropdownService(DropdownDataRepository repository) {
        this.repository = repository;
    }

    public List<String> findValues(String dataName) {
        return repository.findByDataNameOrderByDataValueAsc(dataName)
                .stream()
                .map(entry -> entry.getDataValue())
                .toList();
    }
}
