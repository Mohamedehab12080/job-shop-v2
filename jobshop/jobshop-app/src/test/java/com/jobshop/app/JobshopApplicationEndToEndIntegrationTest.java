package com.jobshop.app;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.jobshop.lib.common.model.generated.DescriptionTO;
import com.jobshop.lib.common.model.generated.TitleTO;
import com.jobshop.lib.mq.api.service.MQClientService;
import com.jobshop.platform.application.model.generated.ApplyRequest;
import com.jobshop.platform.catalog.model.generated.FieldDTO;
import com.jobshop.platform.catalog.model.generated.JobTemplateDTO;
import com.jobshop.platform.catalog.model.generated.QualificationDTO;
import com.jobshop.platform.catalog.model.generated.SkillDTO;
import com.jobshop.platform.company.model.generated.CreateCompanyFieldRequest;
import com.jobshop.platform.company.model.generated.ProvisionEmployerRequest;
import com.jobshop.platform.jobseeker.model.generated.QualificationItemRequest;
import com.jobshop.platform.jobseeker.model.generated.SaveSkillsQualificationsRequest;
import com.jobshop.platform.jobseeker.model.generated.SkillItemRequest;
import com.jobshop.platform.jobseeker.model.generated.UploadCvRequest;
import com.jobshop.platform.matching.api.client.AiMatchingClient;
import com.jobshop.platform.matching.model.dto.AiCareerPredictionDTO;
import com.jobshop.platform.matching.model.dto.AiMatchItemDTO;
import com.jobshop.platform.matching.model.dto.AiRecommendationDTO;
import com.jobshop.platform.matching.model.generated.RecommendationRequest;
import com.jobshop.platform.post.model.generated.PostDTO;
import com.jobshop.platform.user.model.generated.SigninRequest;
import com.jobshop.platform.user.model.generated.SignupCompanyRequest;
import com.jobshop.platform.user.model.generated.SignupJobSeekerRequest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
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
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.anyDouble;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(classes = JobshopApplication.class)
@AutoConfigureMockMvc
@ActiveProfiles("test")
@TestPropertySource(properties = {
        "spring.jms.listener.auto-startup=false",
        "management.health.jms.enabled=false",
        "spring.artemis.mode=native",
        "spring.artemis.broker-url=tcp://localhost:61616",
        "spring.datasource.url=jdbc:h2:mem:jobshop_app_e2e_db;MODE=MySQL;DB_CLOSE_DELAY=-1;DATABASE_TO_LOWER=TRUE",
        "spring.datasource.driver-class-name=org.h2.Driver",
        "spring.datasource.username=sa",
        "spring.datasource.password=",
        "spring.jpa.hibernate.ddl-auto=validate",
        "spring.liquibase.change-log=classpath:jobshop/_liquibase/db.changelog-master.xml",
        "com.jobshop.lib.security.jwt-salt=test-only-256-bit-secret-key-do-not-use-in-production-0001",
        "com.jobshop.lib.security.expiration-time-in-hours=24",
        "com.jobshop.lib.security.public-paths[0]=/api/v1/auth/**",
        "com.jobshop.lib.security.public-paths[1]=/api/v1/locations/**",
        "com.jobshop.lib.security.public-paths[2]=/swagger-ui/**",
        "com.jobshop.lib.security.public-paths[3]=/v3/api-docs/**",
        "com.jobshop.lib.security.public-paths[4]=/actuator/health",
        "com.jobshop.platform.notification.email-enabled=false"
})
class JobshopApplicationEndToEndIntegrationTest {

    @TempDir
    static Path tempStorageRoot;

    @DynamicPropertySource
    static void registerFileStorage(DynamicPropertyRegistry registry) {
        registry.add("com.jobshop.platform.file.root-base-url", () -> tempStorageRoot.toString());
    }

    @Autowired private MockMvc mockMvc;
    @Autowired private ObjectMapper objectMapper;

    @MockitoBean private MQClientService mqClientService;
    @MockitoBean private AiMatchingClient aiMatchingClient;

