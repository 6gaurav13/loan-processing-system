package com.loan.enums;

import java.util.EnumSet;
import java.util.Set;

public enum LoanProvider {
    HDFC(LoanType.CAR_LOAN),
    ICICI(LoanType.CAR_LOAN),
    IDFC(LoanType.HOME_LOAN),
    SBI(LoanType.HOME_LOAN);

    private final LoanType loanType;

    LoanProvider(LoanType loanType) {
        this.loanType = loanType;
    }

    public LoanType getLoanType() {
        return loanType;
    }

    public static Set<LoanProvider> forLoanType(LoanType loanType) {
        return EnumSet.allOf(LoanProvider.class).stream()
                .filter(provider -> provider.loanType == loanType)
                .collect(java.util.stream.Collectors.toCollection(() -> EnumSet.noneOf(LoanProvider.class)));
    }
}
