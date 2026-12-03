package com.jobshop.lib.user.adapter.model.interfaces;

import com.jobshop.lib.user.adapter.model.entity.ModificationAudit;

/**
 * An entity whose {@code last_modified_on} / {@code last_modified_by_id} columns are mapped with
 * {@link ModificationAudit}. The {@code AuditEventListener} (sql-db-adapter-core) fills them before the entity is updated.
 */
public interface ModificationAudited {
    ModificationAudit getLastModification();

    void setLastModification(ModificationAudit lastModification);
}