    @Test
    void unifiedApplicationBootsAllModulesAndExecutesCrossModuleLifecycleEndToEnd() throws Exception {
        // 1. Actuator & OpenAPI endpoints accessible publicly
        mockMvc.perform(get("/actuator/health"))
                .andExpect(status().isOk());
        mockMvc.perform(get("/v3/api-docs"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.paths").exists());

        // 2. User signup & signin (Company Admin + Job Seeker)
        String adminJwt = signupCompany("E2E Tech Corp", "admin@e2etech.dev");
        String seekerJwt = signupSeeker("Laila Developer", "laila@e2etech.dev");

        // 3. Catalog setup
        long javaId = postAndExtractId("/api/v1/catalog/skills", adminJwt, SkillDTO.builder()
                .title(TitleTO.builder().titleEn("Java").titleAr("جافا").build()).build());
        long dockerId = postAndExtractId("/api/v1/catalog/skills", adminJwt, SkillDTO.builder()
                .title(TitleTO.builder().titleEn("Docker").titleAr("دوكر").build()).build());
        long bscId = postAndExtractId("/api/v1/catalog/qualifications", adminJwt, QualificationDTO.builder()
                .title(TitleTO.builder().titleEn("B.Sc. Engineering").titleAr("هندسة").build()).build());
        long fieldId = postAndExtractId("/api/v1/catalog/fields", adminJwt, FieldDTO.builder()
                .title(TitleTO.builder().titleEn("Cloud Architecture").titleAr("هندسة السحابة").build())
                .description(DescriptionTO.builder().descriptionEn("Cloud platform roles").build())
                .build());
        long templateId = postAndExtractId("/api/v1/catalog/job-templates", adminJwt, JobTemplateDTO.builder()
                .fieldId(fieldId)
                .title(TitleTO.builder().titleEn("Platform Engineer").titleAr("مهندس منصة").build())
                .skillIds(List.of(javaId, dockerId))
                .qualificationIds(List.of(bscId))
                .build());

        // 4. Company field & Employer provisioning
        long companyFieldId = postAndExtractId("/api/v1/companies/me/fields", adminJwt, CreateCompanyFieldRequest.builder()
                .fieldId(fieldId)
                .skillIds(List.of(javaId, dockerId))
                .qualificationIds(List.of(bscId))
                .jobTemplateIds(List.of(templateId))
                .build());

        mockMvc.perform(post("/api/v1/companies/me/employers")
                        .header("Authorization", "Bearer " + adminJwt)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(ProvisionEmployerRequest.builder()
                                .userName("HIRING_MGR")
                                .email("employer@e2etech.dev")
                                .password("EmpPass123!")
                                .companyFieldIds(List.of(companyFieldId))
                                .build())))
                .andExpect(status().isCreated());
        String employerJwt = signin("employer@e2etech.dev", "EmpPass123!");

        // 5. Employer publishes post
        long postId = postAndExtractId("/api/v1/posts", employerJwt, PostDTO.builder()
                .title("Platform Engineer")
                .description("Own CI/CD and Kubernetes")
                .companyFieldId(companyFieldId)
                .jobTemplateId(templateId)
                .build());

        // 6. Job seeker updates skills + uploads zero-BLOB CV via File module
        mockMvc.perform(put("/api/v1/job-seekers/me/skills-qualifications")
                        .header("Authorization", "Bearer " + seekerJwt)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(SaveSkillsQualificationsRequest.builder()
                                .skills(List.of(
                                        SkillItemRequest.builder().skillId(javaId).skillDegree("ADVANCED").build(),
                                        SkillItemRequest.builder().skillId(dockerId).skillDegree("INTERMEDIATE").build()))
                                .qualifications(List.of(
                                        QualificationItemRequest.builder().qualificationId(bscId).build()))
                                .build())))
                .andExpect(status().isOk());

        byte[] cvBytes = "%PDF-1.4\nLaila CV E2E".getBytes(StandardCharsets.UTF_8);
        MvcResult cvResult = mockMvc.perform(post("/api/v1/job-seekers/me/cvs")
                        .header("Authorization", "Bearer " + seekerJwt)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(UploadCvRequest.builder()
                                .fileName("laila_e2e.pdf")
                                .contentType("application/pdf")
                                .contentBase64(Base64.getEncoder().encodeToString(cvBytes))
                                .build())))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.fileFid").isString())
                .andReturn();
        JsonNode cvJson = objectMapper.readTree(cvResult.getResponse().getContentAsString());
        long cvId = cvJson.get("id").asLong();
        String fileFid = cvJson.get("fileFid").asText();
        assertTrue(fileFid.startsWith("2403"));

        // Verify File download endpoint returns exact bytes stored on disk
        MvcResult downloaded = mockMvc.perform(get("/api/v1/files/" + fileFid + "/download")
                        .header("Authorization", "Bearer " + seekerJwt))
                .andExpect(status().isOk())
                .andReturn();
        assertEquals("%PDF-1.4\nLaila CV E2E",
                new String(downloaded.getResponse().getContentAsByteArray(), StandardCharsets.UTF_8));

