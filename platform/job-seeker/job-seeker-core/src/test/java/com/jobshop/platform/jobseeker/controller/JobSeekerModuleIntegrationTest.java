package com.jobshop.platform.jobseeker.controller;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.jobshop.lib.common.annotation.imports.ImportCommon;
import com.jobshop.lib.common.model.generated.TitleTO;
import com.jobshop.lib.logger.annotation.imports.ImportLogger;
import com.jobshop.lib.mq.api.service.MQClientService;
import com.jobshop.lib.rest.annotation.imports.ImportRESTAdapter;
import com.jobshop.lib.security.annotation.imports.ImportSecurityAdapter;
import com.jobshop.lib.session.annotation.imports.ImportRequestContext;
import com.jobshop.lib.sql.db.adapter.annotation.ImportSQLDBAdapter;
import com.jobshop.platform.catalog.annotation.imports.ImportCatalogCore;
import com.jobshop.platform.catalog.annotation.imports.ImportCatalogRepository;
import com.jobshop.platform.catalog.model.generated.QualificationDTO;
import com.jobshop.platform.catalog.model.generated.SkillDTO;
import com.jobshop.platform.file.annotation.imports.ImportFileCore;
import com.jobshop.platform.file.annotation.imports.ImportFileRepository;
import com.jobshop.platform.file.proxy.annotation.ImportFileProxy;
import com.jobshop.platform.jobseeker.annotation.imports.ImportJobSeekerCore;
import com.jobshop.platform.jobseeker.annotation.imports.ImportJobSeekerRepository;
import com.jobshop.platform.jobseeker.model.generated.QualificationItemRequest;
import com.jobshop.platform.jobseeker.model.generated.SaveSkillsQualificationsRequest;
import com.jobshop.platform.jobseeker.model.generated.SkillItemRequest;
import com.jobshop.platform.jobseeker.model.generated.UpdateJobSeekerProfileRequest;
import com.jobshop.platform.jobseeker.model.generated.UpdatePictureRequest;
import com.jobshop.platform.jobseeker.model.generated.UploadCvRequest;
import com.jobshop.platform.user.annotation.imports.ImportUserCore;
import com.jobshop.platform.user.annotation.imports.ImportUserRepository;
import com.jobshop.platform.user.model.generated.SignupCompanyRequest;
import com.jobshop.platform.user.model.generated.SignupJobSeekerRequest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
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
import java.time.LocalDate;
import java.util.Base64;
import java.util.List;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(classes = JobSeekerModuleIntegrationTest.TestApplication.class)
@AutoConfigureMockMvc
@TestPropertySource(properties = {
        "spring.datasource.url=jdbc:h2:mem:jobseeker_test_db;MODE=MySQL;DB_CLOSE_DELAY=-1;DATABASE_TO_LOWER=TRUE",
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
class JobSeekerModuleIntegrationTest {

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
    @ImportJobSeekerRepository
    @ImportJobSeekerCore
    static class TestApplication {
    }

    @Autowired private MockMvc mockMvc;
    @Autowired private ObjectMapper objectMapper;

    @MockitoBean private MQClientService mqClientService;

    @Test
    void seekerProfileSkillsCvAndOwnershipEnforcement() throws Exception {
        // 1. Seed catalog skill & qualification via Company Admin JWT
        MvcResult adminRes = mockMvc.perform(post("/api/v1/auth/companies/signup")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(SignupCompanyRequest.builder()
                                .userName("Catalog Seeder")
                                .email("seeder@acme.dev")
                                .password("Secret123!")
                                .address("Cairo")
                                .build())))
                .andExpect(status().isCreated())
                .andReturn();
        String adminJwt = objectMapper.readTree(adminRes.getResponse().getContentAsString()).get("token").asText();

        long skillId = postAndExtractId("/api/v1/catalog/skills", adminJwt, SkillDTO.builder()
                .title(TitleTO.builder().titleEn("Kotlin").titleAr("كوتلن").build()).build());
        long qualId = postAndExtractId("/api/v1/catalog/qualifications", adminJwt, QualificationDTO.builder()
                .title(TitleTO.builder().titleEn("B.Sc. Computer Science").titleAr("علوم الحاسب").build()).build());

        // 2. Register Job Seeker A and Job Seeker B
        String seekerAJwt = signupSeeker("Alice Dev", "alice@seeker.dev");
        String seekerBJwt = signupSeeker("Bob Dev", "bob@seeker.dev");

        // 3. Seeker A views and updates profile & picture
        MvcResult meRes = mockMvc.perform(get("/api/v1/job-seekers/me")
                        .header("Authorization", "Bearer " + seekerAJwt))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.email").value("alice@seeker.dev"))
                .andReturn();
        long seekerAId = objectMapper.readTree(meRes.getResponse().getContentAsString()).get("id").asLong();

        mockMvc.perform(put("/api/v1/job-seekers/me")
                        .header("Authorization", "Bearer " + seekerAJwt)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(UpdateJobSeekerProfileRequest.builder()
                                .education("EELU")
                                .employmentState("OPEN_TO_WORK")
                                .experience("2 years Java & Spring")
                                .headline("Backend Java Developer")
                                .birthDate(LocalDate.of(2001, 5, 14))
                                .contacts(List.of("+201001112233"))
                                .build())))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.headline").value("Backend Java Developer"))
                .andExpect(jsonPath("$.education").value("EELU"));

        mockMvc.perform(put("/api/v1/job-seekers/me/picture")
                        .header("Authorization", "Bearer " + seekerAJwt)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(UpdatePictureRequest.builder()
                                .picture("https://cdn.jobshop.dev/alice.png")
                                .build())))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.picture").value("https://cdn.jobshop.dev/alice.png"));

        // 4. Employer / Admin can view public profile (scope 240003)
        mockMvc.perform(get("/api/v1/job-seekers/" + seekerAId + "/profile")
                        .header("Authorization", "Bearer " + adminJwt))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.userName").value("Alice Dev"));

        // 5. Seeker A saves skills (1-10 level & mapped category) & qualifications
        MvcResult invRes = mockMvc.perform(put("/api/v1/job-seekers/me/skills-qualifications")
                        .header("Authorization", "Bearer " + seekerAJwt)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(SaveSkillsQualificationsRequest.builder()
                                .skills(List.of(SkillItemRequest.builder().skillId(skillId).skillLevel(8).build()))
                                .qualifications(List.of(QualificationItemRequest.builder().qualificationId(qualId).qualificationDegree("EXCELLENT").build()))
                                .build())))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.skills[0].skillTitleEn").value("Kotlin"))
                .andExpect(jsonPath("$.skills[0].skillLevel").value(8))
                .andExpect(jsonPath("$.skills[0].skillCategory").value("Advanced"))
                .andExpect(jsonPath("$.qualifications[0].qualificationTitleEn").value("B.Sc. Computer Science"))
                .andReturn();
        JsonNode invNode = objectMapper.readTree(invRes.getResponse().getContentAsString());
        long skillEntryId = invNode.get("skills").get(0).get("id").asLong();
        long qualEntryId = invNode.get("qualifications").get(0).get("id").asLong();

        // 6. Seeker A uploads unified CV & triggers ATS extraction/score analysis
        String resumeText = "Alice Developer\nalice@example.com | +20 100 555 0100 | https://github.com/alice\n"
                + "Summary\nSoftware engineer with 3 years experience in Java and Docker.\n"
                + "Experience\nBuilt REST services improving throughput by 40%.\n"
                + "Education\nB.Sc. Computer Science\nSkills\nJava, Docker, SQL, Spring Boot, React\n";
        MvcResult cvRes = mockMvc.perform(post("/api/v1/job-seekers/me/cvs")
                        .header("Authorization", "Bearer " + seekerAJwt)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(UploadCvRequest.builder()
                                .fileName("alice_cv.pdf")
                                .contentType("application/pdf")
                                .contentBase64(Base64.getEncoder().encodeToString(resumeText.getBytes(StandardCharsets.UTF_8)))
                                .build())))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.fileName").value("alice_cv.pdf"))
                .andExpect(jsonPath("$.fileFid").isString())
                .andExpect(jsonPath("$.atsScore").isNumber())
                .andExpect(jsonPath("$.atsGrade").isString())
                .andReturn();
        long cvId = objectMapper.readTree(cvRes.getResponse().getContentAsString()).get("id").asLong();

        mockMvc.perform(post("/api/v1/job-seekers/me/cvs/" + cvId + "/analyze")
                        .header("Authorization", "Bearer " + seekerAJwt))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.atsScore").isNumber())
                .andExpect(jsonPath("$.analysis.extractedData.email").value("alice@example.com"));

        // 7. Seeker B CANNOT delete Seeker A's skill or CV (403)
        mockMvc.perform(delete("/api/v1/job-seekers/me/skills/" + skillEntryId)
                        .header("Authorization", "Bearer " + seekerBJwt))
                .andExpect(status().isForbidden())
                .andExpect(jsonPath("$.code").value("JOB_SEEKER_SKILL-0002"));

        mockMvc.perform(delete("/api/v1/job-seekers/me/cvs/" + cvId)
                        .header("Authorization", "Bearer " + seekerBJwt))
                .andExpect(status().isForbidden())
                .andExpect(jsonPath("$.code").value("JOB_SEEKER_SKILL-0002"));

        // 8. Seeker A deletes own skill, qualification, and CV
        mockMvc.perform(delete("/api/v1/job-seekers/me/skills/" + skillEntryId)
                        .header("Authorization", "Bearer " + seekerAJwt))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value(true));

        mockMvc.perform(delete("/api/v1/job-seekers/me/qualifications/" + qualEntryId)
                        .header("Authorization", "Bearer " + seekerAJwt))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value(true));

        mockMvc.perform(delete("/api/v1/job-seekers/me/cvs/" + cvId)
                        .header("Authorization", "Bearer " + seekerAJwt))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value(true));

        mockMvc.perform(get("/api/v1/job-seekers/" + seekerAId + "/cvs")
                        .header("Authorization", "Bearer " + seekerAJwt))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(0));
    }

    private String signupSeeker(String userName, String email) throws Exception {
        MvcResult res = mockMvc.perform(post("/api/v1/auth/job-seekers/signup")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(SignupJobSeekerRequest.builder()
                                .userName(userName)
                                .email(email)
                                .password("Secret123!")
                                .address("Alexandria")
                                .build())))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.role").value("ROLE_JOB_SEEKER"))
                .andReturn();
        return objectMapper.readTree(res.getResponse().getContentAsString()).get("token").asText();
    }

    private long postAndExtractId(String path, String jwt, Object payload) throws Exception {
        MvcResult res = mockMvc.perform(post(path)
                        .header("Authorization", "Bearer " + jwt)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(payload)))
                .andExpect(status().isCreated())
                .andReturn();
        return objectMapper.readTree(res.getResponse().getContentAsString()).get("id").asLong();
    }
}
