package com.jobshop.lib.sql.db.adapter.model.entity;

import com.jobshop.lib.common.model.exception.BusinessException;
import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import static com.jobshop.lib.sql.db.adapter.model.enums.SQLDatabaseAdapterErrors.ALREADY_DELETED;
import static com.jobshop.lib.sql.db.adapter.model.enums.SQLDatabaseAdapterErrors.ALREADY_NOT_DELETED;

/**
 * The {@code is_deleted} column. {@link #setIsDeleted(Boolean)} refuses to delete a deleted record or to restore one
 * that is not deleted; JPA, the builder and the constructors set the field directly. A new instance is not
 * deleted.
 */
@Embeddable
@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class SoftDeletion {

    // The name of the attribute that embeds it in an entity, for query paths: path(ATTRIBUTE_NAME, SoftDeletion_.X)
    public static final String ATTRIBUTE_NAME = "softDeletion";

    @Basic
    @Column(name = "is_deleted")
    @Builder.Default
    private Boolean isDeleted = false;

    public void setIsDeleted(Boolean isDeleted) {
        if (Boolean.TRUE.equals(isDeleted) && Boolean.TRUE.equals(this.isDeleted))
            throw new BusinessException(ALREADY_DELETED);

        if (Boolean.FALSE.equals(isDeleted) && Boolean.FALSE.equals(this.isDeleted))
            throw new BusinessException(ALREADY_NOT_DELETED);

        this.isDeleted = isDeleted;
    }
}
