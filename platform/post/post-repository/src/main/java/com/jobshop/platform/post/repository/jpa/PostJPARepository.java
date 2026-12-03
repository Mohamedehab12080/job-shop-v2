package com.jobshop.platform.post.repository.jpa;

import com.jobshop.platform.post.model.entity.Post;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PostJPARepository extends JpaRepository<Post, Long> {
}
