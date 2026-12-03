package com.jobshop.platform.application.controller;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.jobshop.lib.common.annotation.imports.ImportCommon;
import com.jobshop.lib.common.model.generated.DescriptionTO;
import com.jobshop.lib.common.model.generated.TitleTO;
import com.jobshop.lib.logger.annotation.imports.ImportLogger;
import com.jobshop.lib.mq.api.service.MQClientService;
import com.jobshop.lib.rest.annotation.imports.ImportRESTAdapter;
import com.jobshop.lib.security.annotation.imports.ImportSecurityAdapter;
import com.jobshop.lib.session.annotation.imports.ImportRequestContext;
import com.jobshop.lib.sql.db.adapter.annotation.ImportSQLDBAdapter;
import com.jobshop.lib.sql.db.adapter.model.dto.SortingInfo;
import com.jobshop.lib.sql.db.adapter.model.generated.OrderDirections;
import com.jobshop.platform.application.annotation.imports.ImportApplicationCore;
import com.jobshop.platform.application.annotation.imports.ImportApplicationRepository;
import com.jobshop.platform.file.annotation.imports.ImportFileCore;
import com.jobshop.platform.file.annotation.imports.ImportFileRepository;
import com.jobshop.platform.file.proxy.annotation.ImportFileProxy;
import com.jobshop.platform.application.api.repository.ApplicationCvRepository;
import com.jobshop.platform.application.api.repository.ApplicationRepository;
import com.jobshop.platform.application.api.repository.ApplicationSkillRepository;
import com.jobshop.platform.application.model.enums.ApplicationEvents;
import com.jobshop.platform.application.model.enums.ApplicationStatus;
import com.jobshop.platform.application.model.event.data.ApplicationDecidedEventData;
import com.jobshop.platform.application.model.event.data.ApplicationSubmittedEventData;
import com.jobshop.platform.application.model.filter.ApplicationCvSearchFilter;
import com.jobshop.platform.application.model.filter.ApplicationSearchFilter;
import com.jobshop.platform.application.model.filter.ApplicationSkillSearchFilter;
import com.jobshop.platform.application.model.generated.ApplyRequest;
import com.jobshop.platform.catalog.annotation.imports.ImportCatalogCore;
import com.jobshop.platform.catalog.annotation.imports.ImportCatalogRepository;
import com.jobshop.platform.catalog.api.repository.JobTemplateSkillRepository;
import com.jobshop.platform.catalog.model.filter.JobTemplateSkillSearchFilter;
import com.jobshop.platform.catalog.model.generated.FieldDTO;
import com.jobshop.platform.catalog.model.generated.JobTemplateDTO;
import com.jobshop.platform.catalog.model.generated.QualificationDTO;
import com.jobshop.platform.catalog.model.generated.SkillDTO;
import com.jobshop.platform.company.annotation.imports.ImportCompanyCore;
import com.jobshop.platform.company.annotation.imports.ImportCompanyRepository;
import com.jobshop.platform.company.api.repository.CompanyAdminRepository;
import com.jobshop.platform.company.api.repository.CompanyFieldRepository;
import com.jobshop.platform.company.api.repository.EmployerFieldRepository;
import com.jobshop.platform.company.model.filter.CompanyAdminSearchFilter;
import com.jobshop.platform.company.model.filter.CompanyFieldSearchFilter;
import com.jobshop.platform.company.model.filter.EmployerFieldSearchFilter;
import com.jobshop.platform.company.model.generated.CreateCompanyFieldRequest;
import com.jobshop.platform.company.model.generated.ProvisionEmployerRequest;
import com.jobshop.platform.jobseeker.annotation.imports.ImportJobSeekerCore;
import com.jobshop.platform.jobseeker.annotation.imports.ImportJobSeekerRepository;
import com.jobshop.platform.jobseeker.api.repository.JobSeekerCvRepository;
import com.jobshop.platform.jobseeker.api.repository.JobSeekerRepository;
import com.jobshop.platform.jobseeker.api.repository.JobSeekerSkillRepository;
import com.jobshop.platform.jobseeker.model.filter.JobSeekerCvSearchFilter;
import com.jobshop.platform.jobseeker.model.filter.JobSeekerSearchFilter;
import com.jobshop.platform.jobseeker.model.filter.JobSeekerSkillSearchFilter;
import com.jobshop.platform.jobseeker.model.generated.QualificationItemRequest;
import com.jobshop.platform.jobseeker.model.generated.SaveSkillsQualificationsRequest;
import com.jobshop.platform.jobseeker.model.generated.SkillItemRequest;
import com.jobshop.platform.jobseeker.model.generated.UploadCvRequest;
import com.jobshop.platform.matching.annotation.imports.ImportMatchingCore;
import com.jobshop.platform.matching.annotation.imports.ImportMatchingRepository;
import com.jobshop.platform.matching.api.client.AiMatchingClient;
import com.jobshop.platform.matching.api.repository.MatchAuditRepository;
import com.jobshop.platform.matching.model.filter.MatchAuditSearchFilter;
import com.jobshop.platform.notification.annotation.imports.ImportNotificationCore;
import com.jobshop.platform.notification.annotation.imports.ImportNotificationRepository;
import com.jobshop.platform.notification.mq.handler.ApplicationEventMQHandler;
import com.jobshop.platform.post.annotation.imports.ImportPostCore;
import com.jobshop.platform.post.annotation.imports.ImportPostRepository;
import com.jobshop.platform.post.api.repository.PostFieldRepository;
import com.jobshop.platform.post.api.repository.PostSkillRepository;
import com.jobshop.platform.post.model.filter.PostFieldSearchFilter;
import com.jobshop.platform.post.model.filter.PostSkillSearchFilter;
import com.jobshop.platform.post.model.generated.PostDTO;
import com.jobshop.platform.user.annotation.imports.ImportUserCore;
import com.jobshop.platform.user.annotation.imports.ImportUserRepository;
import com.jobshop.platform.user.api.repository.LocationRepository;
import com.jobshop.platform.user.api.repository.RoleRepository;
import com.jobshop.platform.user.model.filter.LocationSearchFilter;
import com.jobshop.platform.user.model.filter.RoleSearchFilter;
import com.jobshop.platform.user.model.generated.SigninRequest;
import com.jobshop.platform.user.model.generated.SignupCompanyRequest;
import com.jobshop.platform.user.model.generated.SignupJobSeekerRequest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.mockito.ArgumentCaptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringBootConfiguration;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.autoconfigure.jms.artemis.ArtemisAutoConfiguration;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.Base64;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.atLeastOnce;
import static org.mockito.Mockito.verify;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(classes = ApplicationModuleIntegrationTest.TestApplication.class)
@AutoConfigureMockMvc
@TestPropertySource(properties = {
        "spring.datasource.url=jdbc:h2:mem:application_test_db;MODE=MySQL;DB_CLOSE_DELAY=-1;DATABASE_TO_LOWER=TRUE",
        "spring.datasource.driver-class-name=org.h2.Driver",
        "spring.datasource.username=sa",
        "spring.datasource.password=",
        "spring.jpa.hibernate.ddl-auto=validate",
        "spring.liquibase.change-log=classpath:jobshop/_liquibase/db.changelog-master.xml",
        "com.jobshop.lib.security.jwt-salt=test-super-secret-jwt-signing-key-at-least-32-bytes",
        "com.jobshop.lib.security.expiration-time-in-hours=24",
        "com.jobshop.lib.security.public-paths[0]=/api/v1/auth/**",
        "com.jobshop.lib.security.public-paths[1]=/api/v1/locations/**"
})
class ApplicationModuleIntegrationTest {

