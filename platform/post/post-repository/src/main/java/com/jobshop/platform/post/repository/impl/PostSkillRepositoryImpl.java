package com.jobshop.platform.post.repository.impl;

import com.jobshop.lib.logger.annotation.LogClass;
import com.jobshop.lib.sql.db.adapter.model.dto.PaginationInfo;
import com.jobshop.platform.post.api.repository.PostSkillRepository;
import com.jobshop.platform.post.model.entity.PostSkill;
import com.jobshop.platform.post.model.filter.PostSkillSearchFilter;
import com.jobshop.platform.post.repository.jpa.PostSkillJPARepository;
import com.jobshop.platform.post.repository.query.PostSkillQueryBuilder;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collection;
import java.util.List;

@Repository
@LogClass
@RequiredArgsConstructor
public class PostSkillRepositoryImpl implements PostSkillRepository {

    private final PostSkillJPARepository jpaRepository;
    private final PostSkillQueryBuilder queryBuilder;

    @Override
    @Transactional
    public List<PostSkill> replaceForPost(Long postId, List<PostSkill> skills) {
        if (postId != null) {
            List<PostSkill> existing = queryBuilder.selectAllByFilters(PostSkillSearchFilter.builder()
                    .postId(postId)
                    .pagination(PaginationInfo.noPagination())
                    .build());
            if (!existing.isEmpty()) {
                jpaRepository.deleteAll(existing);
                jpaRepository.flush();
            }
        }
        if (skills == null || skills.isEmpty()) {
            return List.of();
        }
        return jpaRepository.saveAll(skills);
    }

    @Override
    public List<PostSkill> selectByPostId(Long postId) {
        if (postId == null) {
            return List.of();
        }
        return queryBuilder.selectAllByFilters(PostSkillSearchFilter.builder()
                .postId(postId)
                .pagination(PaginationInfo.noPagination())
                .build());
    }

    @Override
    public List<PostSkill> selectByPostIds(Collection<Long> postIds) {
        if (postIds == null || postIds.isEmpty()) {
            return List.of();
        }
        return queryBuilder.selectAllByFilters(PostSkillSearchFilter.builder()
                .postIds(postIds)
                .pagination(PaginationInfo.noPagination())
                .build());
    }

    @Override
    public List<PostSkill> selectAllByFilters(PostSkillSearchFilter filter) {
        return queryBuilder.selectAllByFilters(filter != null ? filter : new PostSkillSearchFilter());
    }

    @Override
    public Long countAllByFilters(PostSkillSearchFilter filter) {
        return queryBuilder.countAllByFilters(filter != null ? filter : new PostSkillSearchFilter());
    }
}
