package com.loan.service.logging;

import com.loan.enums.LoanType;
import com.loan.exception.LoanProcessingException;
import org.springframework.stereotype.Component;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

@Component
public class LoanLoggingStrategyFactory {

    private final Map<LoanType, LoanLoggingStrategy> strategies;

    public LoanLoggingStrategyFactory(List<LoanLoggingStrategy> strategyList) {
        this.strategies = new EnumMap<>(LoanType.class);
        for (LoanLoggingStrategy strategy : strategyList) {
            strategies.put(strategy.supportedLoanType(), strategy);
        }
    }

    public LoanLoggingStrategy getStrategy(LoanType loanType) {
        LoanLoggingStrategy strategy = strategies.get(loanType);
        if (strategy == null) {
            throw new LoanProcessingException("No logging strategy registered for loan type: " + loanType);
        }
        return strategy;
    }
}
