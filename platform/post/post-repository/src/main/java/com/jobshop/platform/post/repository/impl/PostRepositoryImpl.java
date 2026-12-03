package com.jobshop.platform.post.repository.impl;

import com.jobshop.platform.post.api.repository.PostRepository;
import com.jobshop.platform.post.model.entity.Post;
import com.jobshop.platform.post.model.filter.PostSearchFilter;
import com.jobshop.platform.post.repository.jpa.PostJPARepository;
import com.jobshop.platform.post.repository.query.PostQueryBuilder;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class PostRepositoryImpl implements PostRepository {
    private final PostJPARepository jpaRepository;
    private final PostQueryBuilder queryBuilder;

    @Override
    public Post insert(Post post) {
        return jpaRepository.save(post);
    }

    @Override
    public Post update(Post post) {
        return jpaRepository.save(post);
    }

    @Override
    public Optional<Post> selectById(Long id) {
        return jpaRepository.findByIdAndSoftDeletionIsDeletedFalse(id);
    }

    @Override
    public List<Post> selectByIds(Collection<Long> ids) {
        if (ids == null || ids.isEmpty()) {
            return Collections.emptyList();
        }
        return jpaRepository.findByIdInAndSoftDeletionIsDeletedFalse(ids);
    }

    @Override
    public List<Post> selectActiveByCompanyAdminId(Long companyAdminId) {
        return jpaRepository.findByCompanyAdminIdAndSoftDeletionIsDeletedFalseOrderByCreationCreatedOnDesc(companyAdminId);
    }

    @Override
    public List<Post> selectActiveByEmployerId(Long employerId) {
        return jpaRepository.findByEmployerIdAndSoftDeletionIsDeletedFalseOrderByCreationCreatedOnDesc(employerId);
    }

    @Override
    public List<Post> selectAllByFilters(PostSearchFilter filter) {
        return queryBuilder.selectAllByFilters(filter);
    }

    @Override
    public long countAllByFilters(PostSearchFilter filter) {
        return queryBuilder.countAllByFilters(filter);
    }
}
