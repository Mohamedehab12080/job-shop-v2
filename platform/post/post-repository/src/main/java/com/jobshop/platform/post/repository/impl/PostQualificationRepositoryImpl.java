package com.jobshop.platform.post.repository.impl;

import com.jobshop.platform.post.api.repository.PostQualificationRepository;
import com.jobshop.platform.post.model.entity.PostQualification;
import com.jobshop.platform.post.model.filter.PostQualificationSearchFilter;
import com.jobshop.platform.post.repository.jpa.PostQualificationJPARepository;
import com.jobshop.platform.post.repository.query.PostQualificationQueryBuilder;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.Collections;
import java.util.List;

@Repository
@RequiredArgsConstructor
public class PostQualificationRepositoryImpl implements PostQualificationRepository {
    private final PostQualificationJPARepository jpaRepository;
    private final PostQualificationQueryBuilder queryBuilder;

    @Override
    public List<PostQualification> replaceForPost(Long postId, List<PostQualification> qualifications) {
        jpaRepository.deleteByPostId(postId);
        jpaRepository.flush();
        if (qualifications == null || qualifications.isEmpty()) {
            return Collections.emptyList();
        }
        return jpaRepository.saveAll(qualifications);
    }

    @Override
    public List<PostQualification> selectByPostId(Long postId) {
        return jpaRepository.findByPostId(postId);
    }

    @Override
    public List<PostQualification> selectByPostIds(Collection<Long> postIds) {
        if (postIds == null || postIds.isEmpty()) {
            return Collections.emptyList();
        }
        return jpaRepository.findByPostIdIn(postIds);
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
