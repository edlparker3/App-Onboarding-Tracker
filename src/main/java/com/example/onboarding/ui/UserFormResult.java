package com.example.onboarding.ui;

import com.example.onboarding.model.AccessLevel;

public record UserFormResult(String username, String password, AccessLevel accessLevel, String firstName, String lastName) {
}
