package com.jobshop.platform.application.api.repository;

import com.jobshop.platform.application.model.entity.Application;
import com.jobshop.platform.application.model.filter.ApplicationSearchFilter;

import java.util.List;
import java.util.Optional;

public interface ApplicationRepository {
    Application insert(Application application);

    Application update(Application application);

    Optional<Application> selectById(Long id);

    Optional<Application> selectByJobSeekerIdAndPostId(Long jobSeekerId, Long postId);

    boolean existsActiveByJobSeekerIdAndPostId(Long jobSeekerId, Long postId);

    List<Application> selectByJobSeekerIdPaged(Long jobSeekerId, int page, int size);

    long countByJobSeekerId(Long jobSeekerId);

    List<Application> selectByPostIdOrderByMatchDesc(Long postId);

    List<Application> selectAllByFilters(ApplicationSearchFilter filter);

    Long countAllByFilters(ApplicationSearchFilter filter);
}
