package com.loan.service.logging;

import com.loan.entity.LoanApplication;
import com.loan.enums.LoanType;
import com.loan.exception.LoanProcessingException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Component
public class FileBasedLoanLogger implements LoanLoggingStrategy {

    private static final Logger LOGGER = LoggerFactory.getLogger(FileBasedLoanLogger.class);
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private final Path logDirectory;

    public FileBasedLoanLogger(@Value("${loan.logging.car.file-directory:logs/car-loans}") String logDirectory) {
        this.logDirectory = Path.of(logDirectory);
    }

    @Override
    public LoanType supportedLoanType() {
        return LoanType.CAR_LOAN;
    }

    @Override
    public void log(LoanApplication application, String level, String message) {
        try {
            Files.createDirectories(logDirectory);
            Path logFile = logDirectory.resolve(application.getApplicationId() + ".log");
            String entry = String.format(
                    "[%s] [%s] [%s] [%s] %s%n",
                    LocalDateTime.now().format(FORMATTER),
                    level,
                    application.getProvider(),
                    application.getApplicationId(),
                    message
            );
            Files.writeString(logFile, entry, StandardOpenOption.CREATE, StandardOpenOption.APPEND);
            LOGGER.debug("Car loan log written to {}", logFile);
        } catch (IOException ex) {
            throw new LoanProcessingException("Failed to write car loan log file", ex);
        }
    }
}
