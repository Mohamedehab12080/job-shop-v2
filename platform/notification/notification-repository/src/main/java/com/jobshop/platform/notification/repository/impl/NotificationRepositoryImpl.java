package com.jobshop.platform.notification.repository.impl;

import com.jobshop.lib.logger.annotation.LogClass;
import com.jobshop.lib.sql.db.adapter.model.dto.PaginationInfo;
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
        if (id == null) {
            return Optional.empty();
        }
        return jpaRepository.findById(id);
    }

    @Override
    public boolean existsBySourceEventKey(String sourceEventKey) {
        if (sourceEventKey == null || sourceEventKey.isBlank()) {
            return false;
        }
        return queryBuilder.countAllByFilters(NotificationSearchFilter.builder()
                .sourceEventKey(sourceEventKey)
                .build()) > 0;
    }

    @Override
    public List<Notification> selectAllByFilters(NotificationSearchFilter filter) {
        return queryBuilder.selectAllByFilters(filter != null ? filter : new NotificationSearchFilter());
    }

    @Override
    public Long countAllByFilters(NotificationSearchFilter filter) {
        return queryBuilder.countAllByFilters(filter != null ? filter : new NotificationSearchFilter());
    }

    @Override
    public long countUnreadByRecipient(Long recipientUserId) {
        if (recipientUserId == null) {
            return 0L;
        }
        return queryBuilder.countAllByFilters(NotificationSearchFilter.builder()
                .recipientUserId(recipientUserId)
                .isRead(false)
                .build());
    }

    @Override
    public int markAllAsRead(Long recipientUserId, LocalDateTime readOn) {
        return jpaRepository.markAllAsReadByRecipientUserId(recipientUserId, readOn);
    }
}
