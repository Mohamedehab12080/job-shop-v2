package com.jobshop.platform.jobseeker.repository.impl;

import com.jobshop.platform.jobseeker.api.repository.JobSeekerProfileRepository;
import com.jobshop.platform.jobseeker.model.entity.JobSeekerProfile;
import com.jobshop.platform.jobseeker.repository.jpa.JobSeekerProfileJPARepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class JobSeekerProfileRepositoryImpl implements JobSeekerProfileRepository {
    private final JobSeekerProfileJPARepository jpaRepository;

    @Override
    public JobSeekerProfile insert(JobSeekerProfile profile) {
        return jpaRepository.save(profile);
    }

    @Override
    public JobSeekerProfile update(JobSeekerProfile profile) {
        return jpaRepository.save(profile);
    }

    @Override
    public Optional<JobSeekerProfile> selectByJobSeekerId(Long jobSeekerId) {
        return jpaRepository.findByJobSeekerId(jobSeekerId);
    }
}
