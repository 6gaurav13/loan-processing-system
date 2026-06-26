package com.loan.service;

import com.loan.dto.HomeLoanLogResponse;
import com.loan.dto.LoanApplicationRequest;
import com.loan.dto.LoanApplicationResponse;
import com.loan.entity.HomeLoanLog;
import com.loan.entity.LoanApplication;
import com.loan.enums.LoanProvider;
import com.loan.enums.LoanStatus;
import com.loan.enums.LoanType;
import com.loan.exception.LoanProcessingException;
import com.loan.exception.ResourceNotFoundException;
import com.loan.repository.HomeLoanLogRepository;
import com.loan.repository.LoanApplicationRepository;
import com.loan.service.logging.LoanLoggingStrategy;
import com.loan.service.logging.LoanLoggingStrategyFactory;
import com.loan.service.notification.LoanNotificationProducer;
import com.loan.service.processor.LoanProcessingResult;
import com.loan.service.processor.LoanProcessor;
import com.loan.service.processor.LoanProcessorFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class LoanApplicationService {

    private final LoanApplicationRepository loanApplicationRepository;
    private final HomeLoanLogRepository homeLoanLogRepository;
    private final LoanProcessorFactory loanProcessorFactory;
    private final LoanLoggingStrategyFactory loggingStrategyFactory;
    private final LoanNotificationProducer notificationProducer;

    public LoanApplicationService(LoanApplicationRepository loanApplicationRepository,
                                  HomeLoanLogRepository homeLoanLogRepository,
                                  LoanProcessorFactory loanProcessorFactory,
                                  LoanLoggingStrategyFactory loggingStrategyFactory,
                                  LoanNotificationProducer notificationProducer) {
        this.loanApplicationRepository = loanApplicationRepository;
        this.homeLoanLogRepository = homeLoanLogRepository;
        this.loanProcessorFactory = loanProcessorFactory;
        this.loggingStrategyFactory = loggingStrategyFactory;
        this.notificationProducer = notificationProducer;
    }

    @Transactional
    public LoanApplicationResponse submitApplication(LoanApplicationRequest request) {
        validateProviderForLoanType(request.getLoanType(), request.getProvider());

        LoanApplication application = LoanApplication.builder()
                .loanType(request.getLoanType())
                .provider(request.getProvider())
                .applicantName(request.getApplicantName())
                .applicantEmail(request.getApplicantEmail())
                .loanAmount(request.getLoanAmount())
                .tenureMonths(request.getTenureMonths())
                .status(LoanStatus.SUBMITTED)
                .build();

        LoanApplication saved = loanApplicationRepository.save(application);
        logEvent(saved, "INFO", "Loan application submitted");

        return toResponse(saved);
    }

    @Transactional
    public LoanApplicationResponse processApplication(String applicationId) {
        LoanApplication application = findApplicationOrThrow(applicationId);

        if (application.getStatus() == LoanStatus.SUCCESS || application.getStatus() == LoanStatus.FAILED) {
            throw new LoanProcessingException("Application already processed with status: " + application.getStatus());
        }

        application.setStatus(LoanStatus.PROCESSING);
        loanApplicationRepository.save(application);
        logEvent(application, "INFO", "Loan processing started");

        LoanProcessor processor = loanProcessorFactory.getProcessor(application.getProvider());
        LoanProcessingResult result = processor.process(application);

        application.setStatus(result.status());
        application.setFailureReason(result.failureReason());
        LoanApplication processed = loanApplicationRepository.save(application);

        logEvent(processed, result.status() == LoanStatus.SUCCESS ? "INFO" : "ERROR", result.logMessage());
        notificationProducer.publish(processed, result.logMessage());

        return toResponse(processed);
    }

    @Transactional(readOnly = true)
    public LoanApplicationResponse getApplication(String applicationId) {
        return toResponse(findApplicationOrThrow(applicationId));
    }

    @Transactional(readOnly = true)
    public List<LoanApplicationResponse> getApplications(LoanType loanType, LoanStatus status) {
        List<LoanApplication> applications;
        if (loanType != null && status != null) {
            applications = loanApplicationRepository.findAll().stream()
                    .filter(app -> app.getLoanType() == loanType && app.getStatus() == status)
                    .toList();
        } else if (loanType != null) {
            applications = loanApplicationRepository.findByLoanType(loanType);
        } else if (status != null) {
            applications = loanApplicationRepository.findByStatus(status);
        } else {
            applications = loanApplicationRepository.findAll();
        }
        return applications.stream().map(this::toResponse).toList();
    }

    @Transactional(readOnly = true)
    public List<LoanProvider> getProviders(LoanType loanType) {
        return LoanProvider.forLoanType(loanType).stream().toList();
    }

    @Transactional(readOnly = true)
    public List<HomeLoanLogResponse> getHomeLoanLogs(String applicationId) {
        findApplicationOrThrow(applicationId);
        return homeLoanLogRepository.findByApplicationIdOrderByCreatedAtAsc(applicationId).stream()
                .map(this::toLogResponse)
                .toList();
    }

    private void validateProviderForLoanType(LoanType loanType, LoanProvider provider) {
        if (provider.getLoanType() != loanType) {
            throw new LoanProcessingException(
                    "Provider " + provider + " is not supported for loan type " + loanType);
        }
    }

    private LoanApplication findApplicationOrThrow(String applicationId) {
        return loanApplicationRepository.findByApplicationId(applicationId)
                .orElseThrow(() -> new ResourceNotFoundException("Application not found: " + applicationId));
    }

    private void logEvent(LoanApplication application, String level, String message) {
        LoanLoggingStrategy strategy = loggingStrategyFactory.getStrategy(application.getLoanType());
        strategy.log(application, level, message);
    }

    private LoanApplicationResponse toResponse(LoanApplication application) {
        return LoanApplicationResponse.builder()
                .applicationId(application.getApplicationId())
                .loanType(application.getLoanType())
                .provider(application.getProvider())
                .applicantName(application.getApplicantName())
                .applicantEmail(application.getApplicantEmail())
                .loanAmount(application.getLoanAmount())
                .tenureMonths(application.getTenureMonths())
                .status(application.getStatus())
                .failureReason(application.getFailureReason())
                .createdAt(application.getCreatedAt())
                .updatedAt(application.getUpdatedAt())
                .build();
    }

    private HomeLoanLogResponse toLogResponse(HomeLoanLog logEntry) {
        return HomeLoanLogResponse.builder()
                .applicationId(logEntry.getApplicationId())
                .logLevel(logEntry.getLogLevel())
                .message(logEntry.getMessage())
                .provider(logEntry.getProvider())
                .createdAt(logEntry.getCreatedAt())
                .build();
    }
}
