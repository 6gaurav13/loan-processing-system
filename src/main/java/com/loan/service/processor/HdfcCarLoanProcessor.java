package com.loan.service.processor;

import com.loan.entity.LoanApplication;
import com.loan.enums.LoanProvider;
import com.loan.enums.LoanStatus;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class HdfcCarLoanProcessor implements LoanProcessor {

    private static final BigDecimal MAX_CAR_LOAN_AMOUNT = new BigDecimal("5000000");

    @Override
    public LoanProvider supportedProvider() {
        return LoanProvider.HDFC;
    }

    @Override
    public LoanProcessingResult process(LoanApplication application) {
        if (application.getLoanAmount().compareTo(MAX_CAR_LOAN_AMOUNT) > 0) {
            return new LoanProcessingResult(
                    LoanStatus.FAILED,
                    "HDFC car loan rejected: amount exceeds maximum limit of 50,00,000",
                    "Loan amount exceeds HDFC car loan limit"
            );
        }

        if (application.getTenureMonths() > 84) {
            return new LoanProcessingResult(
                    LoanStatus.FAILED,
                    "HDFC car loan rejected: tenure exceeds 84 months",
                    "Tenure exceeds HDFC car loan limit"
            );
        }

        return new LoanProcessingResult(
                LoanStatus.SUCCESS,
                "HDFC car loan approved for application " + application.getApplicationId(),
                null
        );
    }
}
