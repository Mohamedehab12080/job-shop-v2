package com.jobshop.platform.notification.core.service;

import com.jobshop.lib.logger.annotation.LogClass;
import com.jobshop.platform.notification.annotation.config.NotificationConfig;
import com.jobshop.platform.notification.api.repository.EmailLogRepository;
import com.jobshop.platform.notification.api.service.EmailDispatchService;
import com.jobshop.platform.notification.model.entity.EmailLog;
import com.jobshop.platform.notification.model.enums.DeliveryStatus;
import com.jobshop.platform.notification.model.enums.NotificationType;
import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;

@Slf4j
@Service
@LogClass
@RequiredArgsConstructor
public class EmailDispatchServiceImpl implements EmailDispatchService {
    private final ObjectProvider<JavaMailSender> mailSenderProvider;
    private final EmailLogRepository emailLogRepository;
    private final NotificationConfig notificationConfig;

    @Override
    @Transactional
    public void sendEmail(
            Long recipientUserId,
            String recipientEmail,
            NotificationType eventType,
            String subject,
            String htmlBody
    ) {
        LocalDateTime now = LocalDateTime.now();
        JavaMailSender mailSender = mailSenderProvider.getIfAvailable();

        if (!notificationConfig.isEmailEnabled() || mailSender == null) {
            log.info("Email dispatch skipped (enabled={}, mailSenderPresent={}) to={} subject='{}'",
                    notificationConfig.isEmailEnabled(), mailSender != null, recipientEmail, subject);
            emailLogRepository.insert(EmailLog.builder()
                    .recipientUserId(recipientUserId)
                    .recipientEmail(recipientEmail)
                    .eventType(eventType)
                    .subject(subject)
                    .status(DeliveryStatus.SKIPPED)
                    .createdOn(now)
                    .build());
            return;
        }

        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, StandardCharsets.UTF_8.name());
            helper.setFrom(notificationConfig.getFromAddress());
            helper.setTo(recipientEmail);
            helper.setSubject(subject);
            helper.setText(htmlBody, true);
            mailSender.send(message);

            emailLogRepository.insert(EmailLog.builder()
                    .recipientUserId(recipientUserId)
                    .recipientEmail(recipientEmail)
                    .eventType(eventType)
                    .subject(subject)
                    .status(DeliveryStatus.SENT)
                    .sentOn(LocalDateTime.now())
                    .createdOn(now)
                    .build());
        } catch (Exception ex) {
            log.error("Failed to send {} email to {}: {}", eventType, recipientEmail, ex.getMessage());
            emailLogRepository.insert(EmailLog.builder()
                    .recipientUserId(recipientUserId)
                    .recipientEmail(recipientEmail)
                    .eventType(eventType)
                    .subject(subject)
                    .status(DeliveryStatus.FAILED)
                    .errorMessage(ex.getMessage() != null
                            ? ex.getMessage().substring(0, Math.min(ex.getMessage().length(), 1000))
                            : ex.getClass().getSimpleName())
                    .createdOn(now)
                    .build());
        }
    }
}
