package com.loan.dto;

import com.loan.enums.LoanProvider;
import com.loan.enums.LoanStatus;
import com.loan.enums.LoanType;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class LoanApplicationResponse {

    private String applicationId;
    private LoanType loanType;
    private LoanProvider provider;
    private String applicantName;
    private String applicantEmail;
    private BigDecimal loanAmount;
    private Integer tenureMonths;
    private LoanStatus status;
    private String failureReason;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public static Builder builder() {
        return new Builder();
    }

    public String getApplicationId() {
        return applicationId;
    }

    public LoanType getLoanType() {
        return loanType;
    }

    public LoanProvider getProvider() {
        return provider;
    }

    public String getApplicantName() {
        return applicantName;
    }

    public String getApplicantEmail() {
        return applicantEmail;
    }

    public BigDecimal getLoanAmount() {
        return loanAmount;
    }

    public Integer getTenureMonths() {
        return tenureMonths;
    }

    public LoanStatus getStatus() {
        return status;
    }

    public String getFailureReason() {
        return failureReason;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public static final class Builder {
        private final LoanApplicationResponse response = new LoanApplicationResponse();

        public Builder applicationId(String applicationId) {
            response.applicationId = applicationId;
            return this;
        }

        public Builder loanType(LoanType loanType) {
            response.loanType = loanType;
            return this;
        }

        public Builder provider(LoanProvider provider) {
            response.provider = provider;
            return this;
        }

        public Builder applicantName(String applicantName) {
            response.applicantName = applicantName;
            return this;
        }

        public Builder applicantEmail(String applicantEmail) {
            response.applicantEmail = applicantEmail;
            return this;
        }

        public Builder loanAmount(BigDecimal loanAmount) {
            response.loanAmount = loanAmount;
            return this;
        }

        public Builder tenureMonths(Integer tenureMonths) {
            response.tenureMonths = tenureMonths;
            return this;
        }

        public Builder status(LoanStatus status) {
            response.status = status;
            return this;
        }

        public Builder failureReason(String failureReason) {
            response.failureReason = failureReason;
            return this;
        }

        public Builder createdAt(LocalDateTime createdAt) {
            response.createdAt = createdAt;
            return this;
        }

        public Builder updatedAt(LocalDateTime updatedAt) {
            response.updatedAt = updatedAt;
            return this;
        }

        public LoanApplicationResponse build() {
            return response;
        }
    }
}
