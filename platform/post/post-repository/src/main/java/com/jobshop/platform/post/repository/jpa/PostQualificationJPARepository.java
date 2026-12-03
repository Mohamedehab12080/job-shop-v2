package com.jobshop.platform.post.repository.jpa;

import com.jobshop.platform.post.model.entity.PostQualification;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Collection;
import java.util.List;

public interface PostQualificationJPARepository extends JpaRepository<PostQualification, Long> {
    List<PostQualification> findByPostId(Long postId);

    List<PostQualification> findByPostIdIn(Collection<Long> postIds);

    void deleteByPostId(Long postId);
}
