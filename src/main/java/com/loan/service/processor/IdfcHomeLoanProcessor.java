package com.loan.service.processor;

import com.loan.entity.LoanApplication;
import com.loan.enums.LoanProvider;
import com.loan.enums.LoanStatus;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class IdfcHomeLoanProcessor implements LoanProcessor {

    private static final BigDecimal MAX_HOME_LOAN_AMOUNT = new BigDecimal("100000000");

    @Override
    public LoanProvider supportedProvider() {
        return LoanProvider.IDFC;
    }

    @Override
    public LoanProcessingResult process(LoanApplication application) {
        if (application.getLoanAmount().compareTo(MAX_HOME_LOAN_AMOUNT) > 0) {
            return new LoanProcessingResult(
                    LoanStatus.FAILED,
                    "IDFC home loan rejected: amount exceeds maximum limit of 10,00,00,000",
                    "Loan amount exceeds IDFC home loan limit"
            );
        }

        if (application.getTenureMonths() < 60) {
            return new LoanProcessingResult(
                    LoanStatus.FAILED,
                    "IDFC home loan rejected: minimum tenure is 60 months",
                    "Tenure below IDFC home loan minimum"
            );
        }

        return new LoanProcessingResult(
                LoanStatus.SUCCESS,
                "IDFC home loan approved for application " + application.getApplicationId(),
                null
        );
    }
}
