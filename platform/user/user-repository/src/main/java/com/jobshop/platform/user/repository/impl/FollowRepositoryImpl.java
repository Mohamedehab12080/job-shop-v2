package com.jobshop.platform.user.repository.impl;

import com.jobshop.lib.logger.annotation.LogClass;
import com.jobshop.lib.sql.db.adapter.model.dto.PaginationInfo;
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
        if (followerId == null || followingId == null) {
            return false;
        }
        return queryBuilder.countAllByFilters(FollowSearchFilter.builder()
                .followerId(followerId)
                .followingId(followingId)
                .build()) > 0;
    }

    @Override
    public Optional<Follow> selectByFollowerAndFollowing(Long followerId, Long followingId) {
        if (followerId == null || followingId == null) {
            return Optional.empty();
        }
        return queryBuilder.selectAllByFilters(FollowSearchFilter.builder()
                        .followerId(followerId)
                        .followingId(followingId)
                        .pagination(PaginationInfo.builder().pageSize(1).build())
                        .build())
                .stream()
                .findFirst();
    }

    @Override
    public long countFollowers(Long userId) {
        if (userId == null) {
            return 0L;
        }
        return queryBuilder.countAllByFilters(FollowSearchFilter.builder()
                .followingId(userId)
                .build());
    }

    @Override
    public long countFollowings(Long userId) {
        if (userId == null) {
            return 0L;
        }
        return queryBuilder.countAllByFilters(FollowSearchFilter.builder()
                .followerId(userId)
                .build());
    }

    @Override
    public List<User> selectFollowers(Long userId) {
        if (userId == null) {
            return List.of();
        }
        return queryBuilder.selectAllByFilters(FollowSearchFilter.builder()
                        .followingId(userId)
                        .fetchFollower(true)
                        .pagination(PaginationInfo.noPagination())
                        .build())
                .stream()
                .map(Follow::getFollower)
                .toList();
    }

    @Override
    public List<User> selectFollowings(Long userId) {
        if (userId == null) {
            return List.of();
        }
        return queryBuilder.selectAllByFilters(FollowSearchFilter.builder()
                        .followerId(userId)
                        .fetchFollowing(true)
                        .pagination(PaginationInfo.noPagination())
                        .build())
                .stream()
                .map(Follow::getFollowing)
                .toList();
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
