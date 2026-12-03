package com.jobshop.platform.notification.controller;

import com.jobshop.platform.notification.api.service.NotificationService;
import com.jobshop.platform.notification.controller.config.SecurityAPIScopes;
import com.jobshop.platform.notification.controller.generated.NotificationController;
import com.jobshop.platform.notification.model.generated.MarkAllReadResponseVTO;
import com.jobshop.platform.notification.model.generated.NotificationPageVTO;
import com.jobshop.platform.notification.model.generated.NotificationVTO;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.annotation.Secured;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class NotificationControllerImpl implements NotificationController {
    private final NotificationService notificationService;

    @Override
    @Secured({SecurityAPIScopes.SC_READ_OWN_NOTIFICATIONS})
    public ResponseEntity<NotificationPageVTO> _getNotifications(Boolean unreadOnly, Integer page, Integer size) {
        int safePage = page != null ? page : 0;
        int safeSize = size != null ? size : 20;
        return ResponseEntity.ok(notificationService.getOwnNotifications(unreadOnly, safePage, safeSize));
    }

    @Override
    @Secured({SecurityAPIScopes.SC_READ_OWN_NOTIFICATIONS})
    public ResponseEntity<NotificationVTO> _markAsRead(Long notificationId) {
        return ResponseEntity.ok(notificationService.markAsRead(notificationId));
    }

    @Override
    @Secured({SecurityAPIScopes.SC_READ_OWN_NOTIFICATIONS})
    public ResponseEntity<MarkAllReadResponseVTO> _markAllAsRead() {
        int updated = notificationService.markAllAsRead();
        return ResponseEntity.ok(MarkAllReadResponseVTO.builder()
                .status(true)
                .updatedCount(updated)
                .build());
    }
}
