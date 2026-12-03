package com.jobshop.platform.user.api.repository;

import com.jobshop.platform.user.model.entity.Follow;
import com.jobshop.platform.user.model.entity.User;
import com.jobshop.platform.user.model.filter.FollowSearchFilter;

import java.util.List;
import java.util.Optional;

public interface FollowRepository {
    Follow insert(Follow follow);

    void delete(Follow follow);

    boolean existsByFollowerAndFollowing(Long followerId, Long followingId);

    Optional<Follow> selectByFollowerAndFollowing(Long followerId, Long followingId);

    long countFollowers(Long userId);

    long countFollowings(Long userId);

    List<User> selectFollowers(Long userId);

    List<User> selectFollowings(Long userId);

    List<Follow> selectAllByFilters(FollowSearchFilter filter);

    Long countAllByFilters(FollowSearchFilter filter);
}
