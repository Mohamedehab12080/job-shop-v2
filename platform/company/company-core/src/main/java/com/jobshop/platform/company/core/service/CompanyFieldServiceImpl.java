package com.jobshop.platform.company.core.service;

import com.jobshop.lib.common.model.exception.BusinessException;
import com.jobshop.lib.logger.annotation.LogClass;
import com.jobshop.platform.catalog.api.service.FieldService;
import com.jobshop.platform.catalog.api.service.JobTemplateService;
import com.jobshop.platform.catalog.api.service.QualificationService;
import com.jobshop.platform.catalog.api.service.SkillService;
import com.jobshop.platform.catalog.model.entity.Field;
import com.jobshop.platform.catalog.model.entity.JobTemplate;
import com.jobshop.platform.catalog.model.entity.Qualification;
import com.jobshop.platform.catalog.model.entity.Skill;
import com.jobshop.platform.company.api.repository.CompanyFieldRepository;
import com.jobshop.platform.company.api.repository.EmployerFieldRepository;
import com.jobshop.platform.company.api.service.CompanyFieldService;
import com.jobshop.platform.company.api.service.CompanyService;
import com.jobshop.platform.company.core.mapper.CompanyMapper;
import com.jobshop.platform.company.model.entity.CompanyAdmin;
import com.jobshop.platform.company.model.entity.CompanyField;
import com.jobshop.platform.company.model.entity.CompanyFieldJob;
import com.jobshop.platform.company.model.entity.CompanyFieldQualification;
import com.jobshop.platform.company.model.entity.CompanyFieldSkill;
import com.jobshop.platform.company.model.enums.CompanyErrors;
import com.jobshop.platform.company.model.generated.CompanyFieldJobVTO;
import com.jobshop.platform.company.model.generated.CompanyFieldQualificationVTO;
import com.jobshop.platform.company.model.generated.CompanyFieldSkillVTO;
import com.jobshop.platform.company.model.generated.CompanyFieldVTO;
import com.jobshop.platform.company.model.generated.CompanyStatusVTO;
import com.jobshop.platform.company.model.generated.CreateCompanyFieldRequest;
import com.jobshop.platform.company.model.generated.UpdateCompanyFieldRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@LogClass
@RequiredArgsConstructor
public class CompanyFieldServiceImpl implements CompanyFieldService {

    private final CompanyFieldRepository companyFieldRepository;
    private final EmployerFieldRepository employerFieldRepository;
    private final CompanyService companyService;
    private final FieldService fieldService;
    private final SkillService skillService;
    private final QualificationService qualificationService;
    private final JobTemplateService jobTemplateService;
    private final CompanyMapper companyMapper;

    @Override
    @Transactional
    public CompanyFieldVTO createCompanyField(CreateCompanyFieldRequest request) {
        CompanyAdmin admin = companyService.getOrCreateCompanyAdminForCurrentUser();
        Field field = fieldService.getFieldValidated(request.getFieldId());

        if (companyFieldRepository.selectByCompanyAdminIdAndFieldId(admin.getId(), field.getId()).isPresent()) {
            throw new BusinessException(CompanyErrors.COMPANY_FIELD_ALREADY_ASSIGNED, field.getId());
        }

        List<Skill> skills = skillService.getSkillsValidated(request.getSkillIds());
        List<Qualification> qualifications = qualificationService.getQualificationsValidated(request.getQualificationIds());
        List<JobTemplate> jobTemplates = jobTemplateService.getJobTemplatesValidated(request.getJobTemplateIds());

        CompanyField saved = companyFieldRepository.insert(CompanyField.builder()
                .companyAdmin(admin)
                .field(field)
                .build());

        replaceChildren(saved, skills, qualifications, jobTemplates);
        return toCompanyFieldVTOs(List.of(saved)).get(0);
    }

    @Override
    @Transactional(readOnly = true)
    public List<CompanyFieldVTO> getCompanyFields(Long companyId) {
        companyService.getCompanyAdminValidated(companyId);
        List<CompanyField> fields = companyFieldRepository.selectByCompanyAdminId(companyId);
        return toCompanyFieldVTOs(fields);
    }

    @Override
    @Transactional
    public CompanyFieldVTO updateCompanyField(Long fieldId, UpdateCompanyFieldRequest request) {
        CompanyAdmin callerAdmin = companyService.getOrCreateCompanyAdminForCurrentUser();
        CompanyField existing = getCompanyFieldValidated(fieldId);
        assertOwnership(existing, callerAdmin.getId());

        if (request.getSkillIds() != null) {
            List<Skill> skills = skillService.getSkillsValidated(request.getSkillIds());
            companyFieldRepository.replaceSkills(existing.getId(), skills.stream()
                    .map(s -> CompanyFieldSkill.builder().companyField(existing).skill(s).build())
                    .toList());
        }
        if (request.getQualificationIds() != null) {
            List<Qualification> quals = qualificationService.getQualificationsValidated(request.getQualificationIds());
            companyFieldRepository.replaceQualifications(existing.getId(), quals.stream()
                    .map(q -> CompanyFieldQualification.builder().companyField(existing).qualification(q).build())
                    .toList());
        }
        if (request.getJobTemplateIds() != null) {
            List<JobTemplate> jobs = jobTemplateService.getJobTemplatesValidated(request.getJobTemplateIds());
            companyFieldRepository.replaceJobs(existing.getId(), jobs.stream()
                    .map(jt -> CompanyFieldJob.builder().companyField(existing).jobTemplate(jt).build())
                    .toList());
        }

        return toCompanyFieldVTOs(List.of(existing)).get(0);
    }

