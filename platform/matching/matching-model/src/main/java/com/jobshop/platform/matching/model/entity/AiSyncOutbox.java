package com.jobshop.platform.matching.model.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "mch_ai_sync_outbox")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AiSyncOutbox {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "post_id", nullable = false)
    private Long postId;

    @Column(name = "event_type", nullable = false, length = 30)
    private String eventType;

    @Column(name = "payload_json", length = 2000)
    private String payloadJson;

    @Column(name = "sync_status", nullable = false, length = 20)
    private String syncStatus;

    @Column(name = "attempts", nullable = false)
    @Builder.Default
    private Integer attempts = 0;

    @Column(name = "last_error", length = 1000)
    private String lastError;

    @Column(name = "synced_on")
    private LocalDateTime syncedOn;

    @Column(name = "created_on", nullable = false)
    private LocalDateTime createdOn;

    @PrePersist
    void prePersist() {
        if (createdOn == null) {
            createdOn = LocalDateTime.now();
        }
        if (attempts == null) {
            attempts = 0;
        }
        if (syncStatus == null) {
            syncStatus = "PENDING";
        }
    }
}
