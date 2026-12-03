package com.jobshop.platform.jobseeker.model.enums;

import com.jobshop.lib.common.model.interfaces.Domains;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.experimental.Accessors;

@Getter
@Accessors(fluent = true)
@AllArgsConstructor
public enum JobSeekerDomains implements Domains {
    JOB_SEEKER(2401, "jobshop.platform.job-seeker.job-seeker"),
    JOB_SEEKER_SKILL(2402, "jobshop.platform.job-seeker.skill"),
    JOB_SEEKER_CV(2403, "jobshop.platform.job-seeker.cv");

    private final Integer id;
    private final String destination;
}
