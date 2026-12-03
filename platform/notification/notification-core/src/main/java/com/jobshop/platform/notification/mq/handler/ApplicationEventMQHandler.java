package com.jobshop.platform.notification.mq.handler;

import com.jobshop.lib.common.model.event.data.EventData;
import com.jobshop.lib.logger.annotation.LogClass;
import com.jobshop.lib.mq.api.service.MQEventListenerHandler;
import com.jobshop.platform.application.model.enums.ApplicationEvents;
import com.jobshop.platform.application.model.event.data.ApplicationDecidedEventData;
import com.jobshop.platform.application.model.event.data.ApplicationSubmittedEventData;
import com.jobshop.platform.notification.api.service.NotificationService;
import com.jobshop.platform.notification.model.enums.NotificationType;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.List;

@Slf4j
@Component
@LogClass
@RequiredArgsConstructor
public class ApplicationEventMQHandler implements MQEventListenerHandler<ApplicationEvents, EventData> {

    private final NotificationService notificationService;

    @Override
    public List<ApplicationEvents> onEvents() {
        return List.of(ApplicationEvents.APPLICATION_SUBMITTED, ApplicationEvents.APPLICATION_DECIDED);
    }

    @Override
    public void handleEvent(ApplicationEvents event, EventData eventData) {
        switch (event) {
            case APPLICATION_SUBMITTED -> handleApplicationSubmitted((ApplicationSubmittedEventData) eventData);
            case APPLICATION_DECIDED -> handleApplicationDecided((ApplicationDecidedEventData) eventData);
        }
    }

    private void handleApplicationSubmitted(ApplicationSubmittedEventData data) {
        if (data == null || data.getEmployerUserId() == null || data.getApplicationId() == null) {
            log.warn("Ignoring APPLICATION_SUBMITTED payload missing recipient or applicationId: {}", data);
            return;
        }
        String seekerName = data.getJobSeekerName() != null ? data.getJobSeekerName() : "A candidate";
        String postTitle = data.getPostTitle() != null ? data.getPostTitle() : "your job post";
        int pct = data.getMatchPercentage() != null ? data.getMatchPercentage() : 0;

        notificationService.createNotificationIdempotent(
                data.getEmployerUserId(),
                NotificationType.APPLICATION_SUBMITTED,
                "New Application Received",
                seekerName + " applied for " + postTitle + " with a " + pct + "% match score.",
                "/posts/" + data.getPostId() + "/applications",
                "APPLICATION_SUBMITTED:" + data.getApplicationId()
        );
    }

    private void handleApplicationDecided(ApplicationDecidedEventData data) {
        if (data == null || data.getJobSeekerUserId() == null || data.getApplicationId() == null) {
            log.warn("Ignoring APPLICATION_DECIDED payload missing seeker userId or applicationId: {}", data);
            return;
        }
        String decision = data.getDecision() != null ? data.getDecision() : "UPDATED";
        String postTitle = data.getPostTitle() != null ? data.getPostTitle() : "a job post";
        String companyName = data.getCompanyName() != null ? data.getCompanyName() : "the employer";

        notificationService.createNotificationIdempotent(
                data.getJobSeekerUserId(),
                NotificationType.APPLICATION_DECIDED,
                "Application " + decision,
                "Your application for " + postTitle + " at " + companyName + " has been " + decision.toLowerCase() + ".",
                "/applications/" + data.getApplicationId(),
                "APPLICATION_DECIDED:" + data.getApplicationId() + ":" + decision
        );
    }
}
