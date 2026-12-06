package com.jobshop.platform.jobseeker.controller;

import com.jobshop.platform.jobseeker.api.service.JobSeekerCvService;
import com.jobshop.platform.jobseeker.api.service.JobSeekerProfileService;
import com.jobshop.platform.jobseeker.controller.config.SecurityAPIScopes;
import com.jobshop.platform.jobseeker.controller.generated.JobSeekerProfileController;
import com.jobshop.platform.jobseeker.model.generated.JobSeekerCvVTO;
import com.jobshop.platform.jobseeker.model.generated.JobSeekerProfileVTO;
import com.jobshop.platform.jobseeker.model.generated.JobSeekerStatusVTO;
import com.jobshop.platform.jobseeker.model.generated.UpdateJobSeekerProfileRequest;
import com.jobshop.platform.jobseeker.model.generated.UpdatePictureRequest;
import com.jobshop.platform.jobseeker.model.generated.UploadCvRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.annotation.Secured;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class JobSeekerProfileControllerImpl implements JobSeekerProfileController {

    private final JobSeekerProfileService profileService;
    private final JobSeekerCvService cvService;

    @Override
    @Secured({SecurityAPIScopes.SC_MANAGE_SEEKER_PROFILE})
    public ResponseEntity<JobSeekerProfileVTO> _getMyJobSeekerProfile() {
        return ResponseEntity.ok(profileService.getMyProfile());
    }

    @Override
    @Secured({SecurityAPIScopes.SC_MANAGE_SEEKER_PROFILE})
    public ResponseEntity<JobSeekerProfileVTO> _updateMyJobSeekerProfile(UpdateJobSeekerProfileRequest request) {
        return ResponseEntity.ok(profileService.updateMyProfile(request));
    }

    @Override
    @Secured({SecurityAPIScopes.SC_MANAGE_SEEKER_PROFILE})
    public ResponseEntity<JobSeekerProfileVTO> _updateMyPicture(UpdatePictureRequest request) {
        return ResponseEntity.ok(profileService.updateMyPicture(request));
    }

    @Override
    @Secured({SecurityAPIScopes.SC_READ_SEEKER_PROFILE})
    public ResponseEntity<JobSeekerProfileVTO> _getJobSeekerProfileById(Long jobSeekerId) {
        return ResponseEntity.ok(profileService.getProfileById(jobSeekerId));
    }

    @Override
    @Secured({SecurityAPIScopes.SC_MANAGE_SEEKER_PROFILE})
    public ResponseEntity<JobSeekerCvVTO> _uploadMyCv(UploadCvRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(cvService.uploadMyCv(request));
    }

    @Override
    @Secured({SecurityAPIScopes.SC_READ_SEEKER_PROFILE})
    public ResponseEntity<List<JobSeekerCvVTO>> _getJobSeekerCvs(Long jobSeekerId) {
        return ResponseEntity.ok(cvService.getJobSeekerCvs(jobSeekerId));
    }

    @Override
    @Secured({SecurityAPIScopes.SC_MANAGE_SEEKER_PROFILE})
    public ResponseEntity<JobSeekerStatusVTO> _deleteMyCv(Long cvId) {
        return ResponseEntity.ok(cvService.deleteMyCv(cvId));
    }

    @Override
    @Secured({SecurityAPIScopes.SC_MANAGE_SEEKER_PROFILE})
    public ResponseEntity<JobSeekerCvVTO> _analyzeMyCv(Long cvId) {
        return ResponseEntity.ok(cvService.analyzeMyCv(cvId));
    }
}
