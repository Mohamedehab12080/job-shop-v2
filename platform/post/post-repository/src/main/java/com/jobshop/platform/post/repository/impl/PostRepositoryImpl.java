package com.jobshop.platform.post.repository.impl;

import com.jobshop.lib.logger.annotation.LogClass;
import com.jobshop.lib.sql.db.adapter.model.dto.PaginationInfo;
import com.jobshop.lib.sql.db.adapter.model.dto.SortingInfo;
import com.jobshop.lib.sql.db.adapter.model.generated.OrderDirections;
import com.jobshop.platform.post.api.repository.PostRepository;
import com.jobshop.platform.post.model.entity.Post;
import com.jobshop.platform.post.model.enums.PostOrderAttribute;
import com.jobshop.platform.post.model.filter.PostSearchFilter;
import com.jobshop.platform.post.repository.jpa.PostJPARepository;
import com.jobshop.platform.post.repository.query.PostQueryBuilder;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

@Repository
@LogClass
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
        if (id == null) {
            return Optional.empty();
        }
        return queryBuilder.selectAllByFilters(PostSearchFilter.builder()
                        .id(id)
                        .isDeleted(false)
                        .pagination(PaginationInfo.builder().pageSize(1).build())
                        .build())
                .stream()
                .findFirst();
    }

    @Override
    public List<Post> selectByIds(Collection<Long> ids) {
        if (ids == null || ids.isEmpty()) {
            return List.of();
        }
        return queryBuilder.selectAllByFilters(PostSearchFilter.builder()
                .ids(ids)
                .isDeleted(false)
                .pagination(PaginationInfo.noPagination())
                .build());
    }

    @Override
    public List<Post> selectActiveByCompanyAdminId(Long companyAdminId) {
        if (companyAdminId == null) {
            return List.of();
        }
        return queryBuilder.selectAllByFilters(PostSearchFilter.builder()
                .companyId(companyAdminId)
                .isDeleted(false)
                .pagination(PaginationInfo.noPagination())
                .sorting(new SortingInfo<>(PostOrderAttribute.CREATED_ON, OrderDirections.DESC))
                .build());
    }

    @Override
    public List<Post> selectActiveByEmployerId(Long employerId) {
        if (employerId == null) {
            return List.of();
        }
        return queryBuilder.selectAllByFilters(PostSearchFilter.builder()
                .employerId(employerId)
                .isDeleted(false)
                .pagination(PaginationInfo.noPagination())
                .sorting(new SortingInfo<>(PostOrderAttribute.CREATED_ON, OrderDirections.DESC))
                .build());
    }

    @Override
    public List<Post> selectAllByFilters(PostSearchFilter filter) {
        return queryBuilder.selectAllByFilters(filter != null ? filter : new PostSearchFilter());
    }

    @Override
    public long countAllByFilters(PostSearchFilter filter) {
        return queryBuilder.countAllByFilters(filter != null ? filter : new PostSearchFilter());
    }
}
