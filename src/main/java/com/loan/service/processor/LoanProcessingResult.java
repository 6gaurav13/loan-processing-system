package com.loan.service.processor;

import com.loan.entity.LoanApplication;
import com.loan.enums.LoanStatus;

public record LoanProcessingResult(
        LoanStatus status,
        String logMessage,
        String failureReason
) {
}
