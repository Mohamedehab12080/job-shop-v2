package com.jobshop.platform.notification.api.repository;

import com.jobshop.platform.notification.model.entity.Notification;
import com.jobshop.platform.notification.model.filter.NotificationSearchFilter;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface NotificationRepository {
    Notification insert(Notification notification);

    Notification update(Notification notification);

    Optional<Notification> selectById(Long id);

    boolean existsBySourceEventKey(String sourceEventKey);

    List<Notification> selectAllByFilters(NotificationSearchFilter filter);

    Long countAllByFilters(NotificationSearchFilter filter);

    long countUnreadByRecipient(Long recipientUserId);

    int markAllAsRead(Long recipientUserId, LocalDateTime readOn);
}
