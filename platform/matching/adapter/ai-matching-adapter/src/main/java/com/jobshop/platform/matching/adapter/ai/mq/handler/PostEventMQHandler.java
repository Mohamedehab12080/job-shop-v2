package com.jobshop.platform.matching.adapter.ai.mq.handler;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.jobshop.lib.common.model.event.data.EventData;
import com.jobshop.lib.logger.annotation.LogClass;
import com.jobshop.lib.mq.api.service.MQEventListenerHandler;
import com.jobshop.platform.matching.api.client.AiMatchingClient;
import com.jobshop.platform.matching.api.repository.AiSyncOutboxRepository;
import com.jobshop.platform.matching.model.entity.AiSyncOutbox;
import com.jobshop.platform.post.model.enums.PostEvents;
import com.jobshop.platform.post.model.event.data.PostDeletedEventData;
import com.jobshop.platform.post.model.event.data.PostPublishedEventData;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;

@Slf4j
@Component
@LogClass
@RequiredArgsConstructor
public class PostEventMQHandler implements MQEventListenerHandler<PostEvents, EventData> {

    private final AiSyncOutboxRepository outboxRepository;
    private final AiMatchingClient aiMatchingClient;
    private final ObjectMapper objectMapper;

    @Override
    public List<PostEvents> onEvents() {
        return List.of(PostEvents.POST_PUBLISHED, PostEvents.POST_DELETED);
    }

    @Override
    public void handleEvent(PostEvents event, EventData eventData) {
        switch (event) {
            case POST_PUBLISHED -> handlePostPublished((PostPublishedEventData) eventData);
            case POST_DELETED -> handlePostDeleted((PostDeletedEventData) eventData);
        }
    }

    private void handlePostPublished(PostPublishedEventData data) {
        if (data == null || data.getPostId() == null) {
            log.warn("Ignoring POST_PUBLISHED payload without postId: {}", data);
            return;
        }
        AiSyncOutbox outbox = persistOutbox(data.getPostId(), PostEvents.POST_PUBLISHED.name(), data);
        executeSync(outbox, () -> aiMatchingClient.syncPublishedPost(
                data.getPostId(),
                data.getTitle(),
                data.getSkills()
        ));
    }

    private void handlePostDeleted(PostDeletedEventData data) {
        if (data == null || data.getPostId() == null) {
            log.warn("Ignoring POST_DELETED payload without postId: {}", data);
            return;
        }
        AiSyncOutbox outbox = persistOutbox(data.getPostId(), PostEvents.POST_DELETED.name(), data);
        executeSync(outbox, () -> aiMatchingClient.syncDeletedPost(data.getPostId()));
    }

    private AiSyncOutbox persistOutbox(Long postId, String eventType, Object payload) {
        String json = serializePayload(payload);
        AiSyncOutbox outbox = AiSyncOutbox.builder()
                .postId(postId)
                .eventType(eventType)
                .payloadJson(json)
                .syncStatus("PENDING")
                .attempts(0)
                .build();
        return outboxRepository.save(outbox);
    }

    private void executeSync(AiSyncOutbox outbox, Runnable action) {
        outbox.setAttempts((outbox.getAttempts() != null ? outbox.getAttempts() : 0) + 1);
        try {
            action.run();
            outbox.setSyncStatus("SYNCED");
            outbox.setLastError(null);
            outbox.setSyncedOn(LocalDateTime.now());
        } catch (Exception ex) {
            outbox.setSyncStatus("FAILED");
            outbox.setLastError(truncateError(ex.getMessage()));
            log.warn("Failed syncing AI corpus outbox id={} postId={} eventType={}: {}",
                    outbox.getId(), outbox.getPostId(), outbox.getEventType(), ex.getMessage());
        }
        outboxRepository.save(outbox);
    }

    private String serializePayload(Object payload) {
        try {
            String raw = objectMapper.writeValueAsString(payload);
            return raw.length() > 2000 ? raw.substring(0, 2000) : raw;
        } catch (Exception ex) {
            return String.valueOf(payload);
        }
    }

    private String truncateError(String msg) {
        if (msg == null) {
            return null;
        }
        return msg.length() > 1000 ? msg.substring(0, 1000) : msg;
    }
}
