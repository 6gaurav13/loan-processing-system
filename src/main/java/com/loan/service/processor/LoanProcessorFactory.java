package com.loan.service.processor;

import com.loan.enums.LoanProvider;
import com.loan.exception.LoanProcessingException;
import org.springframework.stereotype.Component;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

@Component
public class LoanProcessorFactory {

    private final Map<LoanProvider, LoanProcessor> processors;

    public LoanProcessorFactory(List<LoanProcessor> processorList) {
        this.processors = new EnumMap<>(LoanProvider.class);
        for (LoanProcessor processor : processorList) {
            processors.put(processor.supportedProvider(), processor);
        }
    }

    public LoanProcessor getProcessor(LoanProvider provider) {
        LoanProcessor processor = processors.get(provider);
        if (processor == null) {
            throw new LoanProcessingException("No processor registered for provider: " + provider);
        }
        return processor;
    }
}
