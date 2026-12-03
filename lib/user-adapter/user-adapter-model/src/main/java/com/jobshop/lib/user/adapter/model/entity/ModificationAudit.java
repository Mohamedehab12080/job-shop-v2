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
 * The {@code last_modified_on} / {@code last_modified_by_id} columns: empty on insert, written by every update.
 */
@Embeddable
@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class ModificationAudit {

    // The name of the attribute that embeds it in an entity, for query paths: path(ATTRIBUTE_NAME, ModificationAudit_.X)
    public static final String ATTRIBUTE_NAME = "lastModification";

    @Basic
    @Column(name = "last_modified_on", insertable = false, updatable = true)
    private LocalDateTime lastModifiedOn;

    @ManyToOne
    @JoinColumn(name = "last_modified_by_id", insertable = false, updatable = true)
    private SyncedUser lastModifiedBy;
}
