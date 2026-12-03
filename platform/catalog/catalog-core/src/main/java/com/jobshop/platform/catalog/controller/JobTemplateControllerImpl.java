package com.jobshop.platform.catalog.controller;

import com.jobshop.platform.catalog.api.service.JobTemplateService;
import com.jobshop.platform.catalog.controller.config.SecurityAPIScopes;
import com.jobshop.platform.catalog.controller.generated.JobTemplateController;
import com.jobshop.platform.catalog.model.generated.JobTemplateDTO;
import com.jobshop.platform.catalog.model.generated.JobTemplateVTO;
import com.jobshop.platform.catalog.model.generated.QualificationVTO;
import com.jobshop.platform.catalog.model.generated.SkillVTO;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.annotation.Secured;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class JobTemplateControllerImpl implements JobTemplateController {

    private final JobTemplateService jobTemplateService;

    @Override
    @Secured({SecurityAPIScopes.SC_MANAGE_CATALOG})
    public ResponseEntity<JobTemplateVTO> _createJobTemplate(JobTemplateDTO request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(jobTemplateService.createJobTemplate(request));
    }

    @Override
    @Secured({SecurityAPIScopes.SC_READ_CATALOG})
    public ResponseEntity<JobTemplateVTO> _getJobTemplateById(Long id) {
        return ResponseEntity.ok(jobTemplateService.getJobTemplateById(id));
    }

    @Override
    @Secured({SecurityAPIScopes.SC_READ_CATALOG})
    public ResponseEntity<List<QualificationVTO>> _getJobTemplateQualifications(Long id) {
        return ResponseEntity.ok(jobTemplateService.getJobTemplateQualifications(id));
    }

    @Override
    @Secured({SecurityAPIScopes.SC_READ_CATALOG})
    public ResponseEntity<List<SkillVTO>> _getJobTemplateSkills(Long id) {
        return ResponseEntity.ok(jobTemplateService.getJobTemplateSkills(id));
    }

    @Override
    @Secured({SecurityAPIScopes.SC_READ_CATALOG})
    public ResponseEntity<List<JobTemplateVTO>> _getJobTemplates(
            String query, Long fieldId, Boolean companyScope, Integer page, Integer size) {
        int safePage = page != null ? page : 0;
        int safeSize = size != null ? size : 50;
        return ResponseEntity.ok(jobTemplateService.getJobTemplates(query, fieldId, companyScope, safePage, safeSize));
    }
}
