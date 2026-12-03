package com.jobshop.platform.post.api.repository;

import com.jobshop.platform.post.model.entity.PostField;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

public interface PostFieldRepository {
    PostField insert(PostField postField);

    PostField update(PostField postField);

    Optional<PostField> selectByPostId(Long postId);

    List<PostField> selectByPostIds(Collection<Long> postIds);
}
