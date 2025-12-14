package com.example.onboarding.service;

import com.example.onboarding.model.AccessLevel;
import com.example.onboarding.model.UserAccount;
import com.example.onboarding.repository.UserAccountRepository;
import jakarta.transaction.Transactional;
import java.util.List;
import java.util.Optional;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class UserService {

    private final UserAccountRepository repository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserAccountRepository repository, PasswordEncoder passwordEncoder) {
        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
    }

    public Optional<UserAccount> authenticate(String username, String rawPassword) {
        return repository.findByUsername(username)
                .filter(user -> passwordEncoder.matches(rawPassword, user.getPasswordHash()));
    }

    public List<UserAccount> findAll() {
        return repository.findAll();
    }

    public UserAccount createUser(String username, String rawPassword, AccessLevel accessLevel, String firstName, String lastName) {
        UserAccount user = new UserAccount();
        user.setUsername(username);
        user.setPasswordHash(passwordEncoder.encode(rawPassword));
        user.setAccessLevel(accessLevel);
        user.setFirstName(firstName);
        user.setLastName(lastName);
        return repository.save(user);
    }

    public void resetPassword(Long userId, String newPassword) {
        repository.findById(userId).ifPresent(user -> {
            user.setPasswordHash(passwordEncoder.encode(newPassword));
            repository.save(user);
        });
    }

    public void updateAccessLevel(Long userId, AccessLevel accessLevel) {
        repository.findById(userId).ifPresent(user -> {
            user.setAccessLevel(accessLevel);
            repository.save(user);
        });
    }

    public boolean usernameExists(String username) {
        return repository.findByUsername(username).isPresent();
    }
}
