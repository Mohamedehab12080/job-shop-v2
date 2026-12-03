package com.jobshop.lib.user.adapter.model.interfaces;

import com.jobshop.lib.user.adapter.model.entity.CreationAudit;

/**
 * An entity whose {@code created_on} / {@code created_by_id} columns are mapped with {@link CreationAudit}.
 * The {@code AuditEventListener} (sql-db-adapter-core) fills them before the entity is inserted.
 */
public interface CreationAudited {
    CreationAudit getCreation();

    void setCreation(CreationAudit creation);
}
