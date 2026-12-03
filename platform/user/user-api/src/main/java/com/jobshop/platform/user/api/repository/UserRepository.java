package com.jobshop.platform.user.api.repository;

import com.jobshop.platform.user.model.entity.User;
import com.jobshop.platform.user.model.filter.UserSearchFilter;

import java.util.List;
import java.util.Optional;

public interface UserRepository {
    User insert(User user);

    User update(User user);

    Optional<User> selectById(Long id);

    Optional<User> selectByEmail(String email);

    boolean existsByEmail(String email);

    List<User> selectAllByFilters(UserSearchFilter filter);

    Long countAllByFilters(UserSearchFilter filter);
}
