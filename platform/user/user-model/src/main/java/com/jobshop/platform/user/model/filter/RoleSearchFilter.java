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

@Data
@SuperBuilder
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class RoleSearchFilter extends SearchFilter<RoleSearchFilter.OrderByAttributes> {

    private Integer id;
    private String roleName;

    @Getter
    @Accessors(fluent = true)
    @AllArgsConstructor
    public enum OrderByAttributes implements OrderAttributes {
        ID("item.id", false),
        ROLE_NAME("item.roleName", false);

        private final String attributeName;
        private final Boolean isLocalized;
    }
}
