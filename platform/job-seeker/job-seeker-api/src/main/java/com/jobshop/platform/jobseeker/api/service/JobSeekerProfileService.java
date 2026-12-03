package com.jobshop.platform.jobseeker.api.service;

import com.jobshop.platform.jobseeker.model.entity.JobSeeker;
import com.jobshop.platform.jobseeker.model.generated.JobSeekerProfileVTO;
import com.jobshop.platform.jobseeker.model.generated.UpdateJobSeekerProfileRequest;
import com.jobshop.platform.jobseeker.model.generated.UpdatePictureRequest;

public interface JobSeekerProfileService {
    JobSeekerProfileVTO getMyProfile();

    JobSeekerProfileVTO updateMyProfile(UpdateJobSeekerProfileRequest request);

    JobSeekerProfileVTO updateMyPicture(UpdatePictureRequest request);

    JobSeekerProfileVTO getProfileById(Long jobSeekerId);

    JobSeeker getJobSeekerValidated(Long jobSeekerId);

    JobSeeker getOrCreateCurrentJobSeeker();
}
