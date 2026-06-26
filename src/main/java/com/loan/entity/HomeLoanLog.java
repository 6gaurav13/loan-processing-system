package com.loan.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "home_loan_logs")
public class HomeLoanLog {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "application_id", nullable = false)
    private String applicationId;

    @Column(name = "log_level", nullable = false, length = 20)
    private String logLevel;

    @Column(name = "message", nullable = false, columnDefinition = "TEXT")
    private String message;

    @Column(name = "provider", nullable = false, length = 20)
    private String provider;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    public HomeLoanLog() {
    }

    private HomeLoanLog(Builder builder) {
        this.id = builder.id;
        this.applicationId = builder.applicationId;
        this.logLevel = builder.logLevel;
        this.message = builder.message;
        this.provider = builder.provider;
        this.createdAt = builder.createdAt;
    }

    public static Builder builder() {
        return new Builder();
    }

    @PrePersist
    void onCreate() {
        createdAt = LocalDateTime.now();
    }

    public UUID getId() {
        return id;
    }

    public String getApplicationId() {
        return applicationId;
    }

    public String getLogLevel() {
        return logLevel;
    }

    public String getMessage() {
        return message;
    }

    public String getProvider() {
        return provider;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public static final class Builder {
        private UUID id;
        private String applicationId;
        private String logLevel;
        private String message;
        private String provider;
        private LocalDateTime createdAt;

        public Builder applicationId(String applicationId) {
            this.applicationId = applicationId;
            return this;
        }

        public Builder logLevel(String logLevel) {
            this.logLevel = logLevel;
            return this;
        }

        public Builder message(String message) {
            this.message = message;
            return this;
        }

        public Builder provider(String provider) {
            this.provider = provider;
            return this;
        }

        public HomeLoanLog build() {
            return new HomeLoanLog(this);
        }
    }
}
