package com.jobshop.platform.notification.controller;

import com.jobshop.platform.notification.api.service.NotificationService;
import com.jobshop.platform.notification.controller.config.SecurityAPIScopes;
import com.jobshop.platform.notification.model.dto.NotificationPageVTO;
import com.jobshop.platform.notification.model.dto.NotificationVTO;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.annotation.Secured;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/notifications")
@RequiredArgsConstructor
public class NotificationControllerImpl {
    private final NotificationService notificationService;

    @GetMapping
    @Secured({SecurityAPIScopes.SC_READ_OWN_NOTIFICATIONS})
    public ResponseEntity<NotificationPageVTO> getNotifications(
            @RequestParam(name = "unreadOnly", defaultValue = "false") boolean unreadOnly,
            @RequestParam(name = "page", defaultValue = "0") int page,
            @RequestParam(name = "size", defaultValue = "20") int size
    ) {
        return ResponseEntity.ok(notificationService.getOwnNotifications(unreadOnly, page, size));
    }

    @PatchMapping("/{notificationId}/read")
    @Secured({SecurityAPIScopes.SC_READ_OWN_NOTIFICATIONS})
    public ResponseEntity<NotificationVTO> markAsRead(@PathVariable("notificationId") Long notificationId) {
        return ResponseEntity.ok(notificationService.markAsRead(notificationId));
    }

    @PatchMapping("/read-all")
    @Secured({SecurityAPIScopes.SC_READ_OWN_NOTIFICATIONS})
    public ResponseEntity<Map<String, Object>> markAllAsRead() {
        int updated = notificationService.markAllAsRead();
        return ResponseEntity.ok(Map.of("status", true, "updatedCount", updated));
    }
}
