package com.jobshop.platform.notification.repository.query;

import com.jobshop.lib.session.api.service.RequestContext;
import com.jobshop.lib.sql.db.adapter.api.service.AbstractQueryBuilderV2;
import com.jobshop.lib.sql.db.adapter.model.dto.QBCondition;
import com.jobshop.platform.notification.model.entity.EmailLog;
import com.jobshop.platform.notification.model.entity.EmailLog_;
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
                    .condition(path(EmailLog_.RECIPIENT_USER_ID) + " = :PH")
                    .build());
        }
        if (filter.getRecipientEmail() != null && !filter.getRecipientEmail().isBlank()) {
            conditions.add(QBCondition.builder()
                    .placeHolder("recipientEmail")
                    .value("%" + filter.getRecipientEmail().trim().toLowerCase() + "%")
                    .condition("LOWER(" + path(EmailLog_.RECIPIENT_EMAIL) + ") LIKE :PH")
                    .build());
        }
        if (filter.getEventType() != null) {
            conditions.add(QBCondition.builder()
                    .placeHolder("eventType")
                    .value(filter.getEventType())
                    .condition(path(EmailLog_.EVENT_TYPE) + " = :PH")
                    .build());
        }
        if (filter.getStatus() != null) {
            conditions.add(QBCondition.builder()
                    .placeHolder("status")
                    .value(filter.getStatus())
                    .condition(path(EmailLog_.STATUS) + " = :PH")
                    .build());
        }
        return conditions;
    }
}
