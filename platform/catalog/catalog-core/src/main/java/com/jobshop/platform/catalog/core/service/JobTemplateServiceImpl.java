package com.jobshop.platform.catalog.core.service;

import com.jobshop.lib.common.model.exception.BusinessException;
import com.jobshop.lib.logger.annotation.LogClass;
import com.jobshop.lib.sql.db.adapter.model.entity.Title;
import com.jobshop.platform.catalog.api.repository.JobTemplateQualificationRepository;
import com.jobshop.platform.catalog.api.repository.JobTemplateRepository;
import com.jobshop.platform.catalog.api.repository.JobTemplateSkillRepository;
import com.jobshop.platform.catalog.api.service.FieldService;
import com.jobshop.platform.catalog.api.service.JobTemplateService;
import com.jobshop.platform.catalog.api.service.QualificationService;
import com.jobshop.platform.catalog.api.service.SkillService;
import com.jobshop.platform.catalog.api.spi.CompanyCatalogExclusionProvider;
import com.jobshop.platform.catalog.core.mapper.CatalogMapper;
import com.jobshop.platform.catalog.model.entity.Field;
import com.jobshop.platform.catalog.model.entity.JobTemplate;
import com.jobshop.platform.catalog.model.entity.JobTemplateQualification;
import com.jobshop.platform.catalog.model.entity.JobTemplateSkill;
import com.jobshop.platform.catalog.model.entity.Qualification;
import com.jobshop.platform.catalog.model.entity.Skill;
import com.jobshop.platform.catalog.model.enums.CatalogErrors;
import com.jobshop.platform.catalog.model.filter.JobTemplateSearchFilter;
import com.jobshop.platform.catalog.model.generated.JobTemplateDTO;
import com.jobshop.platform.catalog.model.generated.JobTemplateVTO;
import com.jobshop.platform.catalog.model.generated.QualificationVTO;
import com.jobshop.platform.catalog.model.generated.SkillVTO;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@LogClass
@RequiredArgsConstructor
public class JobTemplateServiceImpl implements JobTemplateService {

    private final JobTemplateRepository jobTemplateRepository;
    private final JobTemplateSkillRepository jobTemplateSkillRepository;
    private final JobTemplateQualificationRepository jobTemplateQualificationRepository;
    private final FieldService fieldService;
    private final SkillService skillService;
    private final QualificationService qualificationService;
    private final CatalogMapper catalogMapper;
    private final ObjectProvider<CompanyCatalogExclusionProvider> exclusionProvider;

    @Override
    @Transactional
    public JobTemplateVTO createJobTemplate(JobTemplateDTO request) {
        Title title = CatalogSupport.normalizeTitle(request.getTitle());
        if (jobTemplateRepository.selectByTitleEnIgnoreCase(title.getTitleEn()).isPresent()) {
            throw new BusinessException(CatalogErrors.JOB_TEMPLATE_ALREADY_EXISTS, title.getTitleEn());
        }

        Field field = request.getFieldId() != null ? fieldService.getFieldValidated(request.getFieldId()) : null;
        List<Skill> skills = skillService.getSkillsValidated(request.getSkillIds());
        List<Qualification> qualifications = qualificationService.getQualificationsValidated(request.getQualificationIds());

        JobTemplate saved = jobTemplateRepository.insert(JobTemplate.builder()
                .field(field)
                .title(title)
                .description(CatalogSupport.normalizeDescription(request.getDescription()))
                .build());

        if (!skills.isEmpty()) {
            List<JobTemplateSkill> skillLinks = skills.stream()
                    .map(skill -> JobTemplateSkill.builder().jobTemplate(saved).skill(skill).build())
                    .toList();
            jobTemplateSkillRepository.replaceForJobTemplate(saved.getId(), skillLinks);
        }
        if (!qualifications.isEmpty()) {
            List<JobTemplateQualification> qualLinks = qualifications.stream()
                    .map(q -> JobTemplateQualification.builder().jobTemplate(saved).qualification(q).build())
                    .toList();
            jobTemplateQualificationRepository.replaceForJobTemplate(saved.getId(), qualLinks);
        }

        return catalogMapper.toJobTemplateVTO(saved, skills, qualifications);
    }

