package com.jobshop.platform.user.repository.impl;

import com.jobshop.lib.logger.annotation.LogClass;
import com.jobshop.platform.user.api.repository.RoleRepository;
import com.jobshop.platform.user.model.entity.UsrRole;
import com.jobshop.platform.user.model.filter.RoleSearchFilter;
import com.jobshop.platform.user.repository.jpa.UsrRoleJPARepository;
import com.jobshop.platform.user.repository.query.RoleQueryBuilder;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@LogClass
@RequiredArgsConstructor
public class RoleRepositoryImpl implements RoleRepository {
    private final UsrRoleJPARepository jpaRepository;
    private final RoleQueryBuilder queryBuilder;

    @Override
    public Optional<UsrRole> selectById(Integer roleId) {
        return jpaRepository.findById(roleId);
    }

    @Override
    public List<String> selectScopeIdsByRoleId(Integer roleId) {
        return jpaRepository.findScopeIdsByRoleId(roleId);
    }

    @Override
    public List<UsrRole> selectAllByFilters(RoleSearchFilter filter) {
        return queryBuilder.selectAllByFilters(filter != null ? filter : new RoleSearchFilter());
    }

    @Override
    public Long countAllByFilters(RoleSearchFilter filter) {
        return queryBuilder.countAllByFilters(filter != null ? filter : new RoleSearchFilter());
    }
}
