package com.example.onboarding.config;

import com.example.onboarding.model.AccessLevel;
import com.example.onboarding.model.OnboardingRecord;
import com.example.onboarding.model.UserAccount;
import com.example.onboarding.repository.OnboardingRecordRepository;
import com.example.onboarding.repository.UserAccountRepository;
import java.util.List;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer {

    @Bean
    @Order(1)
    CommandLineRunner seedDatabase(OnboardingRecordRepository records,
                                   UserAccountRepository users,
                                   PasswordEncoder passwordEncoder) {
        return args -> {
            if (records.count() == 0) {
                List.of(
                        new OnboardingRecord("ITAP-100", "Customer Billing Portal", "2024-05", "In Progress", "Integration"),
                        new OnboardingRecord("ITAP-200", "Fraud Insights", "2024-06", "Planning", "Discovery"),
                        new OnboardingRecord("ITAP-300", "Payments Core", "2024-08", "Blocked", "Security Review")
                ).forEach(records::save);
            }

            if (users.count() == 0) {
                UserAccount admin = new UserAccount(
                        "admin",
                        passwordEncoder.encode("test123"),
                        AccessLevel.ADMIN
                );
                users.save(admin);

                UserAccount analyst = new UserAccount(
                        "analyst",
                        passwordEncoder.encode("analyst123"),
                        AccessLevel.READ_ONLY
                );
                users.save(analyst);
            }
        };
    }
}