    @Override
    @Transactional(readOnly = true)
    public List<JobTemplateVTO> getJobTemplates(String query, Long fieldId, Boolean companyScope, int page, int size) {
        Set<Long> excludeIds = null;
        if (Boolean.TRUE.equals(companyScope)) {
            CompanyCatalogExclusionProvider provider = exclusionProvider.getIfAvailable();
            if (provider != null) {
                excludeIds = provider.getAssignedJobTemplateIdsForCurrentCompany();
            }
        }
        JobTemplateSearchFilter.JobTemplateSearchFilterBuilder<?, ?> builder = JobTemplateSearchFilter.builder()
                .fieldId(fieldId);
        CatalogSupport.populateBrowseFilter(builder, query, page, size, excludeIds);

        List<JobTemplate> templates = jobTemplateRepository.selectAllByFilters(builder.build());
        if (templates.isEmpty()) {
            return Collections.emptyList();
        }
        List<Long> templateIds = templates.stream().map(JobTemplate::getId).toList();
        Map<Long, List<Skill>> skillsByTemplate = jobTemplateSkillRepository.findByJobTemplateIds(templateIds).stream()
                .collect(Collectors.groupingBy(
                        link -> link.getJobTemplate().getId(),
                        Collectors.mapping(JobTemplateSkill::getSkill, Collectors.toList())
                ));
        Map<Long, List<Qualification>> qualsByTemplate = jobTemplateQualificationRepository.findByJobTemplateIds(templateIds).stream()
                .collect(Collectors.groupingBy(
                        link -> link.getJobTemplate().getId(),
                        Collectors.mapping(JobTemplateQualification::getQualification, Collectors.toList())
                ));

        return templates.stream()
                .map(t -> catalogMapper.toJobTemplateVTO(
                        t,
                        skillsByTemplate.getOrDefault(t.getId(), Collections.emptyList()),
                        qualsByTemplate.getOrDefault(t.getId(), Collections.emptyList())
                ))
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public JobTemplateVTO getJobTemplateById(Long id) {
        JobTemplate template = getJobTemplateValidated(id);
        List<Skill> skills = jobTemplateSkillRepository.findByJobTemplateId(id).stream()
                .map(JobTemplateSkill::getSkill)
                .toList();
        List<Qualification> qualifications = jobTemplateQualificationRepository.findByJobTemplateId(id).stream()
                .map(JobTemplateQualification::getQualification)
                .toList();
        return catalogMapper.toJobTemplateVTO(template, skills, qualifications);
    }

    @Override
    @Transactional(readOnly = true)
    public List<SkillVTO> getJobTemplateSkills(Long jobTemplateId) {
        getJobTemplateValidated(jobTemplateId);
        List<Skill> skills = jobTemplateSkillRepository.findByJobTemplateId(jobTemplateId).stream()
                .map(JobTemplateSkill::getSkill)
                .toList();
        return catalogMapper.toSkillVTOList(skills);
    }

    @Override
    @Transactional(readOnly = true)
    public List<QualificationVTO> getJobTemplateQualifications(Long jobTemplateId) {
        getJobTemplateValidated(jobTemplateId);
        List<Qualification> qualifications = jobTemplateQualificationRepository.findByJobTemplateId(jobTemplateId).stream()
                .map(JobTemplateQualification::getQualification)
                .toList();
        return catalogMapper.toQualificationVTOList(qualifications);
    }

    @Override
    @Transactional(readOnly = true)
    public JobTemplate getJobTemplateValidated(Long id) {
        return jobTemplateRepository.selectById(id)
                .filter(t -> !Boolean.TRUE.equals(t.getSoftDeletion().getIsDeleted()))
                .orElseThrow(() -> new BusinessException(CatalogErrors.JOB_TEMPLATE_NOT_FOUND, id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<JobTemplate> getJobTemplatesValidated(Collection<Long> ids) {
        return CatalogSupport.resolveInOrder(
                ids,
                jobTemplateRepository::selectByIds,
                JobTemplate::getId,
                CatalogErrors.JOB_TEMPLATE_NOT_FOUND
        );
    }

    @Override
    @Transactional(readOnly = true)
    public List<String> getSkillNamesByJobTemplateId(Long jobTemplateId) {
        return jobTemplateSkillRepository.findByJobTemplateId(jobTemplateId).stream()
                .map(link -> link.getSkill().getTitle().getTitleEn())
                .toList();
    }
}
