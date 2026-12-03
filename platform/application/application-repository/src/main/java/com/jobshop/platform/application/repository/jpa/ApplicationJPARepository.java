package com.jobshop.platform.application.repository.jpa;

import com.jobshop.platform.application.model.entity.Application;
import com.jobshop.platform.application.model.enums.ApplicationStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ApplicationJPARepository extends JpaRepository<Application, Long> {
    Optional<Application> findByIdAndSoftDeletionIsDeletedFalse(Long id);

    Optional<Application> findByJobSeekerIdAndPostId(Long jobSeekerId, Long postId);

    boolean existsByJobSeekerIdAndPostIdAndSoftDeletionIsDeletedFalseAndStatusNot(
            Long jobSeekerId,
            Long postId,
            ApplicationStatus excludedStatus
    );

    Page<Application> findByJobSeekerIdAndSoftDeletionIsDeletedFalseOrderByCreationCreatedOnDesc(
            Long jobSeekerId,
            Pageable pageable
    );

    long countByJobSeekerIdAndSoftDeletionIsDeletedFalse(Long jobSeekerId);

    List<Application> findByPostIdAndSoftDeletionIsDeletedFalseAndStatusNotOrderByMatchPercentageDescCreationCreatedOnDesc(
            Long postId,
            ApplicationStatus excludedStatus
    );
}
