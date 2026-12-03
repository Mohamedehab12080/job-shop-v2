package com.jobshop.platform.post.api.repository;

import com.jobshop.platform.post.model.entity.PostSkill;
import com.jobshop.platform.post.model.filter.PostSkillSearchFilter;

import java.util.Collection;
import java.util.List;

public interface PostSkillRepository {
    List<PostSkill> replaceForPost(Long postId, List<PostSkill> skills);

    List<PostSkill> selectByPostId(Long postId);

    List<PostSkill> selectByPostIds(Collection<Long> postIds);

    List<PostSkill> selectAllByFilters(PostSkillSearchFilter filter);

    Long countAllByFilters(PostSkillSearchFilter filter);
}
