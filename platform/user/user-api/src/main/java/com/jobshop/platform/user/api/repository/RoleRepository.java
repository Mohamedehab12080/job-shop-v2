package com.jobshop.platform.user.api.repository;

import com.jobshop.platform.user.model.entity.UsrRole;
import com.jobshop.platform.user.model.filter.RoleSearchFilter;

import java.util.List;
import java.util.Optional;

public interface RoleRepository {
    Optional<UsrRole> selectById(Integer roleId);

    List<String> selectScopeIdsByRoleId(Integer roleId);

    List<UsrRole> selectAllByFilters(RoleSearchFilter filter);

    Long countAllByFilters(RoleSearchFilter filter);
}
