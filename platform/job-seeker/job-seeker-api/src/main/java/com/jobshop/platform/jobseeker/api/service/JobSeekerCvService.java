package com.jobshop.platform.jobseeker.api.service;

import com.jobshop.platform.jobseeker.model.generated.JobSeekerCvVTO;
import com.jobshop.platform.jobseeker.model.generated.JobSeekerStatusVTO;
import com.jobshop.platform.jobseeker.model.generated.UploadCvRequest;

import java.util.List;

public interface JobSeekerCvService {
    JobSeekerCvVTO uploadMyCv(UploadCvRequest request);

    List<JobSeekerCvVTO> getJobSeekerCvs(Long jobSeekerId);

    JobSeekerStatusVTO deleteMyCv(Long cvId);
}
