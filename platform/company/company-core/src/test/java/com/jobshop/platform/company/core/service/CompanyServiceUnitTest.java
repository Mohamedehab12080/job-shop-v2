package com.jobshop.platform.company.core.service;

import com.jobshop.lib.common.model.exception.BusinessException;
import com.jobshop.lib.mq.api.service.MQClientService;
import com.jobshop.lib.sql.db.adapter.model.entity.Title;
import com.jobshop.lib.user.adapter.api.service.SyncedUserAdapterService;
import com.jobshop.platform.catalog.api.service.FieldService;
import com.jobshop.platform.catalog.api.service.JobTemplateService;
import com.jobshop.platform.catalog.api.service.QualificationService;
import com.jobshop.platform.catalog.api.service.SkillService;
import com.jobshop.platform.catalog.model.entity.JobTemplate;
import com.jobshop.platform.company.api.repository.CompanyFieldRepository;
import com.jobshop.platform.company.api.repository.EmployerFieldRepository;
import com.jobshop.platform.company.api.repository.EmployerProfileRepository;
import com.jobshop.platform.company.api.repository.EmployerRepository;
import com.jobshop.platform.company.api.service.CompanyFieldService;
import com.jobshop.platform.company.api.service.CompanyService;
import com.jobshop.platform.company.core.mapper.CompanyMapper;
import com.jobshop.platform.company.model.entity.CompanyAdmin;
import com.jobshop.platform.company.model.entity.CompanyField;
import com.jobshop.platform.company.model.entity.CompanyFieldJob;
import com.jobshop.platform.company.model.entity.Employer;
import com.jobshop.platform.company.model.enums.CompanyErrors;
import com.jobshop.platform.company.model.generated.AssignEmployerFieldsRequest;
import com.jobshop.platform.company.model.generated.CompanyFieldJobVTO;
import com.jobshop.platform.user.api.service.UserAccountService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mapstruct.factory.Mappers;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.ObjectProvider;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CompanyServiceUnitTest {

    @Mock private CompanyFieldRepository companyFieldRepository;
    @Mock private EmployerFieldRepository employerFieldRepository;
    @Mock private EmployerRepository employerRepository;
    @Mock private EmployerProfileRepository employerProfileRepository;
    @Mock private CompanyService companyService;
    @Mock private CompanyFieldService companyFieldService;
    @Mock private UserAccountService userAccountService;
    @Mock private SyncedUserAdapterService syncedUserAdapterService;
    @Mock private FieldService fieldService;
    @Mock private SkillService skillService;
    @Mock private QualificationService qualificationService;
    @Mock private JobTemplateService jobTemplateService;
    @Mock private ObjectProvider<MQClientService> mqProvider;

    private final CompanyMapper companyMapper = Mappers.getMapper(CompanyMapper.class);

    @Test
    void deleteCompanyField_crossCompanyDenied403() {
        CompanyFieldServiceImpl service = new CompanyFieldServiceImpl(
                companyFieldRepository, employerFieldRepository, companyService,
                fieldService, skillService, qualificationService, jobTemplateService, companyMapper);

        CompanyAdmin callerAdmin = CompanyAdmin.builder().id(1L).companyName("Acme").build();
        CompanyAdmin ownerAdmin = CompanyAdmin.builder().id(2L).companyName("OtherCo").build();
        CompanyField foreignField = CompanyField.builder().id(99L).companyAdmin(ownerAdmin).build();

        when(companyService.getOrCreateCompanyAdminForCurrentUser()).thenReturn(callerAdmin);
        when(companyFieldRepository.selectById(99L)).thenReturn(Optional.of(foreignField));

        BusinessException ex = assertThrows(BusinessException.class, () -> service.deleteCompanyField(99L));
        assertEquals(CompanyErrors.COMPANY_ACCESS_DENIED, ex.getError());
        assertEquals(403, ex.getError().httpStatusCode());
    }

    @Test
    void getCompanyFieldJobs_populatesResolvedSkillNamesCleanly() {
        CompanyFieldServiceImpl service = new CompanyFieldServiceImpl(
                companyFieldRepository, employerFieldRepository, companyService,
                fieldService, skillService, qualificationService, jobTemplateService, companyMapper);

        CompanyField cf = CompanyField.builder().id(10L).build();
        JobTemplate template = JobTemplate.builder()
                .id(5L)
                .title(Title.builder().titleEn("Backend Dev").build())
                .build();
        CompanyFieldJob link = CompanyFieldJob.builder().id(1L).companyField(cf).jobTemplate(template).build();

        when(companyFieldRepository.selectById(10L)).thenReturn(Optional.of(cf));
        when(companyFieldRepository.findJobsByCompanyFieldIds(List.of(10L))).thenReturn(List.of(link));
        when(jobTemplateService.getSkillNamesByJobTemplateId(5L)).thenReturn(List.of("Java", "Spring Boot"));

        List<CompanyFieldJobVTO> jobs = service.getCompanyFieldJobs(10L);
        assertEquals(1, jobs.size());
        assertEquals(List.of("Java", "Spring Boot"), jobs.get(0).getSkillNames());
    }

    @Test
    void assignEmployerFields_foreignEmployerRejected403() {
        EmployerServiceImpl service = new EmployerServiceImpl(
                employerRepository, employerProfileRepository, employerFieldRepository,
                companyService, companyFieldService, userAccountService,
                syncedUserAdapterService, companyMapper, mqProvider);

        CompanyAdmin callerAdmin = CompanyAdmin.builder().id(1L).companyName("Acme").build();
        CompanyAdmin ownerAdmin = CompanyAdmin.builder().id(2L).companyName("OtherCo").build();
        Employer foreignEmployer = Employer.builder().id(77L).companyAdmin(ownerAdmin).build();

        when(companyService.getOrCreateCompanyAdminForCurrentUser()).thenReturn(callerAdmin);
        when(employerRepository.selectById(77L)).thenReturn(Optional.of(foreignEmployer));

        BusinessException ex = assertThrows(BusinessException.class, () ->
                service.assignEmployerFields(77L, AssignEmployerFieldsRequest.builder()
                        .companyFieldIds(List.of(1L))
                        .build()));

        assertEquals(CompanyErrors.COMPANY_ACCESS_DENIED, ex.getError());
        assertEquals(403, ex.getError().httpStatusCode());
    }
}
