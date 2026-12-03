package com.jobshop.platform.catalog.controller;

import com.jobshop.platform.catalog.api.service.FieldService;
import com.jobshop.platform.catalog.controller.config.SecurityAPIScopes;
import com.jobshop.platform.catalog.controller.generated.FieldController;
import com.jobshop.platform.catalog.model.generated.FieldDTO;
import com.jobshop.platform.catalog.model.generated.FieldVTO;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.annotation.Secured;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class FieldControllerImpl implements FieldController {

    private final FieldService fieldService;

    @Override
    @Secured({SecurityAPIScopes.SC_MANAGE_CATALOG})
    public ResponseEntity<FieldVTO> _createField(FieldDTO request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(fieldService.createField(request));
    }

    @Override
    @Secured({SecurityAPIScopes.SC_READ_CATALOG})
    public ResponseEntity<FieldVTO> _getFieldById(Long id) {
        return ResponseEntity.ok(fieldService.getFieldById(id));
    }

    @Override
    @Secured({SecurityAPIScopes.SC_READ_CATALOG})
    public ResponseEntity<List<FieldVTO>> _getFields(String query, Boolean availableForCompany, Integer page, Integer size) {
        int safePage = page != null ? page : 0;
        int safeSize = size != null ? size : 50;
        return ResponseEntity.ok(fieldService.getFields(query, availableForCompany, safePage, safeSize));
    }
}
