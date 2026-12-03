package com.jobshop.platform.user.repository.jpa;

import com.jobshop.platform.user.model.entity.UsrRole;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UsrRoleJPARepository extends JpaRepository<UsrRole, Integer> {

    @Query("SELECT CAST(rs.scope.id AS string) FROM UsrRoleScope rs WHERE rs.role.id = :roleId")
    List<String> findScopeIdsByRoleId(@Param("roleId") Integer roleId);
}
