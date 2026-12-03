package com.jobshop.platform.notification.mq.handler;

import com.jobshop.lib.common.model.event.data.EventData;
import com.jobshop.lib.logger.annotation.LogClass;
import com.jobshop.lib.mq.api.service.MQEventListenerHandler;
import com.jobshop.platform.notification.api.service.EmailDispatchService;
import com.jobshop.platform.notification.api.service.NotificationService;
import com.jobshop.platform.notification.model.enums.NotificationType;
import com.jobshop.platform.user.model.enums.UserEvents;
import com.jobshop.platform.user.model.event.data.PasswordResetEventData;
import com.jobshop.platform.user.model.event.data.UserRegisteredEventData;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.util.HtmlUtils;

import java.util.List;

@Slf4j
@Component
@LogClass
@RequiredArgsConstructor
public class UserEventMQHandler implements MQEventListenerHandler<UserEvents, EventData> {
    private final NotificationService notificationService;
    private final EmailDispatchService emailDispatchService;

    @Override
    public List<UserEvents> onEvents() {
        return List.of(UserEvents.USER_REGISTERED, UserEvents.PASSWORD_RESET_REQUESTED);
    }

    @Override
    public void handleEvent(UserEvents event, EventData eventData) {
        switch (event) {
            case USER_REGISTERED -> handleUserRegistered((UserRegisteredEventData) eventData);
            case PASSWORD_RESET_REQUESTED -> handlePasswordReset((PasswordResetEventData) eventData);
        }
    }

    private void handleUserRegistered(UserRegisteredEventData data) {
        if (data == null || data.getUserId() == null) {
            log.warn("Ignoring USER_REGISTERED payload without userId: {}", data);
            return;
        }
        String safeName = HtmlUtils.htmlEscape(data.getUserName() != null ? data.getUserName() : "User");
        String safeUrl = HtmlUtils.htmlEscape(data.getVerificationUrl() != null ? data.getVerificationUrl() : "");
        String body = "<p>Welcome to Job Shop, <strong>" + safeName + "</strong>!</p>"
                + "<p>Please verify your email using the link below:</p>"
                + "<p><a href=\"" + safeUrl + "\">Verify Account</a></p>";

        emailDispatchService.sendEmail(
                data.getUserId(),
                data.getEmail(),
                NotificationType.ACCOUNT_VERIFICATION,
                "Welcome to Job Shop - Verify Your Email",
                body
        );

        notificationService.createNotificationIdempotent(
                data.getUserId(),
                NotificationType.ACCOUNT_VERIFICATION,
                "Welcome to Job Shop",
                "Your account has been created. Please verify your email address to unlock full access.",
                "/profile",
                "USER_REGISTERED:" + data.getUserId()
        );
    }

    private void handlePasswordReset(PasswordResetEventData data) {
        if (data == null || data.getEmail() == null) {
            log.warn("Ignoring PASSWORD_RESET_REQUESTED payload without email: {}", data);
            return;
        }
        String safeName = HtmlUtils.htmlEscape(data.getUserName() != null ? data.getUserName() : "User");
        String safeUrl = HtmlUtils.htmlEscape(data.getResetUrl() != null ? data.getResetUrl() : "");
        String body = "<p>Hello <strong>" + safeName + "</strong>,</p>"
                + "<p>We received a request to reset your Job Shop password. This link expires in 1 hour.</p>"
                + "<p><a href=\"" + safeUrl + "\">Reset Password</a></p>";

        emailDispatchService.sendEmail(
                data.getUserId(),
                data.getEmail(),
                NotificationType.PASSWORD_RESET,
                "Job Shop Password Reset Request",
                body
        );

        if (data.getUserId() != null) {
            notificationService.createNotificationIdempotent(
                    data.getUserId(),
                    NotificationType.PASSWORD_RESET,
                    "Password Reset Requested",
                    "A password reset link was sent to your email address (valid for 1 hour).",
                    "/settings/security",
                    "PASSWORD_RESET:" + data.getUserId() + ":" + data.getResetToken()
            );
        }
    }
}
