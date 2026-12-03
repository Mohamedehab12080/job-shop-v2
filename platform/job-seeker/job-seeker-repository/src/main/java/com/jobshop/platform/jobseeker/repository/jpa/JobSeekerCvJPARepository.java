package com.jobshop.platform.jobseeker.repository.jpa;

import com.jobshop.platform.jobseeker.model.entity.JobSeekerCv;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface JobSeekerCvJPARepository extends JpaRepository<JobSeekerCv, Long> {
    Optional<JobSeekerCv> findByIdAndSoftDeletionIsDeletedFalse(Long id);

    List<JobSeekerCv> findByJobSeekerIdAndSoftDeletionIsDeletedFalse(Long jobSeekerId);
}
