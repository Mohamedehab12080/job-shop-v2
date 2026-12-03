package com.jobshop.platform.matching.api.repository;

import com.jobshop.platform.matching.model.entity.AiSyncOutbox;

import java.util.List;

public interface AiSyncOutboxRepository {
    AiSyncOutbox save(AiSyncOutbox outbox);

    List<AiSyncOutbox> selectByPostId(Long postId);

    List<AiSyncOutbox> selectBySyncStatus(String syncStatus);
}
