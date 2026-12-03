package com.jobshop.lib.sql.db.adapter.model.interfaces;

/**
 * A search filter on the {@code is_deleted} column.
 */
public interface SoftDeletionFiltered {
    Boolean getIsDeleted();

    void setIsDeleted(Boolean isDeleted);
}
