package com.jobshop.lib.sql.db.adapter.core.listener;

import com.jobshop.lib.sql.db.adapter.api.service.AuditService;
import lombok.RequiredArgsConstructor;
import org.hibernate.event.spi.PreInsertEvent;
import org.hibernate.event.spi.PreInsertEventListener;
import org.hibernate.event.spi.PreUpdateEvent;
import org.hibernate.event.spi.PreUpdateEventListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class AuditEventListener implements PreInsertEventListener, PreUpdateEventListener {

    private final AuditService auditService;

    @Override
    public boolean onPreInsert(PreInsertEvent event) {
        auditService.setCreationAudit(event);
        return false;
    }

    @Override
    public boolean onPreUpdate(PreUpdateEvent event) {
        auditService.setModificationAudit(event);
        return false;
    }
}
