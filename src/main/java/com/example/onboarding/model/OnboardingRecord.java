package com.example.onboarding.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "onboarding_records")
public class OnboardingRecord {

    @Id
    @NotBlank
    @Column(name = "itap", nullable = false, unique = true)
    private String itap;

    @NotBlank
    @Column(name = "application_name", nullable = false)
    private String applicationName;

    @NotBlank
    @Column(name = "release_month", nullable = false)
    private String releaseMonth;

    @NotBlank
    @Column(name = "onboarding_status", nullable = false)
    private String onboardingStatus;

    @NotBlank
    @Column(name = "onboarding_phase", nullable = false)
    private String onboardingPhase;

    public OnboardingRecord() {
    }

    public OnboardingRecord(String itap, String applicationName, String releaseMonth,
                             String onboardingStatus, String onboardingPhase) {
        this.itap = itap;
        this.applicationName = applicationName;
        this.releaseMonth = releaseMonth;
        this.onboardingStatus = onboardingStatus;
        this.onboardingPhase = onboardingPhase;
    }

    public String getItap() {
        return itap;
    }

    public void setItap(String itap) {
        this.itap = itap;
    }

    public String getApplicationName() {
        return applicationName;
    }

    public void setApplicationName(String applicationName) {
        this.applicationName = applicationName;
    }

    public String getReleaseMonth() {
        return releaseMonth;
    }

    public void setReleaseMonth(String releaseMonth) {
        this.releaseMonth = releaseMonth;
    }

    public String getOnboardingStatus() {
        return onboardingStatus;
    }

    public void setOnboardingStatus(String onboardingStatus) {
        this.onboardingStatus = onboardingStatus;
    }

    public String getOnboardingPhase() {
        return onboardingPhase;
    }

    public void setOnboardingPhase(String onboardingPhase) {
        this.onboardingPhase = onboardingPhase;
    }
}
