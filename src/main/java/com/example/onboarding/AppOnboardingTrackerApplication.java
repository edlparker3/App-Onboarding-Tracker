package com.example.onboarding;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import javafx.application.Application;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class AppOnboardingTrackerApplication {

    public static void main(String[] args) {
        configureJavaFxCache();
        Application.launch(OnboardingTrackerFxApplication.class, args);
    }

    private static void configureJavaFxCache() {
        String home = System.getProperty("user.home", System.getProperty("user.dir"));
        Path cacheDir = Path.of(home, "Downloads", "javafx-cache");
        try {
            Files.createDirectories(cacheDir);
            System.setProperty("javafx.cachedir", cacheDir.toAbsolutePath().toString());
        } catch (IOException ex) {
            System.err.println("Unable to prepare JavaFX cache directory: " + ex.getMessage());
        }
    }
}
