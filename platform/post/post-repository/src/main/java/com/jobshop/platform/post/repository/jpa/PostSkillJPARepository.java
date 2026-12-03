package com.jobshop.platform.post.repository.jpa;

import com.jobshop.platform.post.model.entity.PostSkill;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Collection;
import java.util.List;

public interface PostSkillJPARepository extends JpaRepository<PostSkill, Long> {
    List<PostSkill> findByPostId(Long postId);

    List<PostSkill> findByPostIdIn(Collection<Long> postIds);

    void deleteByPostId(Long postId);
}
