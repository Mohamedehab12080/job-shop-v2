package com.jobshop.platform.jobseeker.repository.jpa;

import com.jobshop.platform.jobseeker.model.entity.JobSeeker;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface JobSeekerJPARepository extends JpaRepository<JobSeeker, Long> {
    Optional<JobSeeker> findByIdAndSoftDeletionIsDeletedFalse(Long id);

    Optional<JobSeeker> findByUserIdAndSoftDeletionIsDeletedFalse(Long userId);
}
