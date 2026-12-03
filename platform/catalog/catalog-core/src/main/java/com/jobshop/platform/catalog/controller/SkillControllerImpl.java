package com.jobshop.platform.catalog.controller;

import com.jobshop.platform.catalog.api.service.SkillService;
import com.jobshop.platform.catalog.controller.config.SecurityAPIScopes;
import com.jobshop.platform.catalog.controller.generated.SkillController;
import com.jobshop.platform.catalog.model.generated.SkillDTO;
import com.jobshop.platform.catalog.model.generated.SkillVTO;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.annotation.Secured;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class SkillControllerImpl implements SkillController {

    private final SkillService skillService;

    @Override
    @Secured({SecurityAPIScopes.SC_MANAGE_CATALOG})
    public ResponseEntity<SkillVTO> _createSkill(SkillDTO request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(skillService.createSkill(request));
    }

    @Override
    @Secured({SecurityAPIScopes.SC_READ_CATALOG})
    public ResponseEntity<SkillVTO> _getSkillById(Long id) {
        return ResponseEntity.ok(skillService.getSkillById(id));
    }

    @Override
    @Secured({SecurityAPIScopes.SC_READ_CATALOG})
    public ResponseEntity<List<SkillVTO>> _getSkills(String query, Integer page, Integer size) {
        int safePage = page != null ? page : 0;
        int safeSize = size != null ? size : 50;
        return ResponseEntity.ok(skillService.getSkills(query, safePage, safeSize));
    }
}
