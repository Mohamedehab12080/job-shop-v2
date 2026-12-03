package com.jobshop.platform.application.repository.impl;

import com.jobshop.platform.application.api.repository.ApplicationRepository;
import com.jobshop.platform.application.model.entity.Application;
import com.jobshop.platform.application.model.enums.ApplicationStatus;
import com.jobshop.platform.application.model.filter.ApplicationSearchFilter;
import com.jobshop.platform.application.repository.jpa.ApplicationJPARepository;
import com.jobshop.platform.application.repository.query.ApplicationQueryBuilder;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class ApplicationRepositoryImpl implements ApplicationRepository {
    private final ApplicationJPARepository jpaRepository;
    private final ApplicationQueryBuilder queryBuilder;

    @Override
    public Application insert(Application application) {
        return jpaRepository.save(application);
    }

    @Override
    public Application update(Application application) {
        return jpaRepository.save(application);
    }

    @Override
    public Optional<Application> selectById(Long id) {
        return jpaRepository.findByIdAndSoftDeletionIsDeletedFalse(id);
    }

    @Override
    public Optional<Application> selectByJobSeekerIdAndPostId(Long jobSeekerId, Long postId) {
        return jpaRepository.findByJobSeekerIdAndPostId(jobSeekerId, postId);
    }

    @Override
    public boolean existsActiveByJobSeekerIdAndPostId(Long jobSeekerId, Long postId) {
        return jpaRepository.existsByJobSeekerIdAndPostIdAndSoftDeletionIsDeletedFalseAndStatusNot(
                jobSeekerId,
                postId,
                ApplicationStatus.WITHDRAWN
        );
    }

    @Override
    public List<Application> selectByJobSeekerIdPaged(Long jobSeekerId, int page, int size) {
        return jpaRepository
                .findByJobSeekerIdAndSoftDeletionIsDeletedFalseOrderByCreationCreatedOnDesc(
                        jobSeekerId,
                        PageRequest.of(page, size)
                )
                .getContent();
    }

    @Override
    public long countByJobSeekerId(Long jobSeekerId) {
        return jpaRepository.countByJobSeekerIdAndSoftDeletionIsDeletedFalse(jobSeekerId);
    }

    @Override
    public List<Application> selectByPostIdOrderByMatchDesc(Long postId) {
        return jpaRepository
                .findByPostIdAndSoftDeletionIsDeletedFalseAndStatusNotOrderByMatchPercentageDescCreationCreatedOnDesc(
                        postId,
                        ApplicationStatus.WITHDRAWN
                );
    }

    @Override
    public List<Application> selectAllByFilters(ApplicationSearchFilter filter) {
        return queryBuilder.selectAllByFilters(filter != null ? filter : new ApplicationSearchFilter());
    }

    @Override
    public Long countAllByFilters(ApplicationSearchFilter filter) {
        return queryBuilder.countAllByFilters(filter != null ? filter : new ApplicationSearchFilter());
    }
}
