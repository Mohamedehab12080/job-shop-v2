# Notification module — Sequence Diagrams

## 1. Asynchronous User Event Processing (`AMQUserEventListener` -> `UserEventMQHandler`)

```mermaid
sequenceDiagram
    participant Broker as ActiveMQ Artemis
    participant AMQ as AMQUserEventListener
    participant Handler as UserEventMQHandler
    participant NtfRepo as NotificationRepository
    participant Mail as EmailDispatchServiceImpl
    participant LogRepo as EmailLogRepository

    Broker->>AMQ: Message (DOMAIN_ID=2101|2102, eventId, UserEventData)
    AMQ->>Handler: handleUserRegistered(payload) / handlePasswordReset(payload)
    Handler->>NtfRepo: existsBySourceEventKey("USER_REGISTERED:" + userId)
    alt Duplicate delivery (already persisted)
        Handler-->>AMQ: skip idempotently
    else First delivery
        Handler->>NtfRepo: save(Notification isRead=false)
        Handler->>Mail: sendEmail(recipient, subject, body)
        Mail->>LogRepo: save(EmailLog status=SENT|SKIPPED|FAILED)
    end
```

## 2. Authenticated Notification Inbox & Ownership Enforcement (`NotificationControllerImpl`)

```mermaid
sequenceDiagram
    actor User as Authenticated User
    participant Ctrl as NotificationControllerImpl
    participant Svc as NotificationServiceImpl
    participant Repo as NotificationRepository

    User->>Ctrl: GET /api/v1/notifications/me (page, size, unreadOnly)
    Ctrl->>Svc: getOwnNotifications(...) (@Secured 280001)
    Svc->>Repo: selectAllByFilters(NotificationSearchFilter) + countUnreadByRecipient(callerId)
    Ctrl-->>User: 200 NotificationPageVTO(items, unreadCount, totalElements)

    User->>Ctrl: PATCH /api/v1/notifications/{id}/read
    Ctrl->>Svc: markAsRead(id)
    Svc->>Repo: selectById(id)
    alt notification.recipientUserId != callerId
        Svc-->>User: 403 NOTIFICATION-0002 (NOTIFICATION_ACCESS_DENIED)
    else Owner matches
        Svc->>Repo: setRead(true, now) -> update
        Ctrl-->>User: 200 NotificationVTO
    end

    User->>Ctrl: PATCH /api/v1/notifications/me/read-all
    Ctrl->>Svc: markAllAsRead()
    Svc->>Repo: markAllReadByRecipientId(callerId, now)
    Ctrl-->>User: 200 MarkAllReadResponseVTO(updatedCount)
```
