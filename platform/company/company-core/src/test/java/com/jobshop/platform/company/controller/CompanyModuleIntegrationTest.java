package com.jobshop.platform.company.controller;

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
import com.jobshop.platform.catalog.annotation.imports.ImportCatalogCore;
import com.jobshop.platform.catalog.annotation.imports.ImportCatalogRepository;
import com.jobshop.platform.catalog.model.generated.FieldDTO;
import com.jobshop.platform.catalog.model.generated.JobTemplateDTO;
import com.jobshop.platform.catalog.model.generated.QualificationDTO;
import com.jobshop.platform.catalog.model.generated.SkillDTO;
import com.jobshop.platform.company.annotation.imports.ImportCompanyCore;
import com.jobshop.platform.company.annotation.imports.ImportCompanyRepository;
import com.jobshop.platform.company.model.enums.CompanyEvents;
import com.jobshop.platform.company.model.event.data.EmployerProvisionedEventData;
import com.jobshop.platform.company.model.generated.AssignEmployerFieldsRequest;
import com.jobshop.platform.company.model.generated.CreateCompanyFieldRequest;
import com.jobshop.platform.company.model.generated.ProvisionEmployerRequest;
import com.jobshop.platform.company.model.generated.UpdateCompanyFieldRequest;
import com.jobshop.platform.company.model.generated.UpdateCompanyProfileRequest;
import com.jobshop.platform.company.model.generated.UpdateEmployerProfileRequest;
import com.jobshop.platform.user.annotation.imports.ImportUserCore;
import com.jobshop.platform.user.annotation.imports.ImportUserRepository;
import com.jobshop.platform.user.model.generated.SigninRequest;
import com.jobshop.platform.user.model.generated.SignupCompanyRequest;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringBootConfiguration;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.autoconfigure.jms.artemis.ArtemisAutoConfiguration;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(classes = CompanyModuleIntegrationTest.TestApplication.class)
@AutoConfigureMockMvc
@TestPropertySource(properties = {
        "spring.datasource.url=jdbc:h2:mem:company_test_db;MODE=MySQL;DB_CLOSE_DELAY=-1;DATABASE_TO_LOWER=TRUE",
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
class CompanyModuleIntegrationTest {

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
    @ImportCatalogRepository
    @ImportCatalogCore
    @ImportCompanyRepository
    @ImportCompanyCore
    static class TestApplication {
    }

    @Autowired private MockMvc mockMvc;
    @Autowired private ObjectMapper objectMapper;

    @MockitoBean private MQClientService mqClientService;

    @Test
    void companyGovernanceCatalogExclusionAndCrossTenantIsolation() throws Exception {
        // 1. Signup Company Admin A and Company Admin B
        MvcResult adminARes = mockMvc.perform(post("/api/v1/auth/companies/signup")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(SignupCompanyRequest.builder()
                                .userName("Acme Corp")
                                .email("admin@acme.dev")
                                .password("Secret123!")
                                .address("Cairo, Egypt")
                                .build())))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.role").value("ROLE_ADMIN"))
                .andReturn();
        String adminAJwt = objectMapper.readTree(adminARes.getResponse().getContentAsString()).get("token").asText();

        MvcResult adminBRes = mockMvc.perform(post("/api/v1/auth/companies/signup")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(SignupCompanyRequest.builder()
                                .userName("Beta Labs")
                                .email("admin@beta.dev")
                                .password("Secret123!")
                                .address("Giza, Egypt")
                                .build())))
                .andExpect(status().isCreated())
                .andReturn();
        String adminBJwt = objectMapper.readTree(adminBRes.getResponse().getContentAsString()).get("token").asText();

        // 2. Seed catalog Skill, Qualification, Field, and JobTemplate using Admin A JWT (scope 220002)
        long skillId = postAndExtractId("/api/v1/catalog/skills", adminAJwt, SkillDTO.builder()
                .title(TitleTO.builder().titleEn("Spring Boot").titleAr("سبرينج بوت").build()).build());
        long qualId = postAndExtractId("/api/v1/catalog/qualifications", adminAJwt, QualificationDTO.builder()
                .title(TitleTO.builder().titleEn("B.Sc. Software Engineering").titleAr("هندسة البرمجيات").build()).build());
        long fieldId = postAndExtractId("/api/v1/catalog/fields", adminAJwt, FieldDTO.builder()
                .title(TitleTO.builder().titleEn("Enterprise Java").titleAr("تطوير جافا").build())
                .description(DescriptionTO.builder().descriptionEn("Java microservices").build()).build());
        long jobTplId = postAndExtractId("/api/v1/catalog/job-templates", adminAJwt, JobTemplateDTO.builder()
                .fieldId(fieldId)
                .title(TitleTO.builder().titleEn("Backend Architect").titleAr("مهندس معماري").build())
                .skillIds(List.of(skillId))
                .qualificationIds(List.of(qualId))
                .build());

        // 3. Company A reads & updates its profile
        mockMvc.perform(get("/api/v1/companies/me")
                        .header("Authorization", "Bearer " + adminAJwt))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.companyName").value("Acme Corp"));

        MvcResult updatedCompanyRes = mockMvc.perform(put("/api/v1/companies/me")
                        .header("Authorization", "Bearer " + adminAJwt)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(UpdateCompanyProfileRequest.builder()
                                .companyName("Acme Software Inc")
                                .industry("FinTech")
                                .website("https://acme.dev")
                                .build())))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.companyName").value("Acme Software Inc"))
                .andExpect(jsonPath("$.industry").value("FinTech"))
                .andReturn();
        long companyAId = objectMapper.readTree(updatedCompanyRes.getResponse().getContentAsString()).get("id").asLong();

        // 4. Company A creates CompanyField -> verify CompanyReview #01 resolved skillNames & catalog exclusion
        MvcResult cfRes = mockMvc.perform(post("/api/v1/companies/me/fields")
                        .header("Authorization", "Bearer " + adminAJwt)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(CreateCompanyFieldRequest.builder()
                                .fieldId(fieldId)
                                .skillIds(List.of(skillId))
                                .qualificationIds(List.of(qualId))
                                .jobTemplateIds(List.of(jobTplId))
                                .build())))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.jobs[0].skillNames[0]").value("Spring Boot"))
                .andReturn();
        long companyFieldAId = objectMapper.readTree(cfRes.getResponse().getContentAsString()).get("id").asLong();

        // Duplicate field -> 409 COMPANY_FIELD-0002
        mockMvc.perform(post("/api/v1/companies/me/fields")
                        .header("Authorization", "Bearer " + adminAJwt)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(CreateCompanyFieldRequest.builder()
                                .fieldId(fieldId)
                                .build())))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.code").value("COMPANY_FIELD-0002"));

        // Catalog exclusion filter: Admin A sees 0 available fields/templates, Admin B still sees them!
        mockMvc.perform(get("/api/v1/catalog/fields?availableForCompany=true")
                        .header("Authorization", "Bearer " + adminAJwt))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(0));

        mockMvc.perform(get("/api/v1/catalog/fields?availableForCompany=true")
                        .header("Authorization", "Bearer " + adminBJwt))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1));

        // 5. Company A provisions Employer and emits EMPLOYER_PROVISIONED event
        MvcResult empRes = mockMvc.perform(post("/api/v1/companies/me/employers")
                        .header("Authorization", "Bearer " + adminAJwt)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(ProvisionEmployerRequest.builder()
                                .userName("Tariq Recruiter")
                                .email("tariq@acme.dev")
                                .password("EmpPass123!")
                                .title("Senior Tech Recruiter")
                                .department("Engineering")
                                .contacts(List.of("01011122233"))
                                .companyFieldIds(List.of(companyFieldAId))
                                .build())))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.email").value("tariq@acme.dev"))
                .andExpect(jsonPath("$.assignedFields.length()").value(1))
                .andReturn();
        long employerAId = objectMapper.readTree(empRes.getResponse().getContentAsString()).get("id").asLong();

        ArgumentCaptor<EmployerProvisionedEventData> eventCaptor = ArgumentCaptor.forClass(EmployerProvisionedEventData.class);
        verify(mqClientService).sendTransactionalMessage(eq(CompanyEvents.EMPLOYER_PROVISIONED), eventCaptor.capture());
        assertEquals(employerAId, eventCaptor.getValue().getEmployerId());

        // 6. Employer signs in, updates own profile, and is blocked from admin routes (403 JWT_TOKEN-0006)
        MvcResult empSignin = mockMvc.perform(post("/api/v1/auth/signin")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(SigninRequest.builder()
                                .email("tariq@acme.dev")
                                .password("EmpPass123!")
                                .build())))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.role").value("ROLE_EMPLOYER"))
                .andReturn();
        String empJwt = objectMapper.readTree(empSignin.getResponse().getContentAsString()).get("token").asText();

        mockMvc.perform(put("/api/v1/employers/me")
                        .header("Authorization", "Bearer " + empJwt)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(UpdateEmployerProfileRequest.builder()
                                .department("Platform Architecture")
                                .build())))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.department").value("Platform Architecture"));

        mockMvc.perform(post("/api/v1/companies/me/employers")
                        .header("Authorization", "Bearer " + empJwt)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(ProvisionEmployerRequest.builder()
                                .userName("Unauthorized")
                                .email("unauth@acme.dev")
                                .password("Pass123!")
                                .build())))
                .andExpect(status().isForbidden())
                .andExpect(jsonPath("$.code").value("JWT_TOKEN-0006"));

        // 7. Cross-company isolation: Admin B blocked from mutating Company A's fields or employers -> 403 COMPANY-0003
        mockMvc.perform(put("/api/v1/company-fields/" + companyFieldAId)
                        .header("Authorization", "Bearer " + adminBJwt)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(UpdateCompanyFieldRequest.builder()
                                .skillIds(List.of())
                                .build())))
                .andExpect(status().isForbidden())
                .andExpect(jsonPath("$.code").value("COMPANY-0003"));

        mockMvc.perform(delete("/api/v1/company-fields/" + companyFieldAId)
                        .header("Authorization", "Bearer " + adminBJwt))
                .andExpect(status().isForbidden())
                .andExpect(jsonPath("$.code").value("COMPANY-0003"));

        mockMvc.perform(post("/api/v1/employers/" + employerAId + "/fields")
                        .header("Authorization", "Bearer " + adminBJwt)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(AssignEmployerFieldsRequest.builder()
                                .companyFieldIds(List.of(companyFieldAId))
                                .build())))
                .andExpect(status().isForbidden())
                .andExpect(jsonPath("$.code").value("COMPANY-0003"));

        mockMvc.perform(delete("/api/v1/companies/me/employers/" + employerAId)
                        .header("Authorization", "Bearer " + adminBJwt))
                .andExpect(status().isForbidden())
                .andExpect(jsonPath("$.code").value("COMPANY-0003"));

        // Verify Company A employers list & CompanyFieldJobs endpoint
        mockMvc.perform(get("/api/v1/companies/" + companyAId + "/employers")
                        .header("Authorization", "Bearer " + adminAJwt))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1));

        mockMvc.perform(get("/api/v1/company-fields/" + companyFieldAId + "/jobs")
                        .header("Authorization", "Bearer " + adminAJwt))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].skillNames[0]").value("Spring Boot"));

        // 8. Admin A deletes employer -> deactivated user blocked on signin (403 AUTH-0003)
        mockMvc.perform(delete("/api/v1/companies/me/employers/" + employerAId)
                        .header("Authorization", "Bearer " + adminAJwt))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value(true));

        mockMvc.perform(post("/api/v1/auth/signin")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(SigninRequest.builder()
                                .email("tariq@acme.dev")
                                .password("EmpPass123!")
                                .build())))
                .andExpect(status().isForbidden())
                .andExpect(jsonPath("$.code").value("AUTH-0003"));
    }

    private long postAndExtractId(String path, String jwt, Object body) throws Exception {
        MvcResult result = mockMvc.perform(post(path)
                        .header("Authorization", "Bearer " + jwt)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(body)))
                .andExpect(status().isCreated())
                .andReturn();
        JsonNode node = objectMapper.readTree(result.getResponse().getContentAsString());
        return node.get("id").asLong();
    }
}
