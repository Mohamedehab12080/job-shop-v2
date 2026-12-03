package com.jobshop.platform.user.repository.impl;

import com.jobshop.lib.logger.annotation.LogClass;
import com.jobshop.lib.sql.db.adapter.model.dto.PaginationInfo;
import com.jobshop.platform.user.api.repository.UserRepository;
import com.jobshop.platform.user.model.entity.User;
import com.jobshop.platform.user.model.filter.UserSearchFilter;
import com.jobshop.platform.user.repository.jpa.UserJPARepository;
import com.jobshop.platform.user.repository.query.UserQueryBuilder;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@LogClass
@RequiredArgsConstructor
public class UserRepositoryImpl implements UserRepository {

    private final UserJPARepository jpaRepository;
    private final UserQueryBuilder queryBuilder;

    @Override
    public User insert(User user) {
        return jpaRepository.save(user);
    }

    @Override
    public User update(User user) {
        return jpaRepository.save(user);
    }

    @Override
    public Optional<User> selectById(Long id) {
        if (id == null) {
            return Optional.empty();
        }
        return jpaRepository.findById(id);
    }

    @Override
    public Optional<User> selectByEmail(String email) {
        if (email == null || email.isBlank()) {
            return Optional.empty();
        }
        return queryBuilder.selectAllByFilters(UserSearchFilter.builder()
                        .emailExact(email)
                        .pagination(PaginationInfo.builder().pageSize(1).build())
                        .build())
                .stream()
                .findFirst();
    }

    @Override
    public boolean existsByEmail(String email) {
        if (email == null || email.isBlank()) {
            return false;
        }
        return queryBuilder.countAllByFilters(UserSearchFilter.builder()
                .emailExact(email)
                .build()) > 0;
    }

    @Override
    public List<User> selectAllByFilters(UserSearchFilter filter) {
        return queryBuilder.selectAllByFilters(filter != null ? filter : new UserSearchFilter());
    }

    @Override
    public Long countAllByFilters(UserSearchFilter filter) {
        return queryBuilder.countAllByFilters(filter != null ? filter : new UserSearchFilter());
    }
}
