package com.jobshop.platform.notification.repository.query;

import com.jobshop.lib.session.api.service.RequestContext;
import com.jobshop.lib.sql.db.adapter.api.service.AbstractQueryBuilderV2;
import com.jobshop.lib.sql.db.adapter.model.dto.QBCondition;
import com.jobshop.platform.notification.model.entity.Notification;
import com.jobshop.platform.notification.model.entity.Notification_;
import com.jobshop.platform.notification.model.filter.NotificationSearchFilter;
import jakarta.persistence.EntityManager;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class NotificationQueryBuilder extends AbstractQueryBuilderV2<Notification, NotificationSearchFilter> {

    public NotificationQueryBuilder(EntityManager em, RequestContext context) {
        super(em, context);
    }

    @Override
    public List<QBCondition> evaluateWhereConditions(NotificationSearchFilter filter) {
        List<QBCondition> conditions = new ArrayList<>();
        if (filter == null) {
            return conditions;
        }
        if (filter.getRecipientUserId() != null) {
            conditions.add(QBCondition.builder()
                    .placeHolder("recipientUserId")
                    .value(filter.getRecipientUserId())
                    .condition(path(Notification_.RECIPIENT_USER_ID) + " = :PH")
                    .build());
        }
        if (filter.getIsRead() != null) {
            conditions.add(QBCondition.builder()
                    .placeHolder("isRead")
                    .value(filter.getIsRead())
                    .condition(path(Notification_.IS_READ) + " = :PH")
                    .build());
        }
        if (filter.getSourceEventKey() != null && !filter.getSourceEventKey().isBlank()) {
            conditions.add(QBCondition.builder()
                    .placeHolder("sourceEventKey")
                    .value(filter.getSourceEventKey().trim())
                    .condition(path(Notification_.SOURCE_EVENT_KEY) + " = :PH")
                    .build());
        }
        return conditions;
    }
}
