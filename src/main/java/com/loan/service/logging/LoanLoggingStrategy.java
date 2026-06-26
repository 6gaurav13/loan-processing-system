package com.loan.service.logging;

import com.loan.entity.LoanApplication;
import com.loan.enums.LoanType;

public interface LoanLoggingStrategy {

    LoanType supportedLoanType();

    void log(LoanApplication application, String level, String message);
}
