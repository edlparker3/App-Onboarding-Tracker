package com.example.onboarding.repository;

import com.example.onboarding.model.ApplicationOnboardingRecord;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ApplicationOnboardingRepository extends JpaRepository<ApplicationOnboardingRecord, Long> {
}