    @TempDir
    static Path tempStorageRoot;

    @DynamicPropertySource
    static void registerFileProps(DynamicPropertyRegistry registry) {
        registry.add("com.jobshop.platform.file.root-base-url", () -> tempStorageRoot.toString());
    }

    @SpringBootConfiguration
    @EnableAutoConfiguration(exclude = {ArtemisAutoConfiguration.class})
    @ImportCommon
    @ImportLogger
    @ImportRequestContext
    @ImportRESTAdapter
    @ImportSecurityAdapter
    @ImportSQLDBAdapter
    @ImportUserRepository
    @ImportUserCore
    @ImportFileRepository
    @ImportFileCore
    @ImportFileProxy
    @ImportCatalogRepository
    @ImportCatalogCore
    @ImportCompanyRepository
    @ImportCompanyCore
    @ImportJobSeekerRepository
    @ImportJobSeekerCore
    @ImportPostRepository
    @ImportPostCore
    @ImportMatchingRepository
    @ImportMatchingCore
    @ImportApplicationRepository
    @ImportApplicationCore
    @ImportNotificationRepository
    @ImportNotificationCore
    static class TestApplication {
    }

    @Autowired private MockMvc mockMvc;
    @Autowired private ObjectMapper objectMapper;
    @Autowired private ApplicationEventMQHandler notificationAppHandler;
    @Autowired private LocationRepository locationRepository;
    @Autowired private RoleRepository roleRepository;
    @Autowired private JobTemplateSkillRepository jobTemplateSkillRepository;
    @Autowired private CompanyAdminRepository companyAdminRepository;
    @Autowired private CompanyFieldRepository companyFieldRepository;
    @Autowired private EmployerFieldRepository employerFieldRepository;
    @Autowired private JobSeekerRepository jobSeekerRepository;
    @Autowired private JobSeekerSkillRepository jobSeekerSkillRepository;
    @Autowired private JobSeekerCvRepository jobSeekerCvRepository;
    @Autowired private PostFieldRepository postFieldRepository;
    @Autowired private PostSkillRepository postSkillRepository;
    @Autowired private MatchAuditRepository matchAuditRepository;
    @Autowired private ApplicationRepository applicationRepository;
    @Autowired private ApplicationSkillRepository applicationSkillRepository;
    @Autowired private ApplicationCvRepository applicationCvRepository;

