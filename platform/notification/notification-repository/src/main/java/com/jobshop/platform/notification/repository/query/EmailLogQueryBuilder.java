package com.jobshop.platform.notification.repository.query;

import com.jobshop.lib.session.api.service.RequestContext;
import com.jobshop.lib.sql.db.adapter.api.service.AbstractQueryBuilderV2;
import com.jobshop.lib.sql.db.adapter.model.dto.QBCondition;
import com.jobshop.platform.notification.model.entity.EmailLog;
import com.jobshop.platform.notification.model.filter.EmailLogSearchFilter;
import jakarta.persistence.EntityManager;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class EmailLogQueryBuilder extends AbstractQueryBuilderV2<EmailLog, EmailLogSearchFilter> {

    public EmailLogQueryBuilder(EntityManager em, RequestContext context) {
        super(em, context);
    }

    @Override
    public List<QBCondition> evaluateWhereConditions(EmailLogSearchFilter filter) {
        List<QBCondition> conditions = new ArrayList<>();
        if (filter == null) {
            return conditions;
        }
        if (filter.getRecipientUserId() != null) {
            conditions.add(QBCondition.builder()
                    .placeHolder("recipientUserId")
                    .value(filter.getRecipientUserId())
                    .condition("item.recipientUserId = :PH")
                    .build());
        }
        if (filter.getRecipientEmail() != null && !filter.getRecipientEmail().isBlank()) {
            conditions.add(QBCondition.builder()
                    .placeHolder("recipientEmail")
                    .value(filter.getRecipientEmail().trim().toLowerCase())
                    .condition("LOWER(item.recipientEmail) = :PH")
                    .build());
        }
        if (filter.getEventType() != null) {
            conditions.add(QBCondition.builder()
                    .placeHolder("eventType")
                    .value(filter.getEventType())
                    .condition("item.eventType = :PH")
                    .build());
        }
        if (filter.getStatus() != null) {
            conditions.add(QBCondition.builder()
                    .placeHolder("status")
                    .value(filter.getStatus())
                    .condition("item.status = :PH")
                    .build());
        }
        return conditions;
    }
}
