package com.jobshop.platform.notification.core.service;

import com.jobshop.lib.common.model.exception.BusinessException;
import com.jobshop.lib.logger.annotation.LogClass;
import com.jobshop.lib.sql.db.adapter.model.dto.PaginationInfo;
import com.jobshop.lib.sql.db.adapter.model.dto.SortingInfo;
import com.jobshop.lib.sql.db.adapter.model.generated.OrderDirections;
import com.jobshop.lib.user.adapter.api.service.SyncedUserAdapterService;
import com.jobshop.platform.notification.api.repository.NotificationRepository;
import com.jobshop.platform.notification.api.service.NotificationService;
import com.jobshop.platform.notification.core.mapper.NotificationMapper;
import com.jobshop.platform.notification.model.entity.Notification;
import com.jobshop.platform.notification.model.enums.NotificationErrors;
import com.jobshop.platform.notification.model.enums.NotificationOrderAttribute;
import com.jobshop.platform.notification.model.enums.NotificationType;
import com.jobshop.platform.notification.model.filter.NotificationSearchFilter;
import com.jobshop.platform.notification.model.generated.NotificationPageVTO;
import com.jobshop.platform.notification.model.generated.NotificationVTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@LogClass
@RequiredArgsConstructor
public class NotificationServiceImpl implements NotificationService {
    private final NotificationRepository notificationRepository;
    private final SyncedUserAdapterService syncedUserAdapterService;
    private final NotificationMapper notificationMapper;

    @Override
    @Transactional(readOnly = true)
    public NotificationPageVTO getOwnNotifications(Boolean unreadOnly, int page, int size) {
        Long callerId = syncedUserAdapterService.getCurrentUserId();
        NotificationSearchFilter filter = NotificationSearchFilter.builder()
                .recipientUserId(callerId)
                .isRead(Boolean.TRUE.equals(unreadOnly) ? false : null)
                .pagination(PaginationInfo.builder()
                        .pageNum(Math.max(0, page))
                        .pageSize(Math.min(Math.max(1, size), 50))
                        .build())
                .defaultSorting(new SortingInfo<>(NotificationOrderAttribute.CREATED_ON, OrderDirections.DESC))
                .build();

        List<Notification> items = notificationRepository.selectAllByFilters(filter);
        long total = notificationRepository.countAllByFilters(filter);
        long unread = notificationRepository.countUnreadByRecipient(callerId);

        return NotificationPageVTO.builder()
                .notifications(notificationMapper.toVTOList(items))
                .unreadCount(unread)
                .totalCount(total)
                .build();
    }

    @Override
    @Transactional
    public NotificationVTO markAsRead(Long notificationId) {
        Long callerId = syncedUserAdapterService.getCurrentUserId();
        Notification notification = notificationRepository.selectById(notificationId)
                .orElseThrow(() -> new BusinessException(NotificationErrors.NOTIFICATION_NOT_FOUND, notificationId));

        if (!notification.getRecipientUserId().equals(callerId)) {
            throw new BusinessException(NotificationErrors.NOTIFICATION_ACCESS_DENIED, notificationId);
        }

        if (!Boolean.TRUE.equals(notification.getIsRead())) {
            notification.setIsRead(true);
            notification.setReadOn(LocalDateTime.now());
            notification = notificationRepository.update(notification);
        }
        return notificationMapper.toVTO(notification);
    }

    @Override
    @Transactional
    public int markAllAsRead() {
        Long callerId = syncedUserAdapterService.getCurrentUserId();
        return notificationRepository.markAllAsRead(callerId, LocalDateTime.now());
    }

    @Override
    @Transactional
    public NotificationVTO createNotificationIdempotent(
            Long recipientUserId,
            NotificationType eventType,
            String title,
            String message,
            String targetUrl,
            String sourceEventKey
    ) {
        if (sourceEventKey != null && notificationRepository.existsBySourceEventKey(sourceEventKey)) {
            return null;
        }
        Notification entity = Notification.builder()
                .recipientUserId(recipientUserId)
                .eventType(eventType)
                .title(title)
                .message(message)
                .targetUrl(targetUrl)
                .sourceEventKey(sourceEventKey)
                .isRead(false)
                .createdOn(LocalDateTime.now())
                .build();
        return notificationMapper.toVTO(notificationRepository.insert(entity));
    }
}
