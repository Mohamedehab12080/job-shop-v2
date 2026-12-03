package com.jobshop.platform.jobseeker.repository.jpa;

import com.jobshop.platform.jobseeker.model.entity.JobSeekerQualification;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface JobSeekerQualificationJPARepository extends JpaRepository<JobSeekerQualification, Long> {
    Optional<JobSeekerQualification> findByIdAndSoftDeletionIsDeletedFalse(Long id);

    Optional<JobSeekerQualification> findByJobSeekerIdAndQualificationId(Long jobSeekerId, Long qualificationId);

    List<JobSeekerQualification> findByJobSeekerIdAndSoftDeletionIsDeletedFalse(Long jobSeekerId);
}