    @MockitoBean private MQClientService mqClientService;
    @MockitoBean private AiMatchingClient aiMatchingClient;

    @Test
    void eligibilityGateSubmissionRankedReviewOwnershipDecisionAndNotificationsWorkEndToEnd() throws Exception {
        String adminAJwt = signupCompany("Acme App Corp", "admin@acme-app.dev");
        String adminBJwt = signupCompany("Other App Corp", "admin@other-app.dev");
        String seekerOneJwt = signupSeeker("Tariq Seeker", "tariq@app.dev");
        String seekerTwoJwt = signupSeeker("Nour Seeker", "nour@app.dev");

        long javaId = postAndExtractId("/api/v1/catalog/skills", adminAJwt, SkillDTO.builder()
                .title(TitleTO.builder().titleEn("Java").titleAr("جافا").build()).build());
        long springId = postAndExtractId("/api/v1/catalog/skills", adminAJwt, SkillDTO.builder()
                .title(TitleTO.builder().titleEn("Spring Boot").titleAr("سبرينج بوت").build()).build());
        long qualId = postAndExtractId("/api/v1/catalog/qualifications", adminAJwt, QualificationDTO.builder()
                .title(TitleTO.builder().titleEn("B.Sc. Computer Science").titleAr("علوم الحاسب").build()).build());
        long fieldId = postAndExtractId("/api/v1/catalog/fields", adminAJwt, FieldDTO.builder()
                .title(TitleTO.builder().titleEn("Enterprise Java").titleAr("جافا للمؤسسات").build())
                .description(DescriptionTO.builder().descriptionEn("Java Engineering").build()).build());
        long templateId = postAndExtractId("/api/v1/catalog/job-templates", adminAJwt, JobTemplateDTO.builder()
                .fieldId(fieldId)
                .title(TitleTO.builder().titleEn("Senior Java Engineer").titleAr("مهندس جافا").build())
                .skillIds(List.of(javaId, springId))
                .qualificationIds(List.of(qualId))
                .build());

        long companyFieldId = postAndExtractId("/api/v1/companies/me/fields", adminAJwt, CreateCompanyFieldRequest.builder()
                .fieldId(fieldId)
                .skillIds(List.of(javaId, springId))
                .qualificationIds(List.of(qualId))
                .jobTemplateIds(List.of(templateId))
                .build());

        mockMvc.perform(post("/api/v1/companies/me/employers")
                        .header("Authorization", "Bearer " + adminAJwt)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(ProvisionEmployerRequest.builder()
                                .userName("App Employer")
                                .email("emp@acme-app.dev")
                                .password("EmpPass123!")
                                .companyFieldIds(List.of(companyFieldId))
                                .build())))
                .andExpect(status().isCreated());
        String employerJwt = signin("emp@acme-app.dev", "EmpPass123!");

