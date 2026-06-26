package com.loan.dto;

import java.util.List;

public class ApiErrorResponse {

    private int status;
    private String error;
    private String message;
    private List<String> details;
    private long timestamp;

    public static Builder builder() {
        return new Builder();
    }

    public int getStatus() {
        return status;
    }

    public String getError() {
        return error;
    }

    public String getMessage() {
        return message;
    }

    public List<String> getDetails() {
        return details;
    }

    public long getTimestamp() {
        return timestamp;
    }

    public static final class Builder {
        private final ApiErrorResponse response = new ApiErrorResponse();

        public Builder status(int status) {
            response.status = status;
            return this;
        }

        public Builder error(String error) {
            response.error = error;
            return this;
        }

        public Builder message(String message) {
            response.message = message;
            return this;
        }

        public Builder details(List<String> details) {
            response.details = details;
            return this;
        }

        public Builder timestamp(long timestamp) {
            response.timestamp = timestamp;
            return this;
        }

        public ApiErrorResponse build() {
            return response;
        }
    }
}
