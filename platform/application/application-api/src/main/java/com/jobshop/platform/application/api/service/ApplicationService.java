package com.jobshop.platform.application.api.service;

import com.jobshop.platform.application.model.generated.ApplicationEligibilityVTO;
import com.jobshop.platform.application.model.generated.ApplicationPageVTO;
import com.jobshop.platform.application.model.generated.ApplicationStatusVTO;
import com.jobshop.platform.application.model.generated.ApplicationVTO;
import com.jobshop.platform.application.model.generated.ApplyRequest;

import java.util.List;

public interface ApplicationService {
    ApplicationEligibilityVTO checkApplicationEligibility(Long postId);

    ApplicationVTO submitApplication(Long postId, ApplyRequest request);

    ApplicationPageVTO getMyApplications(Integer page, Integer size);

    List<ApplicationVTO> getRankedPostApplications(Long postId);

    ApplicationVTO acceptApplication(Long applicationId);

    ApplicationVTO rejectApplication(Long applicationId);

    ApplicationStatusVTO withdrawApplication(Long applicationId);
}