        long postId = postAndExtractId("/api/v1/posts", employerJwt, PostDTO.builder()
                .title("Senior Java Engineer")
                .description("Build scalable backend services")
                .companyFieldId(companyFieldId)
                .jobTemplateId(templateId)
                .build());

        // 1. Seeker One has 1/3 criteria (33%) -> eligibility false, submit blocked with 422 APPLICATION-0002
        mockMvc.perform(put("/api/v1/job-seekers/me/skills-qualifications")
                        .header("Authorization", "Bearer " + seekerOneJwt)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(SaveSkillsQualificationsRequest.builder()
                                .skills(List.of(SkillItemRequest.builder().skillId(javaId).skillDegree("INTERMEDIATE").build()))
                                .qualifications(List.of())
                                .build())))
                .andExpect(status().isOk());

        mockMvc.perform(get("/api/v1/posts/" + postId + "/applications/eligibility")
                        .header("Authorization", "Bearer " + seekerOneJwt))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.eligible").value(false))
                .andExpect(jsonPath("$.matchPercentage").value(33))
                .andExpect(jsonPath("$.remainedSkills[0]").value("Spring Boot"))
                .andExpect(jsonPath("$.remainedQualifications[0]").value("B.Sc. Computer Science"));

        mockMvc.perform(post("/api/v1/posts/" + postId + "/applications")
                        .header("Authorization", "Bearer " + seekerOneJwt)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(ApplyRequest.builder().experience("1 year").build())))
                .andExpect(status().isUnprocessableEntity())
                .andExpect(jsonPath("$.code").value("APPLICATION-0002"));

        // 2. Seeker One upskills to 2/3 (67%) & uploads CV -> submit returns 201 + snapshots CV
        long cvId = postAndExtractId("/api/v1/job-seekers/me/cvs", seekerOneJwt, UploadCvRequest.builder()
                .fileName("tariq_cv.pdf")
                .contentType("application/pdf")
                .contentBase64(Base64.getEncoder().encodeToString("PDF-BYTES".getBytes(StandardCharsets.UTF_8)))
                .build());

        mockMvc.perform(put("/api/v1/job-seekers/me/skills-qualifications")
                        .header("Authorization", "Bearer " + seekerOneJwt)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(SaveSkillsQualificationsRequest.builder()
                                .skills(List.of(
                                        SkillItemRequest.builder().skillId(javaId).skillDegree("ADVANCED").build(),
                                        SkillItemRequest.builder().skillId(springId).skillDegree("INTERMEDIATE").build()))
                                .qualifications(List.of())
                                .build())))
                .andExpect(status().isOk());

        MvcResult appOneRes = mockMvc.perform(post("/api/v1/posts/" + postId + "/applications")
                        .header("Authorization", "Bearer " + seekerOneJwt)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(ApplyRequest.builder()
                                .experience("2 years Spring Boot")
                                .cvId(cvId)
                                .build())))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.status").value("PENDING"))
                .andExpect(jsonPath("$.matchPercentage").value(67))
                .andExpect(jsonPath("$.attachedCvFileName").value("tariq_cv.pdf"))
                .andExpect(jsonPath("$.attachedCvFid").isString())
                .andReturn();
        long appOneId = objectMapper.readTree(appOneRes.getResponse().getContentAsString()).get("id").asLong();

        // Duplicate application -> 409 APPLICATION-0003
        mockMvc.perform(post("/api/v1/posts/" + postId + "/applications")
                        .header("Authorization", "Bearer " + seekerOneJwt)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(ApplyRequest.builder().build())))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.code").value("APPLICATION-0003"));

        // 3. Seeker Two meets 3/3 (100%) and applies -> Ranked endpoint puts Seeker Two first!
        mockMvc.perform(put("/api/v1/job-seekers/me/skills-qualifications")
                        .header("Authorization", "Bearer " + seekerTwoJwt)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(SaveSkillsQualificationsRequest.builder()
                                .skills(List.of(
                                        SkillItemRequest.builder().skillId(javaId).build(),
                                        SkillItemRequest.builder().skillId(springId).build()))
                                .qualifications(List.of(QualificationItemRequest.builder().qualificationId(qualId).build()))
                                .build())))
                .andExpect(status().isOk());

        mockMvc.perform(post("/api/v1/posts/" + postId + "/applications")
                        .header("Authorization", "Bearer " + seekerTwoJwt)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(ApplyRequest.builder().experience("5 years").build())))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.matchPercentage").value(100));

        // Verify APPLICATION_SUBMITTED MQ event captured and dispatch into notification handler idempotently
        ArgumentCaptor<ApplicationSubmittedEventData> submittedCaptor = ArgumentCaptor.forClass(ApplicationSubmittedEventData.class);
        verify(mqClientService, atLeastOnce()).sendTransactionalMessage(
                eq(ApplicationEvents.APPLICATION_SUBMITTED),
                submittedCaptor.capture()
        );
        notificationAppHandler.handleEvent(ApplicationEvents.APPLICATION_SUBMITTED, submittedCaptor.getValue());

        mockMvc.perform(get("/api/v1/notifications")
                        .header("Authorization", "Bearer " + employerJwt))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.unreadCount").value(1))
                .andExpect(jsonPath("$.notifications[0].eventType").value("APPLICATION_SUBMITTED"));

        // 4. Non-owning company B is forbidden from viewing ranked applications or deciding
        mockMvc.perform(get("/api/v1/posts/" + postId + "/applications/ranked")
                        .header("Authorization", "Bearer " + adminBJwt))
                .andExpect(status().isForbidden());

        // 5. Owning Employer sees ranked list (100% then 67%) and accepts Application One
        mockMvc.perform(get("/api/v1/posts/" + postId + "/applications/ranked")
                        .header("Authorization", "Bearer " + employerJwt))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].matchPercentage").value(100))
                .andExpect(jsonPath("$[1].matchPercentage").value(67));

        mockMvc.perform(patch("/api/v1/applications/" + appOneId + "/accept")
                        .header("Authorization", "Bearer " + employerJwt))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("ACCEPTED"));

        ArgumentCaptor<ApplicationDecidedEventData> decidedCaptor = ArgumentCaptor.forClass(ApplicationDecidedEventData.class);
        verify(mqClientService).sendTransactionalMessage(
                eq(ApplicationEvents.APPLICATION_DECIDED),
                decidedCaptor.capture()
        );
        assertEquals("ACCEPTED", decidedCaptor.getValue().getDecision());
        notificationAppHandler.handleEvent(ApplicationEvents.APPLICATION_DECIDED, decidedCaptor.getValue());

        mockMvc.perform(get("/api/v1/notifications")
                        .header("Authorization", "Bearer " + seekerOneJwt))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.unreadCount").value(1))
                .andExpect(jsonPath("$.notifications[0].eventType").value("APPLICATION_DECIDED"));

        mockMvc.perform(get("/api/v1/job-seekers/me/applications")
                        .header("Authorization", "Bearer " + seekerOneJwt))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.totalElements").value(1))
                .andExpect(jsonPath("$.content[0].status").value("ACCEPTED"));

        // 6. Verify PIMS QueryBuilders & SearchFilters across modules against live H2/Hibernate data
        assertEquals(2L, locationRepository.countAllByFilters(LocationSearchFilter.builder().build()));
        assertEquals(3L, roleRepository.countAllByFilters(RoleSearchFilter.builder().build()));
        assertEquals(2L, jobTemplateSkillRepository.countAllByFilters(
                JobTemplateSkillSearchFilter.builder().jobTemplateId(templateId).build()));
        assertEquals(1L, companyAdminRepository.countAllByFilters(
                CompanyAdminSearchFilter.builder().companyName("Acme").isDeleted(false).build()));
        assertEquals(1L, companyFieldRepository.countAllByFilters(
                CompanyFieldSearchFilter.builder().fieldId(fieldId).isDeleted(false).build()));
        assertEquals(1L, employerFieldRepository.countAllByFilters(
                EmployerFieldSearchFilter.builder().companyFieldId(companyFieldId).build()));
        assertEquals(2L, jobSeekerRepository.countAllByFilters(
                JobSeekerSearchFilter.builder().isDeleted(false).build()));
        assertEquals(4L, jobSeekerSkillRepository.countAllByFilters(
                JobSeekerSkillSearchFilter.builder().isDeleted(false).build()));
        assertEquals(1L, jobSeekerCvRepository.countAllByFilters(
                JobSeekerCvSearchFilter.builder().fileName("tariq").isDeleted(false).build()));
        assertEquals(1L, postFieldRepository.countAllByFilters(
                PostFieldSearchFilter.builder().postId(postId).build()));
        assertEquals(2L, postSkillRepository.countAllByFilters(
                PostSkillSearchFilter.builder().postId(postId).build()));
        assertEquals(1L, matchAuditRepository.countAllByFilters(
                MatchAuditSearchFilter.builder().postId(postId).eligible(false).build()));
        assertEquals(1L, applicationRepository.countAllByFilters(
                ApplicationSearchFilter.builder().postId(postId).status(ApplicationStatus.ACCEPTED).build()));
        var rankedViaQb = applicationRepository.selectAllByFilters(
                ApplicationSearchFilter.builder()
                        .postId(postId)
                        .sorting(new SortingInfo<>(
                                ApplicationSearchFilter.OrderByAttributes.MATCH_PERCENTAGE,
                                OrderDirections.DESC))
                        .build());
        assertEquals(2, rankedViaQb.size());
        assertEquals(100, rankedViaQb.get(0).getMatchPercentage());
        assertEquals(1L, applicationCvRepository.countAllByFilters(
                ApplicationCvSearchFilter.builder().applicationId(appOneId).build()));
        assertEquals(2L, applicationSkillRepository.countAllByFilters(
                ApplicationSkillSearchFilter.builder().applicationId(appOneId).build()));
    }

    private String signupCompany(String name, String email) throws Exception {
        MvcResult res = mockMvc.perform(post("/api/v1/auth/companies/signup")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(SignupCompanyRequest.builder()
                                .userName(name).email(email).password("Secret123!").address("Cairo").build())))
                .andExpect(status().isCreated()).andReturn();
        return objectMapper.readTree(res.getResponse().getContentAsString()).get("token").asText();
    }

    private String signupSeeker(String name, String email) throws Exception {
        MvcResult res = mockMvc.perform(post("/api/v1/auth/job-seekers/signup")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(SignupJobSeekerRequest.builder()
                                .userName(name).email(email).password("Secret123!").address("Alexandria").build())))
                .andExpect(status().isCreated()).andReturn();
        return objectMapper.readTree(res.getResponse().getContentAsString()).get("token").asText();
    }

    private String signin(String email, String password) throws Exception {
        MvcResult res = mockMvc.perform(post("/api/v1/auth/signin")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(SigninRequest.builder()
                                .email(email).password(password).build())))
                .andExpect(status().isOk()).andReturn();
        return objectMapper.readTree(res.getResponse().getContentAsString()).get("token").asText();
    }

    private long postAndExtractId(String path, String jwt, Object payload) throws Exception {
        MvcResult res = mockMvc.perform(post(path)
                        .header("Authorization", "Bearer " + jwt)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(payload)))
                .andExpect(status().isCreated()).andReturn();
        JsonNode node = objectMapper.readTree(res.getResponse().getContentAsString());
        return node.get("id").asLong();
    }
}
