package com.jobshop.platform.post.api.repository;

import com.jobshop.platform.post.model.entity.PostSkill;

import java.util.Collection;
import java.util.List;

public interface PostSkillRepository {
    List<PostSkill> replaceForPost(Long postId, List<PostSkill> skills);

    List<PostSkill> selectByPostId(Long postId);

    List<PostSkill> selectByPostIds(Collection<Long> postIds);
}
