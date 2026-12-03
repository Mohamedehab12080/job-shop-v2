package com.jobshop.platform.catalog.core.service;

import com.jobshop.lib.common.model.exception.BusinessException;
import com.jobshop.lib.logger.annotation.LogClass;
import com.jobshop.lib.sql.db.adapter.model.entity.Title;
import com.jobshop.platform.catalog.api.repository.SkillRepository;
import com.jobshop.platform.catalog.api.service.SkillService;
import com.jobshop.platform.catalog.core.mapper.CatalogMapper;
import com.jobshop.platform.catalog.model.entity.Skill;
import com.jobshop.platform.catalog.model.enums.CatalogErrors;
import com.jobshop.platform.catalog.model.filter.SkillSearchFilter;
import com.jobshop.platform.catalog.model.generated.SkillDTO;
import com.jobshop.platform.catalog.model.generated.SkillVTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collection;
import java.util.List;

@Service
@LogClass
@RequiredArgsConstructor
public class SkillServiceImpl implements SkillService {

    private final SkillRepository skillRepository;
    private final CatalogMapper catalogMapper;

    @Override
    @Transactional
    public SkillVTO createSkill(SkillDTO request) {
        Title title = CatalogSupport.normalizeTitle(request.getTitle());
        if (skillRepository.selectByTitleEnIgnoreCase(title.getTitleEn()).isPresent()) {
            throw new BusinessException(CatalogErrors.SKILL_ALREADY_EXISTS, title.getTitleEn());
        }
        Skill entity = Skill.builder()
                .title(title)
                .build();
        return catalogMapper.toSkillVTO(skillRepository.insert(entity));
    }

    @Override
    @Transactional(readOnly = true)
    public List<SkillVTO> getSkills(String query, int page, int size) {
        SkillSearchFilter.SkillSearchFilterBuilder<?, ?> builder = SkillSearchFilter.builder();
        CatalogSupport.populateBrowseFilter(builder, query, page, size, null);
        return catalogMapper.toSkillVTOList(skillRepository.selectAllByFilters(builder.build()));
    }

    @Override
    @Transactional(readOnly = true)
    public SkillVTO getSkillById(Long id) {
        return catalogMapper.toSkillVTO(getSkillValidated(id));
    }

    @Override
    @Transactional(readOnly = true)
    public Skill getSkillValidated(Long id) {
        return skillRepository.selectById(id)
                .filter(s -> !Boolean.TRUE.equals(s.getSoftDeletion().getIsDeleted()))
                .orElseThrow(() -> new BusinessException(CatalogErrors.SKILL_NOT_FOUND, id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<Skill> getSkillsValidated(Collection<Long> ids) {
        return CatalogSupport.resolveInOrder(
                ids,
                skillRepository::selectByIds,
                Skill::getId,
                CatalogErrors.SKILL_NOT_FOUND
        );
    }
}
