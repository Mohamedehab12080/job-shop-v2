package com.jobshop.lib.sql.db.adapter.api.service;

/**
 * Fills the audit embeddables (CreationAudit / ModificationAudit) of an entity before it is written. The input is the
 * persistence event of the entity (the core implementation takes the Hibernate PreInsertEvent / PreUpdateEvent).
 */
public interface AuditService {
    void setCreationAudit(Object... input);

    void setModificationAudit(Object... input);
}
