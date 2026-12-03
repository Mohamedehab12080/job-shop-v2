package com.jobshop.lib.user.adapter.model.entity;

import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * The {@code created_on} / {@code created_by_id} columns: written once, when the row is inserted.
 */
@Embeddable
@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class CreationAudit {

    // The name of the attribute that embeds it in an entity, for query paths: path(ATTRIBUTE_NAME, CreationAudit_.X)
    public static final String ATTRIBUTE_NAME = "creation";

    @Basic
    @Column(name = "created_on", insertable = true, updatable = false)
    private LocalDateTime createdOn;

    @ManyToOne
    @JoinColumn(name = "created_by_id", insertable = true, updatable = false)
    private SyncedUser createdBy;
}
