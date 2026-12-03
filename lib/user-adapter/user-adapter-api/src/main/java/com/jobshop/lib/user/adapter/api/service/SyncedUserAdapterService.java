package com.jobshop.lib.user.adapter.api.service;

import com.jobshop.lib.user.adapter.model.entity.SyncedUser;

public interface SyncedUserAdapterService {
    SyncedUser getCurrentUser();

    /**
     * The id of the user of the current request, or {@code null} when there is none (MQ consumers, schedulers);
     * the {@code AuditEventListener} (sql-db-adapter-core) reads the audit user from it.
     */
    Long getCurrentUserId();

    SyncedUser getUserById(Long userId);
}
