package com.jobshop.platform.jobseeker.controller;

import com.jobshop.platform.jobseeker.api.service.JobSeekerInventoryService;
import com.jobshop.platform.jobseeker.controller.config.SecurityAPIScopes;
import com.jobshop.platform.jobseeker.controller.generated.JobSeekerInventoryController;
import com.jobshop.platform.jobseeker.model.generated.JobSeekerInventoryVTO;
import com.jobshop.platform.jobseeker.model.generated.JobSeekerStatusVTO;
import com.jobshop.platform.jobseeker.model.generated.SaveSkillsQualificationsRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.annotation.Secured;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class JobSeekerInventoryControllerImpl implements JobSeekerInventoryController {

    private final JobSeekerInventoryService inventoryService;

    @Override
    @Secured({SecurityAPIScopes.SC_MANAGE_SEEKER_SKILLS})
    public ResponseEntity<JobSeekerInventoryVTO> _saveMySkillsAndQualifications(SaveSkillsQualificationsRequest request) {
        return ResponseEntity.ok(inventoryService.saveMySkillsAndQualifications(request));
    }

    @Override
    @Secured({SecurityAPIScopes.SC_MANAGE_SEEKER_SKILLS})
    public ResponseEntity<JobSeekerInventoryVTO> _getMySkillsAndQualifications() {
        return ResponseEntity.ok(inventoryService.getMySkillsAndQualifications());
    }

    @Override
    @Secured({SecurityAPIScopes.SC_READ_SEEKER_PROFILE})
    public ResponseEntity<JobSeekerInventoryVTO> _getJobSeekerSkillsAndQualifications(Long jobSeekerId) {
        return ResponseEntity.ok(inventoryService.getSkillsAndQualifications(jobSeekerId));
    }

    @Override
    @Secured({SecurityAPIScopes.SC_MANAGE_SEEKER_SKILLS})
    public ResponseEntity<JobSeekerStatusVTO> _deleteMySkill(Long skillId) {
        return ResponseEntity.ok(inventoryService.deleteMySkill(skillId));
    }

    @Override
    @Secured({SecurityAPIScopes.SC_MANAGE_SEEKER_SKILLS})
    public ResponseEntity<JobSeekerStatusVTO> _deleteMyQualification(Long qualificationId) {
        return ResponseEntity.ok(inventoryService.deleteMyQualification(qualificationId));
    }
}
