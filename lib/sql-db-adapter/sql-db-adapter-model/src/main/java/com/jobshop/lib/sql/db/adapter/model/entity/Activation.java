package com.jobshop.lib.sql.db.adapter.model.entity;

import com.jobshop.lib.common.model.exception.BusinessException;
import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import static com.jobshop.lib.sql.db.adapter.model.enums.SQLDatabaseAdapterErrors.ALREADY_ACTIVATED;
import static com.jobshop.lib.sql.db.adapter.model.enums.SQLDatabaseAdapterErrors.ALREADY_DEACTIVATED;

/**
 * The {@code is_active} column. {@link #setIsActive(Boolean)} refuses to activate an active record or to deactivate
 * an inactive one; JPA, the builder and the constructors set the field directly. A new instance is active.
 */
@Embeddable
@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class Activation {

    // The name of the attribute that embeds it in an entity, for query paths: path(ATTRIBUTE_NAME, Activation_.X)
    public static final String ATTRIBUTE_NAME = "activation";

    @Basic
    @Column(name = "is_active")
    @Builder.Default
    private Boolean isActive = true;

    public void setIsActive(Boolean isActive) {
        if (Boolean.TRUE.equals(isActive) && Boolean.TRUE.equals(this.isActive))
            throw new BusinessException(ALREADY_ACTIVATED);

        if (Boolean.FALSE.equals(isActive) && Boolean.FALSE.equals(this.isActive))
            throw new BusinessException(ALREADY_DEACTIVATED);

        this.isActive = isActive;
    }
}
