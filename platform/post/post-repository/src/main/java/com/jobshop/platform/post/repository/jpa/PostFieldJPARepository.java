package com.jobshop.platform.post.repository.jpa;

import com.jobshop.platform.post.model.entity.PostField;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

public interface PostFieldJPARepository extends JpaRepository<PostField, Long> {
    Optional<PostField> findByPostId(Long postId);

    List<PostField> findByPostIdIn(Collection<Long> postIds);
}
