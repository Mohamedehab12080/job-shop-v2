package com.jobshop.platform.notification.mq.handler;

import com.jobshop.platform.notification.api.service.EmailDispatchService;
import com.jobshop.platform.notification.api.service.NotificationService;
import com.jobshop.platform.notification.model.enums.NotificationType;
import com.jobshop.platform.user.model.enums.UserEvents;
import com.jobshop.platform.user.model.event.data.PasswordResetEventData;
import com.jobshop.platform.user.model.event.data.UserRegisteredEventData;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.contains;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class UserEventMQHandlerTest {

    @Mock private NotificationService notificationService;
    @Mock private EmailDispatchService emailDispatchService;

    @InjectMocks private UserEventMQHandler handler;

    @Test
    void handlesUserRegisteredAndPasswordResetEvents() {
        assertEquals(2, handler.onEvents().size());

        handler.handleEvent(UserEvents.USER_REGISTERED, UserRegisteredEventData.builder()
                .userId(101L)
                .email("candidate@jobshop.dev")
                .userName("Alice <Candidate>")
                .verificationToken("tok-1")
                .verificationUrl("http://localhost:3000/verify-email?token=tok-1")
                .build());

        verify(emailDispatchService).sendEmail(
                eq(101L),
                eq("candidate@jobshop.dev"),
                eq(NotificationType.ACCOUNT_VERIFICATION),
                eq("Welcome to Job Shop - Verify Your Email"),
                contains("Alice &lt;Candidate&gt;")
        );
        verify(notificationService).createNotificationIdempotent(
                eq(101L),
                eq(NotificationType.ACCOUNT_VERIFICATION),
                eq("Welcome to Job Shop"),
                contains("verify your email"),
                eq("/profile"),
                eq("USER_REGISTERED:101")
        );

        handler.handleEvent(UserEvents.PASSWORD_RESET_REQUESTED, PasswordResetEventData.builder()
                .userId(101L)
                .email("candidate@jobshop.dev")
                .userName("Alice")
                .resetToken("reset-jwt-123")
                .resetUrl("http://localhost:3000/reset-password?token=reset-jwt-123")
                .expiresOn(LocalDateTime.now().plusHours(1))
                .build());

        verify(emailDispatchService).sendEmail(
                eq(101L),
                eq("candidate@jobshop.dev"),
                eq(NotificationType.PASSWORD_RESET),
                eq("Job Shop Password Reset Request"),
                contains("http://localhost:3000/reset-password?token=reset-jwt-123")
        );
    }
}
