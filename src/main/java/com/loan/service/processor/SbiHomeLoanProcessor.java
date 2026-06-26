package com.loan.service.processor;

import com.loan.entity.LoanApplication;
import com.loan.enums.LoanProvider;
import com.loan.enums.LoanStatus;
import org.springframework.stereotype.Component;

@Component
public class SbiHomeLoanProcessor implements LoanProcessor {

    @Override
    public LoanProvider supportedProvider() {
        return LoanProvider.SBI;
    }

    @Override
    public LoanProcessingResult process(LoanApplication application) {
        if (application.getTenureMonths() > 360) {
            return new LoanProcessingResult(
                    LoanStatus.FAILED,
                    "SBI home loan rejected: tenure exceeds 360 months",
                    "Tenure exceeds SBI home loan limit"
            );
        }

        return new LoanProcessingResult(
                LoanStatus.SUCCESS,
                "SBI home loan approved for application " + application.getApplicationId(),
                null
        );
    }
}
