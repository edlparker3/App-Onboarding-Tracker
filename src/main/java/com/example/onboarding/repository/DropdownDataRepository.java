package com.example.onboarding.repository;

import com.example.onboarding.model.DropdownData;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DropdownDataRepository extends JpaRepository<DropdownData, Long> {
    List<DropdownData> findByDataNameOrderByDataValueAsc(String dataName);
}