    @Override
    @Transactional
    public CompanyStatusVTO deleteCompanyField(Long fieldId) {
        CompanyAdmin callerAdmin = companyService.getOrCreateCompanyAdminForCurrentUser();
        CompanyField existing = getCompanyFieldValidated(fieldId);
        assertOwnership(existing, callerAdmin.getId());

        employerFieldRepository.deleteByCompanyFieldId(existing.getId());
        companyFieldRepository.deleteWithChildren(existing);
        return CompanyStatusVTO.builder()
                .status(true)
                .message("Company field deleted successfully")
                .build();
    }

    @Override
    @Transactional(readOnly = true)
    public List<CompanyFieldJobVTO> getCompanyFieldJobs(Long fieldId) {
        CompanyField existing = getCompanyFieldValidated(fieldId);
        return companyFieldRepository.findJobsByCompanyFieldIds(List.of(existing.getId())).stream()
                .map(jobLink -> companyMapper.toFieldJobVTO(
                        jobLink,
                        jobTemplateService.getSkillNamesByJobTemplateId(jobLink.getJobTemplate().getId())
                ))
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public CompanyField getCompanyFieldValidated(Long companyFieldId) {
        return companyFieldRepository.selectById(companyFieldId)
                .filter(cf -> !Boolean.TRUE.equals(cf.getSoftDeletion().getIsDeleted()))
                .orElseThrow(() -> new BusinessException(CompanyErrors.COMPANY_FIELD_NOT_FOUND, companyFieldId));
    }

    @Override
    @Transactional(readOnly = true)
    public List<CompanyFieldVTO> toCompanyFieldVTOs(List<CompanyField> fields) {
        if (fields == null || fields.isEmpty()) {
            return Collections.emptyList();
        }
        List<Long> ids = fields.stream().map(CompanyField::getId).toList();

        Map<Long, List<CompanyFieldSkillVTO>> skillsByField = companyFieldRepository.findSkillsByCompanyFieldIds(ids).stream()
                .collect(Collectors.groupingBy(
                        s -> s.getCompanyField().getId(),
                        Collectors.mapping(companyMapper::toFieldSkillVTO, Collectors.toList())
                ));
        Map<Long, List<CompanyFieldQualificationVTO>> qualsByField = companyFieldRepository.findQualificationsByCompanyFieldIds(ids).stream()
                .collect(Collectors.groupingBy(
                        q -> q.getCompanyField().getId(),
                        Collectors.mapping(companyMapper::toFieldQualificationVTO, Collectors.toList())
                ));
        Map<Long, List<CompanyFieldJobVTO>> jobsByField = companyFieldRepository.findJobsByCompanyFieldIds(ids).stream()
                .collect(Collectors.groupingBy(
                        j -> j.getCompanyField().getId(),
                        Collectors.mapping(
                                j -> companyMapper.toFieldJobVTO(
                                        j,
                                        jobTemplateService.getSkillNamesByJobTemplateId(j.getJobTemplate().getId())
                                ),
                                Collectors.toList()
                        )
                ));

        return fields.stream()
                .map(cf -> companyMapper.toCompanyFieldVTO(
                        cf,
                        skillsByField.getOrDefault(cf.getId(), Collections.emptyList()),
                        qualsByField.getOrDefault(cf.getId(), Collections.emptyList()),
                        jobsByField.getOrDefault(cf.getId(), Collections.emptyList())
                ))
                .toList();
    }

    private void replaceChildren(
            CompanyField cf,
            Collection<Skill> skills,
            Collection<Qualification> quals,
            Collection<JobTemplate> jobs
    ) {
        companyFieldRepository.replaceSkills(cf.getId(), skills.stream()
                .map(s -> CompanyFieldSkill.builder().companyField(cf).skill(s).build())
                .toList());
        companyFieldRepository.replaceQualifications(cf.getId(), quals.stream()
                .map(q -> CompanyFieldQualification.builder().companyField(cf).qualification(q).build())
                .toList());
        companyFieldRepository.replaceJobs(cf.getId(), jobs.stream()
                .map(jt -> CompanyFieldJob.builder().companyField(cf).jobTemplate(jt).build())
                .toList());
    }

    private void assertOwnership(CompanyField companyField, Long callerAdminId) {
        if (!companyField.getCompanyAdmin().getId().equals(callerAdminId)) {
            throw new BusinessException(CompanyErrors.COMPANY_ACCESS_DENIED, companyField.getId());
        }
    }
}
