package com.loan.dto;

import com.loan.enums.LoanProvider;
import com.loan.enums.LoanStatus;
import com.loan.enums.LoanType;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class LoanNotificationEvent {

    private String applicationId;
    private LoanType loanType;
    private LoanProvider provider;
    private LoanStatus status;
    private String applicantName;
    private String applicantEmail;
    private BigDecimal loanAmount;
    private String message;
    private LocalDateTime processedAt;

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

    public LoanStatus getStatus() {
        return status;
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

    public String getMessage() {
        return message;
    }

    public LocalDateTime getProcessedAt() {
        return processedAt;
    }

    public static final class Builder {
        private final LoanNotificationEvent event = new LoanNotificationEvent();

        public Builder applicationId(String applicationId) {
            event.applicationId = applicationId;
            return this;
        }

        public Builder loanType(LoanType loanType) {
            event.loanType = loanType;
            return this;
        }

        public Builder provider(LoanProvider provider) {
            event.provider = provider;
            return this;
        }

        public Builder status(LoanStatus status) {
            event.status = status;
            return this;
        }

        public Builder applicantName(String applicantName) {
            event.applicantName = applicantName;
            return this;
        }

        public Builder applicantEmail(String applicantEmail) {
            event.applicantEmail = applicantEmail;
            return this;
        }

        public Builder loanAmount(BigDecimal loanAmount) {
            event.loanAmount = loanAmount;
            return this;
        }

        public Builder message(String message) {
            event.message = message;
            return this;
        }

        public Builder processedAt(LocalDateTime processedAt) {
            event.processedAt = processedAt;
            return this;
        }

        public LoanNotificationEvent build() {
            return event;
        }
    }
}
