package com.example.onboarding.repository;

import com.example.onboarding.model.OnboardingRecord;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OnboardingRecordRepository extends JpaRepository<OnboardingRecord, String> {
}
