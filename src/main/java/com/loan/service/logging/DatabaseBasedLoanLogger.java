package com.loan.service.logging;

import com.loan.entity.HomeLoanLog;
import com.loan.entity.LoanApplication;
import com.loan.enums.LoanType;
import com.loan.repository.HomeLoanLogRepository;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
public class DatabaseBasedLoanLogger implements LoanLoggingStrategy {

    private final HomeLoanLogRepository homeLoanLogRepository;

    public DatabaseBasedLoanLogger(HomeLoanLogRepository homeLoanLogRepository) {
        this.homeLoanLogRepository = homeLoanLogRepository;
    }

    @Override
    public LoanType supportedLoanType() {
        return LoanType.HOME_LOAN;
    }

    @Override
    @Transactional
    public void log(LoanApplication application, String level, String message) {
        HomeLoanLog logEntry = HomeLoanLog.builder()
                .applicationId(application.getApplicationId())
                .logLevel(level)
                .message(message)
                .provider(application.getProvider().name())
                .build();
        homeLoanLogRepository.save(logEntry);
    }
}
