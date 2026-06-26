package com.loan.service.processor;

import com.loan.entity.LoanApplication;
import com.loan.enums.LoanProvider;

public interface LoanProcessor {

    LoanProvider supportedProvider();

    LoanProcessingResult process(LoanApplication application);
}
