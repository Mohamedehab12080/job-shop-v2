package com.jobshop.platform.post.repository.impl;

import com.jobshop.lib.logger.annotation.LogClass;
import com.jobshop.lib.sql.db.adapter.model.dto.PaginationInfo;
import com.jobshop.platform.post.api.repository.PostFieldRepository;
import com.jobshop.platform.post.model.entity.PostField;
import com.jobshop.platform.post.model.filter.PostFieldSearchFilter;
import com.jobshop.platform.post.repository.jpa.PostFieldJPARepository;
import com.jobshop.platform.post.repository.query.PostFieldQueryBuilder;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

@Repository
@LogClass
@RequiredArgsConstructor
public class PostFieldRepositoryImpl implements PostFieldRepository {

    private final PostFieldJPARepository jpaRepository;
    private final PostFieldQueryBuilder queryBuilder;

    @Override
    public PostField insert(PostField postField) {
        return jpaRepository.save(postField);
    }

    @Override
    public PostField update(PostField postField) {
        return jpaRepository.save(postField);
    }

    @Override
    public Optional<PostField> selectByPostId(Long postId) {
        if (postId == null) {
            return Optional.empty();
        }
        return queryBuilder.selectAllByFilters(PostFieldSearchFilter.builder()
                        .postId(postId)
                        .pagination(PaginationInfo.builder().pageSize(1).build())
                        .build())
                .stream()
                .findFirst();
    }

    @Override
    public List<PostField> selectByPostIds(Collection<Long> postIds) {
        if (postIds == null || postIds.isEmpty()) {
            return List.of();
        }
        return queryBuilder.selectAllByFilters(PostFieldSearchFilter.builder()
                .postIds(postIds)
                .pagination(PaginationInfo.noPagination())
                .build());
    }

    @Override
    public List<PostField> selectAllByFilters(PostFieldSearchFilter filter) {
        return queryBuilder.selectAllByFilters(filter != null ? filter : new PostFieldSearchFilter());
    }

    @Override
    public Long countAllByFilters(PostFieldSearchFilter filter) {
        return queryBuilder.countAllByFilters(filter != null ? filter : new PostFieldSearchFilter());
    }
}
