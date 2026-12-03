package com.jobshop.platform.notification.mq.handler;

import com.jobshop.platform.application.model.enums.ApplicationEvents;
import com.jobshop.platform.application.model.event.data.ApplicationDecidedEventData;
import com.jobshop.platform.application.model.event.data.ApplicationSubmittedEventData;
import com.jobshop.platform.notification.api.service.NotificationService;
import com.jobshop.platform.notification.model.enums.NotificationType;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.mockito.ArgumentMatchers.contains;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;

class ApplicationEventMQHandlerTest {

    private NotificationService notificationService;
    private ApplicationEventMQHandler handler;

    @BeforeEach
    void setUp() {
        notificationService = mock(NotificationService.class);
        handler = new ApplicationEventMQHandler(notificationService);
    }

    @Test
    void notifiesEmployerOnSubmittedAndSeekerOnDecidedIdempotently() {
        handler.handleEvent(ApplicationEvents.APPLICATION_SUBMITTED, ApplicationSubmittedEventData.builder()
                .applicationId(10L)
                .postId(5L)
                .postTitle("Senior Java Dev")
                .companyName("Acme")
                .employerUserId(201L)
                .jobSeekerName("Alice")
                .matchPercentage(75)
                .build());

        verify(notificationService).createNotificationIdempotent(
                eq(201L),
                eq(NotificationType.APPLICATION_SUBMITTED),
                eq("New Application Received"),
                contains("75%"),
                eq("/posts/5/applications"),
                eq("APPLICATION_SUBMITTED:10")
        );

        handler.handleEvent(ApplicationEvents.APPLICATION_DECIDED, ApplicationDecidedEventData.builder()
                .applicationId(10L)
                .postId(5L)
                .postTitle("Senior Java Dev")
                .companyName("Acme")
                .jobSeekerUserId(301L)
                .decision("ACCEPTED")
                .build());

        verify(notificationService).createNotificationIdempotent(
                eq(301L),
                eq(NotificationType.APPLICATION_DECIDED),
                eq("Application ACCEPTED"),
                contains("accepted"),
                eq("/applications/10"),
                eq("APPLICATION_DECIDED:10:ACCEPTED")
        );
    }
}
