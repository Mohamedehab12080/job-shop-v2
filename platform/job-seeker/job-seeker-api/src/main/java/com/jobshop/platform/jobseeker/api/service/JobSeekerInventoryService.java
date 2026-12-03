package com.jobshop.platform.jobseeker.api.service;

import com.jobshop.platform.jobseeker.model.generated.JobSeekerInventoryVTO;
import com.jobshop.platform.jobseeker.model.generated.JobSeekerStatusVTO;
import com.jobshop.platform.jobseeker.model.generated.SaveSkillsQualificationsRequest;

public interface JobSeekerInventoryService {
    JobSeekerInventoryVTO saveMySkillsAndQualifications(SaveSkillsQualificationsRequest request);

    JobSeekerInventoryVTO getMySkillsAndQualifications();

    JobSeekerInventoryVTO getSkillsAndQualifications(Long jobSeekerId);

    JobSeekerStatusVTO deleteMySkill(Long skillEntryId);

    JobSeekerStatusVTO deleteMyQualification(Long qualificationEntryId);
}
