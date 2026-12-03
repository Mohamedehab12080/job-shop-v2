package com.jobshop.platform.notification.model.filter;

import com.jobshop.lib.sql.db.adapter.model.dto.SearchFilter;
import com.jobshop.platform.notification.model.enums.NotificationOrderAttribute;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@Data
@SuperBuilder
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class NotificationSearchFilter extends SearchFilter<NotificationOrderAttribute> {
    private Long recipientUserId;
    private Boolean isRead;
    private String sourceEventKey;
}
