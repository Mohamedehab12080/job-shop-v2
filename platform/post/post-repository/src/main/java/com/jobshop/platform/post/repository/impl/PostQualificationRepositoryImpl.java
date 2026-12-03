package com.jobshop.platform.post.repository.impl;

import com.jobshop.lib.logger.annotation.LogClass;
import com.jobshop.lib.sql.db.adapter.model.dto.PaginationInfo;
import com.jobshop.platform.post.api.repository.PostQualificationRepository;
import com.jobshop.platform.post.model.entity.PostQualification;
import com.jobshop.platform.post.model.filter.PostQualificationSearchFilter;
import com.jobshop.platform.post.repository.jpa.PostQualificationJPARepository;
import com.jobshop.platform.post.repository.query.PostQualificationQueryBuilder;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collection;
import java.util.List;

@Repository
@LogClass
@RequiredArgsConstructor
public class PostQualificationRepositoryImpl implements PostQualificationRepository {

    private final PostQualificationJPARepository jpaRepository;
    private final PostQualificationQueryBuilder queryBuilder;

    @Override
    @Transactional
    public List<PostQualification> replaceForPost(Long postId, List<PostQualification> qualifications) {
        if (postId != null) {
            List<PostQualification> existing = queryBuilder.selectAllByFilters(PostQualificationSearchFilter.builder()
                    .postId(postId)
                    .pagination(PaginationInfo.noPagination())
                    .build());
            if (!existing.isEmpty()) {
                jpaRepository.deleteAll(existing);
                jpaRepository.flush();
            }
        }
        if (qualifications == null || qualifications.isEmpty()) {
            return List.of();
        }
        return jpaRepository.saveAll(qualifications);
    }

    @Override
    public List<PostQualification> selectByPostId(Long postId) {
        if (postId == null) {
            return List.of();
        }
        return queryBuilder.selectAllByFilters(PostQualificationSearchFilter.builder()
                .postId(postId)
                .pagination(PaginationInfo.noPagination())
                .build());
    }

    @Override
    public List<PostQualification> selectByPostIds(Collection<Long> postIds) {
        if (postIds == null || postIds.isEmpty()) {
            return List.of();
        }
        return queryBuilder.selectAllByFilters(PostQualificationSearchFilter.builder()
                .postIds(postIds)
                .pagination(PaginationInfo.noPagination())
                .build());
    }

    @Override
    public List<PostQualification> selectAllByFilters(PostQualificationSearchFilter filter) {
        return queryBuilder.selectAllByFilters(filter != null ? filter : new PostQualificationSearchFilter());
    }

    @Override
    public Long countAllByFilters(PostQualificationSearchFilter filter) {
        return queryBuilder.countAllByFilters(filter != null ? filter : new PostQualificationSearchFilter());
    }
}
