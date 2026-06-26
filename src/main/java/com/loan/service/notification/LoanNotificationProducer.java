package com.loan.service.notification;

import com.loan.dto.LoanNotificationEvent;
import com.loan.entity.LoanApplication;
import com.loan.enums.LoanStatus;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class LoanNotificationProducer {

    private static final Logger LOGGER = LoggerFactory.getLogger(LoanNotificationProducer.class);

    private final KafkaTemplate<String, LoanNotificationEvent> kafkaTemplate;

    @Value("${loan.kafka.notification-topic:loan-notification-events}")
    private String notificationTopic;

    public LoanNotificationProducer(KafkaTemplate<String, LoanNotificationEvent> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void publish(LoanApplication application, String message) {
        if (application.getStatus() != LoanStatus.SUCCESS && application.getStatus() != LoanStatus.FAILED) {
            return;
        }

        LoanNotificationEvent event = LoanNotificationEvent.builder()
                .applicationId(application.getApplicationId())
                .loanType(application.getLoanType())
                .provider(application.getProvider())
                .status(application.getStatus())
                .applicantName(application.getApplicantName())
                .applicantEmail(application.getApplicantEmail())
                .loanAmount(application.getLoanAmount())
                .message(message)
                .processedAt(LocalDateTime.now())
                .build();

        kafkaTemplate.send(notificationTopic, application.getApplicationId(), event)
                .whenComplete((result, ex) -> {
                    if (ex != null) {
                        LOGGER.error("Failed to publish notification for application {}",
                                application.getApplicationId(), ex);
                    } else {
                        LOGGER.info("Notification published for application {} to topic {}",
                                application.getApplicationId(), notificationTopic);
                    }
                });
    }
}
