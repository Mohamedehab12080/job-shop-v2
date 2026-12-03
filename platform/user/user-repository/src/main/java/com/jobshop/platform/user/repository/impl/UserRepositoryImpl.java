package com.jobshop.platform.user.repository.impl;

import com.jobshop.lib.logger.annotation.LogClass;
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
        return jpaRepository.findById(id);
    }

    @Override
    public Optional<User> selectByEmail(String email) {
        return jpaRepository.findByEmailIgnoreCase(email);
    }

    @Override
    public boolean existsByEmail(String email) {
        return jpaRepository.existsByEmailIgnoreCase(email);
    }

    @Override
    public List<User> selectAllByFilters(UserSearchFilter filter) {
        return queryBuilder.selectAllByFilters(filter);
    }

    @Override
    public Long countAllByFilters(UserSearchFilter filter) {
        return queryBuilder.countAllByFilters(filter);
    }
}
