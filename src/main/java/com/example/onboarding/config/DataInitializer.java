package com.example.onboarding.config;

import com.example.onboarding.model.AccessLevel;
import com.example.onboarding.model.UserAccount;
import com.example.onboarding.repository.UserAccountRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer {

    @Bean
    @Order(1)
    CommandLineRunner seedDatabase(UserAccountRepository users,
                                   PasswordEncoder passwordEncoder) {
        return args -> {
            boolean hadExistingUsers = users.count() > 0;
            ensureUserExists(users, passwordEncoder, "admin", "test123", AccessLevel.ADMIN, "System", "Administrator");
            if (!hadExistingUsers) {
                ensureUserExists(users, passwordEncoder, "analyst", "analyst123", AccessLevel.READ_ONLY, "Data", "Analyst");
            }
        };
    }

    private void ensureUserExists(UserAccountRepository users,
                                  PasswordEncoder passwordEncoder,
                                  String username,
                                  String defaultPassword,
                                  AccessLevel accessLevel,
                                  String firstName,
                                  String lastName) {
        users.findByUsername(username).ifPresentOrElse(existing -> {
            if (existing.getAccessLevel() != accessLevel) {
                existing.setAccessLevel(accessLevel);
                users.save(existing);
            }
        }, () -> users.save(new UserAccount(
                username,
                passwordEncoder.encode(defaultPassword),
                accessLevel,
                firstName,
                lastName
        )));
    }
}
