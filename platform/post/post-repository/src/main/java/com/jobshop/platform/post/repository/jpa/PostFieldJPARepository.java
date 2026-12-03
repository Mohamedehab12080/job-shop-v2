package com.jobshop.platform.post.repository.jpa;

import com.jobshop.platform.post.model.entity.PostField;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PostFieldJPARepository extends JpaRepository<PostField, Long> {
}
