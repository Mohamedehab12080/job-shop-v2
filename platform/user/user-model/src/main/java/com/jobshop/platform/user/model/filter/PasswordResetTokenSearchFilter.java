package com.jobshop.platform.user.model.filter;

import com.jobshop.lib.sql.db.adapter.model.dto.SearchFilter;
import com.jobshop.lib.sql.db.adapter.model.interfaces.OrderAttributes;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import lombok.experimental.SuperBuilder;

import java.time.LocalDateTime;

@Data
@SuperBuilder
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class PasswordResetTokenSearchFilter extends SearchFilter<PasswordResetTokenSearchFilter.OrderByAttributes> {

    private String token;
    private Long userId;
    private Boolean onlyUnused;
    private LocalDateTime expiresAfter;

    @Getter
    @Accessors(fluent = true)
    @AllArgsConstructor
    public enum OrderByAttributes implements OrderAttributes {
        ID("item.id", false),
        EXPIRES_ON("item.expiresOn", false),
        CREATED_ON("item.createdOn", false);

        private final String attributeName;
        private final Boolean isLocalized;
    }
}
