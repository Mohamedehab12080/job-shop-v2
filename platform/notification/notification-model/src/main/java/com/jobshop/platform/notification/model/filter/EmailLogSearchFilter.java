package com.jobshop.platform.notification.model.filter;

import com.jobshop.lib.sql.db.adapter.model.dto.SearchFilter;
import com.jobshop.lib.sql.db.adapter.model.interfaces.OrderAttributes;
import com.jobshop.platform.notification.model.enums.DeliveryStatus;
import com.jobshop.platform.notification.model.enums.NotificationType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import lombok.experimental.SuperBuilder;

@Data
@SuperBuilder
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class EmailLogSearchFilter extends SearchFilter<EmailLogSearchFilter.OrderByAttributes> {

    private Long recipientUserId;
    private String recipientEmail;
    private NotificationType eventType;
    private DeliveryStatus status;

    @Getter
    @Accessors(fluent = true)
    @AllArgsConstructor
    public enum OrderByAttributes implements OrderAttributes {
        ID("item.id", false),
        CREATED_ON("item.createdOn", false),
        SENT_ON("item.sentOn", false);

        private final String attributeName;
        private final Boolean isLocalized;
    }
}
