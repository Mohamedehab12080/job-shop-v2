package com.jobshop.platform.matching.repository.query;

import com.jobshop.lib.session.api.service.RequestContext;
import com.jobshop.lib.sql.db.adapter.api.service.AbstractQueryBuilderV2;
import com.jobshop.lib.sql.db.adapter.model.dto.QBCondition;
import com.jobshop.platform.matching.model.entity.AiSyncOutbox;
import com.jobshop.platform.matching.model.entity.AiSyncOutbox_;
import com.jobshop.platform.matching.model.filter.AiSyncOutboxSearchFilter;
import jakarta.persistence.EntityManager;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class AiSyncOutboxQueryBuilder extends AbstractQueryBuilderV2<AiSyncOutbox, AiSyncOutboxSearchFilter> {

    public AiSyncOutboxQueryBuilder(EntityManager em, RequestContext context) {
        super(em, context);
    }

    @Override
    public List<QBCondition> evaluateWhereConditions(AiSyncOutboxSearchFilter filter) {
        List<QBCondition> conditions = new ArrayList<>();
        if (filter == null) {
            return conditions;
        }
        if (filter.getPostId() != null) {
            conditions.add(QBCondition.builder()
                    .placeHolder("postId")
                    .value(filter.getPostId())
                    .condition(path(AiSyncOutbox_.POST_ID) + " = :PH")
                    .build());
        }
        if (filter.getEventType() != null && !filter.getEventType().isBlank()) {
            conditions.add(QBCondition.builder()
                    .placeHolder("eventType")
                    .value(filter.getEventType().trim())
                    .condition(path(AiSyncOutbox_.EVENT_TYPE) + " = :PH")
                    .build());
        }
        if (filter.getSyncStatus() != null && !filter.getSyncStatus().isBlank()) {
            conditions.add(QBCondition.builder()
                    .placeHolder("syncStatus")
                    .value(filter.getSyncStatus().trim())
                    .condition(path(AiSyncOutbox_.SYNC_STATUS) + " = :PH")
                    .build());
        }
        return conditions;
    }
}
