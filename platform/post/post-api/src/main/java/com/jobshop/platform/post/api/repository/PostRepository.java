package com.jobshop.platform.post.api.repository;

import com.jobshop.platform.post.model.entity.Post;
import com.jobshop.platform.post.model.filter.PostSearchFilter;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

public interface PostRepository {
    Post insert(Post post);

    Post update(Post post);

    Optional<Post> selectById(Long id);

    List<Post> selectByIds(Collection<Long> ids);

    List<Post> selectActiveByCompanyAdminId(Long companyAdminId);

    List<Post> selectActiveByEmployerId(Long employerId);

    List<Post> selectAllByFilters(PostSearchFilter filter);

    long countAllByFilters(PostSearchFilter filter);
}
