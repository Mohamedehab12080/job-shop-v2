package com.jobshop.lib.sql.db.adapter.model.interfaces;

/**
 * A search filter on the {@code is_active} column.
 */
public interface ActivationFiltered {
    Boolean getIsActive();

    void setIsActive(Boolean isActive);
}
