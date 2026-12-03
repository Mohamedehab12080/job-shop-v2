package com.jobshop.platform.user.repository.impl;

import com.jobshop.lib.logger.annotation.LogClass;
import com.jobshop.platform.user.api.repository.RoleRepository;
import com.jobshop.platform.user.model.entity.UsrRole;
import com.jobshop.platform.user.repository.jpa.UsrRoleJPARepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@LogClass
@RequiredArgsConstructor
public class RoleRepositoryImpl implements RoleRepository {
    private final UsrRoleJPARepository jpaRepository;

    @Override
    public Optional<UsrRole> selectById(Integer roleId) {
        return jpaRepository.findById(roleId);
    }

    @Override
    public List<String> selectScopeIdsByRoleId(Integer roleId) {
        return jpaRepository.findScopeIdsByRoleId(roleId);
    }
}
