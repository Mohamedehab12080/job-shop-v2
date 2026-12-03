package com.jobshop.platform.catalog.controller;

import com.jobshop.platform.catalog.api.service.QualificationService;
import com.jobshop.platform.catalog.controller.config.SecurityAPIScopes;
import com.jobshop.platform.catalog.controller.generated.QualificationController;
import com.jobshop.platform.catalog.model.generated.QualificationDTO;
import com.jobshop.platform.catalog.model.generated.QualificationVTO;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.annotation.Secured;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class QualificationControllerImpl implements QualificationController {

    private final QualificationService qualificationService;

    @Override
    @Secured({SecurityAPIScopes.SC_MANAGE_CATALOG})
    public ResponseEntity<QualificationVTO> _createQualification(QualificationDTO request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(qualificationService.createQualification(request));
    }

    @Override
    @Secured({SecurityAPIScopes.SC_READ_CATALOG})
    public ResponseEntity<QualificationVTO> _getQualificationById(Long id) {
        return ResponseEntity.ok(qualificationService.getQualificationById(id));
    }

    @Override
    @Secured({SecurityAPIScopes.SC_READ_CATALOG})
    public ResponseEntity<List<QualificationVTO>> _getQualifications(String query, Integer page, Integer size) {
        int safePage = page != null ? page : 0;
        int safeSize = size != null ? size : 50;
        return ResponseEntity.ok(qualificationService.getQualifications(query, safePage, safeSize));
    }
}
