package com.jobshop.platform.post.repository.impl;

import com.jobshop.platform.post.api.repository.PostSkillRepository;
import com.jobshop.platform.post.model.entity.PostSkill;
import com.jobshop.platform.post.repository.jpa.PostSkillJPARepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.Collections;
import java.util.List;

@Repository
@RequiredArgsConstructor
public class PostSkillRepositoryImpl implements PostSkillRepository {
    private final PostSkillJPARepository jpaRepository;

    @Override
    public List<PostSkill> replaceForPost(Long postId, List<PostSkill> skills) {
        jpaRepository.deleteByPostId(postId);
        jpaRepository.flush();
        if (skills == null || skills.isEmpty()) {
            return Collections.emptyList();
        }
        return jpaRepository.saveAll(skills);
    }

    @Override
    public List<PostSkill> selectByPostId(Long postId) {
        return jpaRepository.findByPostId(postId);
    }

    @Override
    public List<PostSkill> selectByPostIds(Collection<Long> postIds) {
        if (postIds == null || postIds.isEmpty()) {
            return Collections.emptyList();
        }
        return jpaRepository.findByPostIdIn(postIds);
    }
}
