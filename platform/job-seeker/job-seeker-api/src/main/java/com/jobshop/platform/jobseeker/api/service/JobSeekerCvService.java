package com.jobshop.platform.jobseeker.api.service;

import com.jobshop.platform.jobseeker.model.entity.JobSeekerCv;
import com.jobshop.platform.jobseeker.model.generated.JobSeekerCvVTO;
import com.jobshop.platform.jobseeker.model.generated.JobSeekerStatusVTO;
import com.jobshop.platform.jobseeker.model.generated.UploadCvRequest;

import java.util.List;
import java.util.Optional;

public interface JobSeekerCvService {
    JobSeekerCvVTO uploadMyCv(UploadCvRequest request);

    JobSeekerCvVTO analyzeMyCv(Long cvId);

    List<JobSeekerCvVTO> getJobSeekerCvs(Long jobSeekerId);

    JobSeekerStatusVTO deleteMyCv(Long cvId);

    JobSeekerCv getCvValidatedForSeeker(Long jobSeekerId, Long cvId);

    Optional<JobSeekerCv> getLatestCv(Long jobSeekerId);
}
