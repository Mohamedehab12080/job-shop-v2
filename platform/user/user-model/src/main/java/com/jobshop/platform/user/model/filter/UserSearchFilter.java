package com.jobshop.platform.user.model.filter;

import com.jobshop.lib.sql.db.adapter.model.dto.SearchFilter;
import com.jobshop.lib.sql.db.adapter.model.interfaces.SoftDeletionFiltered;
import com.jobshop.platform.user.model.enums.UserOrderAttribute;
import com.jobshop.platform.user.model.enums.UserRoleType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@Data
@SuperBuilder
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class UserSearchFilter extends SearchFilter<UserOrderAttribute> implements SoftDeletionFiltered {
    private String query;
    private String emailExact;
    private UserRoleType role;
    private Boolean isEnabled;
    private Boolean isDeleted;
}
