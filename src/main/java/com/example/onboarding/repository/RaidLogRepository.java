package com.example.onboarding.repository;

import com.example.onboarding.model.RaidLogEntry;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RaidLogRepository extends JpaRepository<RaidLogEntry, Long> {
}