        // 7. Hybrid Matching Recommendations
        when(aiMatchingClient.recommend(anyList(), anyInt(), anyDouble())).thenReturn(AiRecommendationDTO.builder()
                .rfPredictedTitles(List.of(AiCareerPredictionDTO.builder()
                        .jobTitle("Platform Engineer")
                        .confidence(0.95)
                        .build()))
                .recommendedPosts(List.of(AiMatchItemDTO.builder()
                        .postId(String.valueOf(postId))
                        .jobTitle("Platform Engineer")
                        .hybridScore(0.92)
                        .similarityScore(0.90)
                        .matchSource("HYBRID")
                        .matchedSkills(List.of("Java", "Docker"))
                        .build()))
                .fallbackUsed(false)
                .build());

        mockMvc.perform(post("/api/v1/matching/recommendations")
                        .header("Authorization", "Bearer " + seekerJwt)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(RecommendationRequest.builder()
                                .skills(List.of("Java", "Docker"))
                                .topK(5)
                                .threshold(0.2)
                                .build())))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.recommendedPosts[0].postId").value(postId));

        // 8. Job Seeker applies with CV FID (snapshotted into domain 2601) & Employer verifies notification
        MvcResult appResult = mockMvc.perform(post("/api/v1/posts/" + postId + "/applications")
                        .header("Authorization", "Bearer " + seekerJwt)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(ApplyRequest.builder()
                                .experience("4 years distributed systems")
                                .cvId(cvId)
                                .build())))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.matchPercentage").value(100))
                .andExpect(jsonPath("$.attachedCvFid").isString())
                .andReturn();
        JsonNode appJson = objectMapper.readTree(appResult.getResponse().getContentAsString());
        long applicationId = appJson.get("id").asLong();
        String snapshotFid = appJson.get("attachedCvFid").asText();
        assertTrue(snapshotFid.startsWith("2601"));

        mockMvc.perform(get("/api/v1/posts/" + postId + "/applications/ranked")
                        .header("Authorization", "Bearer " + employerJwt))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].attachedCvFid").value(snapshotFid));

        MvcResult employerDownload = mockMvc.perform(get("/api/v1/files/" + snapshotFid + "/download")
                        .header("Authorization", "Bearer " + employerJwt))
                .andExpect(status().isOk())
                .andReturn();
        assertEquals("%PDF-1.4\nLaila CV E2E",
                new String(employerDownload.getResponse().getContentAsByteArray(), StandardCharsets.UTF_8));

        mockMvc.perform(org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch(
                        "/api/v1/applications/" + applicationId + "/accept")
                        .header("Authorization", "Bearer " + employerJwt))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("ACCEPTED"));

        mockMvc.perform(get("/api/v1/notifications")
                        .header("Authorization", "Bearer " + employerJwt))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.unreadCount").exists());
    }

    private String signupCompany(String companyName, String email) throws Exception {
        MvcResult result = mockMvc.perform(post("/api/v1/auth/companies/signup")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(SignupCompanyRequest.builder()
                                .userName(companyName)
                                .email(email)
                                .password("AdminPass123!")
                                .address("Cairo")
                                .build())))
                .andExpect(status().isCreated())
                .andReturn();
        return objectMapper.readTree(result.getResponse().getContentAsString()).get("token").asText();
    }

    private String signupSeeker(String userName, String email) throws Exception {
        MvcResult result = mockMvc.perform(post("/api/v1/auth/job-seekers/signup")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(SignupJobSeekerRequest.builder()
                                .userName(userName)
                                .email(email)
                                .password("SeekerPass123!")
                                .address("Cairo")
                                .build())))
                .andExpect(status().isCreated())
                .andReturn();
        return objectMapper.readTree(result.getResponse().getContentAsString()).get("token").asText();
    }

    private String signin(String email, String password) throws Exception {
        MvcResult result = mockMvc.perform(post("/api/v1/auth/signin")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(SigninRequest.builder()
                                .email(email)
                                .password(password)
                                .build())))
                .andExpect(status().isOk())
                .andReturn();
        return objectMapper.readTree(result.getResponse().getContentAsString()).get("token").asText();
    }

    private long postAndExtractId(String path, String jwt, Object body) throws Exception {
        MvcResult result = mockMvc.perform(post(path)
                        .header("Authorization", "Bearer " + jwt)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(body)))
                .andExpect(status().isCreated())
                .andReturn();
        return objectMapper.readTree(result.getResponse().getContentAsString()).get("id").asLong();
    }
}
