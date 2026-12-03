package com.jobshop.platform.notification.repository.jpa;

import com.jobshop.platform.notification.model.entity.Notification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;

@Repository
public interface NotificationJPARepository extends JpaRepository<Notification, Long> {
    boolean existsBySourceEventKey(String sourceEventKey);

    long countByRecipientUserIdAndIsReadFalse(Long recipientUserId);

    @Modifying
    @Query("UPDATE Notification n SET n.isRead = true, n.readOn = :readOn WHERE n.recipientUserId = :recipientUserId AND n.isRead = false")
    int markAllAsReadByRecipientUserId(@Param("recipientUserId") Long recipientUserId, @Param("readOn") LocalDateTime readOn);
}
