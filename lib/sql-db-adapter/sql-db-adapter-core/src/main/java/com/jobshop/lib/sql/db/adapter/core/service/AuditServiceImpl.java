package com.jobshop.lib.sql.db.adapter.core.service;

import com.jobshop.lib.sql.db.adapter.api.service.AuditService;
import com.jobshop.lib.user.adapter.api.service.SyncedUserAdapterService;
import com.jobshop.lib.user.adapter.model.entity.CreationAudit;
import com.jobshop.lib.user.adapter.model.entity.ModificationAudit;
import com.jobshop.lib.user.adapter.model.entity.SyncedUser;
import com.jobshop.lib.user.adapter.model.interfaces.CreationAudited;
import com.jobshop.lib.user.adapter.model.interfaces.ModificationAudited;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.hibernate.event.spi.PreInsertEvent;
import org.hibernate.event.spi.PreUpdateEvent;
import org.hibernate.persister.entity.EntityPersister;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

/**
 * Fills the audit embeddables of every entity that implements {@link CreationAudited} / {@link ModificationAudited}:
 * {@link CreationAudit} before it is inserted and {@link ModificationAudit} before it is updated, with the current
 * time and the current user.
 * <p>
 * Called by the {@code AuditEventListener} with the Hibernate event. Hibernate has already copied the entity's values
 * into the event state, so the audit is written to both. The current user comes from the
 * {@link SyncedUserAdapterService} bean; without one the audits are filled without a user.
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class AuditServiceImpl implements AuditService {

    private static final String CREATION = "creation";
    private static final String LAST_MODIFICATION = "lastModification";

    private final ObjectProvider<SyncedUserAdapterService> userAdapterService;

    /**
     * @param input input[0]: the {@link PreInsertEvent} of the entity
     */
    @Override
    public void setCreationAudit(Object... input) {
        PreInsertEvent event = (PreInsertEvent) input[0];

        if (event.getEntity() instanceof CreationAudited audited) {
            SyncedUser createdBy = this.currentUser(event.getEntity(), "created");
            LocalDateTime createdOn = LocalDateTime.now();
            CreationAudit creation = new CreationAudit(createdOn, createdBy);

            audited.setCreation(creation);
            this.setState(event.getPersister(), event.getState(), CREATION, creation);
        }
    }

    /**
     * @param input input[0]: the {@link PreUpdateEvent} of the entity
     */
    @Override
    public void setModificationAudit(Object... input) {
        PreUpdateEvent event = (PreUpdateEvent) input[0];

        if (event.getEntity() instanceof ModificationAudited audited) {
            SyncedUser lastModifiedBy = this.currentUser(event.getEntity(), "modified");
            LocalDateTime lastModifiedOn = LocalDateTime.now();
            ModificationAudit modification = new ModificationAudit(lastModifiedOn, lastModifiedBy);

            audited.setLastModification(modification);
            this.setState(event.getPersister(), event.getState(), LAST_MODIFICATION, modification);
        }
    }

    private SyncedUser currentUser(Object entity, String action) {
        SyncedUserAdapterService service = userAdapterService.getIfAvailable();
        Long userId = null;
        if (service != null)
            userId = service.getCurrentUserId();

        if (userId == null) {
            log.warn("No current user: {} is {} without a user", entity.getClass().getSimpleName(), action);
            return null;
        }
        return service.getUserById(userId);
    }

    // the event state holds the values Hibernate writes
    private void setState(EntityPersister persister, Object[] state, String property, Object value) {
        String[] names = persister.getPropertyNames();
        for (int i = 0; i < names.length; i++) {
            if (names[i].equals(property)) {
                state[i] = value;
                return;
            }
        }
    }
}
