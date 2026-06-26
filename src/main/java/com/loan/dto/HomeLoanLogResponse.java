package com.loan.dto;

import java.time.LocalDateTime;

public class HomeLoanLogResponse {

    private String applicationId;
    private String logLevel;
    private String message;
    private String provider;
    private LocalDateTime createdAt;

    public static Builder builder() {
        return new Builder();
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
        private final HomeLoanLogResponse response = new HomeLoanLogResponse();

        public Builder applicationId(String applicationId) {
            response.applicationId = applicationId;
            return this;
        }

        public Builder logLevel(String logLevel) {
            response.logLevel = logLevel;
            return this;
        }

        public Builder message(String message) {
            response.message = message;
            return this;
        }

        public Builder provider(String provider) {
            response.provider = provider;
            return this;
        }

        public Builder createdAt(LocalDateTime createdAt) {
            response.createdAt = createdAt;
            return this;
        }

        public HomeLoanLogResponse build() {
            return response;
        }
    }
}
