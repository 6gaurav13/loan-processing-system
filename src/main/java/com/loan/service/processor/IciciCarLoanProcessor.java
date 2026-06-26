package com.loan.service.processor;

import com.loan.entity.LoanApplication;
import com.loan.enums.LoanProvider;
import com.loan.enums.LoanStatus;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class IciciCarLoanProcessor implements LoanProcessor {

    private static final BigDecimal MIN_CAR_LOAN_AMOUNT = new BigDecimal("50000");

    @Override
    public LoanProvider supportedProvider() {
        return LoanProvider.ICICI;
    }

    @Override
    public LoanProcessingResult process(LoanApplication application) {
        if (application.getLoanAmount().compareTo(MIN_CAR_LOAN_AMOUNT) < 0) {
            return new LoanProcessingResult(
                    LoanStatus.FAILED,
                    "ICICI car loan rejected: amount below minimum of 50,000",
                    "Loan amount below ICICI car loan minimum"
            );
        }

        return new LoanProcessingResult(
                LoanStatus.SUCCESS,
                "ICICI car loan approved for application " + application.getApplicationId(),
                null
        );
    }
}
