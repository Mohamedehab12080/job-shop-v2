package com.jobshop.platform.user.repository.impl;

import com.jobshop.lib.logger.annotation.LogClass;
import com.jobshop.platform.user.api.repository.FollowRepository;
import com.jobshop.platform.user.model.entity.Follow;
import com.jobshop.platform.user.model.entity.User;
import com.jobshop.platform.user.model.filter.FollowSearchFilter;
import com.jobshop.platform.user.repository.jpa.FollowJPARepository;
import com.jobshop.platform.user.repository.query.FollowQueryBuilder;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@LogClass
@RequiredArgsConstructor
public class FollowRepositoryImpl implements FollowRepository {
    private final FollowJPARepository jpaRepository;
    private final FollowQueryBuilder queryBuilder;

    @Override
    public Follow insert(Follow follow) {
        return jpaRepository.save(follow);
    }

    @Override
    public void delete(Follow follow) {
        jpaRepository.delete(follow);
    }

    @Override
    public boolean existsByFollowerAndFollowing(Long followerId, Long followingId) {
        return jpaRepository.existsByFollowerIdAndFollowingId(followerId, followingId);
    }

    @Override
    public Optional<Follow> selectByFollowerAndFollowing(Long followerId, Long followingId) {
        return jpaRepository.findByFollowerIdAndFollowingId(followerId, followingId);
    }

    @Override
    public long countFollowers(Long userId) {
        return jpaRepository.countByFollowingId(userId);
    }

    @Override
    public long countFollowings(Long userId) {
        return jpaRepository.countByFollowerId(userId);
    }

    @Override
    public List<User> selectFollowers(Long userId) {
        return jpaRepository.findFollowersByUserId(userId);
    }

    @Override
    public List<User> selectFollowings(Long userId) {
        return jpaRepository.findFollowingsByUserId(userId);
    }

    @Override
    public List<Follow> selectAllByFilters(FollowSearchFilter filter) {
        return queryBuilder.selectAllByFilters(filter != null ? filter : new FollowSearchFilter());
    }

    @Override
    public Long countAllByFilters(FollowSearchFilter filter) {
        return queryBuilder.countAllByFilters(filter != null ? filter : new FollowSearchFilter());
    }
}
