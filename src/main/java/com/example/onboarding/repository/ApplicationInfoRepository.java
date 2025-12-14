package com.example.onboarding.repository;

import com.example.onboarding.model.ApplicationInfo;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ApplicationInfoRepository extends JpaRepository<ApplicationInfo, Long> {
    Optional<ApplicationInfo> findByitapid(String itapid);
}
