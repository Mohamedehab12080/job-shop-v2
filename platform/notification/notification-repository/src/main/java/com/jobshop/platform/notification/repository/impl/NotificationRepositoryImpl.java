package com.jobshop.platform.notification.repository.impl;

import com.jobshop.lib.logger.annotation.LogClass;
import com.jobshop.platform.notification.api.repository.NotificationRepository;
import com.jobshop.platform.notification.model.entity.Notification;
import com.jobshop.platform.notification.model.filter.NotificationSearchFilter;
import com.jobshop.platform.notification.repository.jpa.NotificationJPARepository;
import com.jobshop.platform.notification.repository.query.NotificationQueryBuilder;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
@LogClass
@RequiredArgsConstructor
public class NotificationRepositoryImpl implements NotificationRepository {
    private final NotificationJPARepository jpaRepository;
    private final NotificationQueryBuilder queryBuilder;

    @Override
    public Notification insert(Notification notification) {
        return jpaRepository.save(notification);
    }

    @Override
    public Notification update(Notification notification) {
        return jpaRepository.save(notification);
    }

    @Override
    public Optional<Notification> selectById(Long id) {
        return jpaRepository.findById(id);
    }

    @Override
    public boolean existsBySourceEventKey(String sourceEventKey) {
        return sourceEventKey != null && jpaRepository.existsBySourceEventKey(sourceEventKey);
    }

    @Override
    public List<Notification> selectAllByFilters(NotificationSearchFilter filter) {
        return queryBuilder.selectAllByFilters(filter);
    }

    @Override
    public Long countAllByFilters(NotificationSearchFilter filter) {
        return queryBuilder.countAllByFilters(filter);
    }

    @Override
    public long countUnreadByRecipient(Long recipientUserId) {
        return jpaRepository.countByRecipientUserIdAndIsReadFalse(recipientUserId);
    }

    @Override
    public int markAllAsRead(Long recipientUserId, LocalDateTime readOn) {
        return jpaRepository.markAllAsReadByRecipientUserId(recipientUserId, readOn);
    }
}
