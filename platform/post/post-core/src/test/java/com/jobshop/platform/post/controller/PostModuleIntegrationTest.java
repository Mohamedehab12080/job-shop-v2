package com.jobshop.platform.post.controller;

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
import com.jobshop.platform.company.model.generated.CreateCompanyFieldRequest;
import com.jobshop.platform.company.model.generated.ProvisionEmployerRequest;
import com.jobshop.platform.post.annotation.imports.ImportPostCore;
import com.jobshop.platform.post.annotation.imports.ImportPostRepository;
import com.jobshop.platform.post.model.enums.PostEvents;
import com.jobshop.platform.post.model.event.data.PostDeletedEventData;
import com.jobshop.platform.post.model.event.data.PostPublishedEventData;
import com.jobshop.platform.post.model.generated.PostDTO;
import com.jobshop.platform.post.model.generated.PostSearchRequest;
import com.jobshop.platform.user.annotation.imports.ImportUserCore;
import com.jobshop.platform.user.annotation.imports.ImportUserRepository;
import com.jobshop.platform.user.model.generated.SigninRequest;
import com.jobshop.platform.user.model.generated.SignupCompanyRequest;
import com.jobshop.platform.user.model.generated.SignupJobSeekerRequest;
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

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.atLeastOnce;
import static org.mockito.Mockito.verify;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(classes = PostModuleIntegrationTest.TestApplication.class)
@AutoConfigureMockMvc
@TestPropertySource(properties = {
        "spring.datasource.url=jdbc:h2:mem:post_test_db;MODE=MySQL;DB_CLOSE_DELAY=-1;DATABASE_TO_LOWER=TRUE",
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
class PostModuleIntegrationTest {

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
    @ImportPostRepository
    @ImportPostCore
    static class TestApplication {
    }

    @Autowired private MockMvc mockMvc;
    @Autowired private ObjectMapper objectMapper;

    @MockitoBean private MQClientService mqClientService;

    @Test
    void postLifecycleSearchOwnershipAndEvents() throws Exception {
        // 1. Signup Company A & Company B
        String adminAJwt = signupCompany("Acme Recruiting", "admin@acme-post.dev");
        String adminBJwt = signupCompany("Other Corp", "admin@other-post.dev");
        String seekerJwt = signupSeeker("Sam Seeker", "sam@seeker-post.dev");

        // 2. Seed catalog Skill, Qualification, Field, JobTemplate
        long skillId = postAndExtractId("/api/v1/catalog/skills", adminAJwt, SkillDTO.builder()
                .title(TitleTO.builder().titleEn("Docker").titleAr("دوكر").build()).build());
        long qualId = postAndExtractId("/api/v1/catalog/qualifications", adminAJwt, QualificationDTO.builder()
                .title(TitleTO.builder().titleEn("B.Sc. IT").titleAr("تكنولوجيا المعلومات").build()).build());
        long fieldId = postAndExtractId("/api/v1/catalog/fields", adminAJwt, FieldDTO.builder()
                .title(TitleTO.builder().titleEn("Cloud DevOps").titleAr("الحوسبة السحابية").build())
                .description(DescriptionTO.builder().descriptionEn("Cloud & DevOps").build()).build());
        long templateId = postAndExtractId("/api/v1/catalog/job-templates", adminAJwt, JobTemplateDTO.builder()
                .fieldId(fieldId)
                .title(TitleTO.builder().titleEn("DevOps Engineer").titleAr("مهندس عمليات التطوير").build())
                .skillIds(List.of(skillId))
                .qualificationIds(List.of(qualId))
                .build());

        // 3. Company A configures two company fields, assigns only the first to Employer A1
        long assignedCompanyFieldId = postAndExtractId("/api/v1/companies/me/fields", adminAJwt,
                CreateCompanyFieldRequest.builder()
                        .fieldId(fieldId)
                        .skillIds(List.of(skillId))
                        .qualificationIds(List.of(qualId))
                        .jobTemplateIds(List.of(templateId))
                        .build());

        long companyBFieldId = postAndExtractId("/api/v1/companies/me/fields", adminBJwt,
                CreateCompanyFieldRequest.builder().fieldId(fieldId).build());

        MvcResult empRes = mockMvc.perform(post("/api/v1/companies/me/employers")
                        .header("Authorization", "Bearer " + adminAJwt)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(ProvisionEmployerRequest.builder()
                                .userName("Emp One")
                                .email("emp1@acme-post.dev")
                                .password("EmpPass123!")
                                .companyFieldIds(List.of(assignedCompanyFieldId))
                                .build())))
                .andExpect(status().isCreated())
                .andReturn();
        long employerId = objectMapper.readTree(empRes.getResponse().getContentAsString()).get("id").asLong();
        verify(mqClientService, atLeastOnce()).sendTransactionalMessage(
                eq(CompanyEvents.EMPLOYER_PROVISIONED),
                org.mockito.ArgumentMatchers.any(EmployerProvisionedEventData.class)
        );

        String employerJwt = signin("emp1@acme-post.dev", "EmpPass123!");

        // 4. Employer A1 cannot post in an unassigned field (400 POST-0003)
        mockMvc.perform(post("/api/v1/posts")
                        .header("Authorization", "Bearer " + employerJwt)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(PostDTO.builder()
                                .title("Unauthorized Field Post")
                                .companyFieldId(companyBFieldId)
                                .build())))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.code").value("POST-0003"));

        // 5. Employer A1 publishes post with JobTemplate inheritance -> 201 + POST_PUBLISHED
        MvcResult createPostRes = mockMvc.perform(post("/api/v1/posts")
                        .header("Authorization", "Bearer " + employerJwt)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(PostDTO.builder()
                                .title("Senior DevOps Engineer")
                                .description("Maintain Kubernetes and CI/CD pipelines")
                                .jobRequirements("3+ years Linux & Docker")
                                .location("Cairo")
                                .employmentType("FULL_TIME")
                                .experience("3 years")
                                .companyFieldId(assignedCompanyFieldId)
                                .jobTemplateId(templateId)
                                .build())))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.title").value("Senior DevOps Engineer"))
                .andExpect(jsonPath("$.skills[0]").value("Docker"))
                .andExpect(jsonPath("$.qualifications[0]").value("B.Sc. IT"))
                .andExpect(jsonPath("$.fieldName").value("Cloud DevOps"))
                .andReturn();
        long postId = objectMapper.readTree(createPostRes.getResponse().getContentAsString()).get("id").asLong();

        ArgumentCaptor<PostPublishedEventData> pubCaptor = ArgumentCaptor.forClass(PostPublishedEventData.class);
        verify(mqClientService, atLeastOnce()).sendTransactionalMessage(eq(PostEvents.POST_PUBLISHED), pubCaptor.capture());
        assertEquals(postId, pubCaptor.getValue().getPostId());
        assertEquals(List.of("Docker"), pubCaptor.getValue().getSkills());

        // 6. Job Seeker reads post by ID (fixes inverted !Role.jobSeeker bug) & searches by date
        mockMvc.perform(get("/api/v1/posts/" + postId)
                        .header("Authorization", "Bearer " + seekerJwt))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title").value("Senior DevOps Engineer"));

        mockMvc.perform(post("/api/v1/posts/search")
                        .header("Authorization", "Bearer " + seekerJwt)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(PostSearchRequest.builder()
                                .title("DevOps")
                                .location("Cairo")
                                .fieldId(fieldId)
                                .createdDate(LocalDate.now().toString())
                                .build())))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.totalElements").value(1))
                .andExpect(jsonPath("$.content[0].id").value(postId));

        mockMvc.perform(get("/api/v1/employers/" + employerId + "/posts")
                        .header("Authorization", "Bearer " + seekerJwt))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1));

        // 7. Cross-company admin B CANNOT update or delete Company A's post (403 POST-0002)
        mockMvc.perform(delete("/api/v1/posts/" + postId)
                        .header("Authorization", "Bearer " + adminBJwt))
                .andExpect(status().isForbidden())
                .andExpect(jsonPath("$.code").value("POST-0002"));

        // 8. Owner Employer A1 updates & soft-deletes own post -> POST_DELETED + 404 on subsequent GET
        mockMvc.perform(put("/api/v1/posts/" + postId)
                        .header("Authorization", "Bearer " + employerJwt)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(PostDTO.builder()
                                .title("Lead DevOps Engineer")
                                .companyFieldId(assignedCompanyFieldId)
                                .skillIds(List.of(skillId))
                                .build())))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title").value("Lead DevOps Engineer"));

        mockMvc.perform(delete("/api/v1/posts/" + postId)
                        .header("Authorization", "Bearer " + employerJwt))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value(true));

        ArgumentCaptor<PostDeletedEventData> delCaptor = ArgumentCaptor.forClass(PostDeletedEventData.class);
        verify(mqClientService).sendTransactionalMessage(eq(PostEvents.POST_DELETED), delCaptor.capture());
        assertEquals(postId, delCaptor.getValue().getPostId());

        mockMvc.perform(get("/api/v1/posts/" + postId)
                        .header("Authorization", "Bearer " + seekerJwt))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.code").value("POST-0001"));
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
        return objectMapper.readTree(res.getResponse().getContentAsString()).get("id").asLong();
    }
}
