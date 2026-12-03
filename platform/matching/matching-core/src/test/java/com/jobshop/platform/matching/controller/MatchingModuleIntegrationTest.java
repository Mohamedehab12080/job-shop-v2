package com.jobshop.platform.matching.controller;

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
import com.jobshop.platform.company.model.generated.CreateCompanyFieldRequest;
import com.jobshop.platform.company.model.generated.ProvisionEmployerRequest;
import com.jobshop.platform.jobseeker.annotation.imports.ImportJobSeekerCore;
import com.jobshop.platform.jobseeker.annotation.imports.ImportJobSeekerRepository;
import com.jobshop.platform.jobseeker.model.generated.SaveSkillsQualificationsRequest;
import com.jobshop.platform.jobseeker.model.generated.SkillItemRequest;
import com.jobshop.platform.matching.adapter.ai.annotation.ImportAiMatchingAdapter;
import com.jobshop.platform.matching.annotation.imports.ImportMatchingCore;
import com.jobshop.platform.matching.annotation.imports.ImportMatchingRepository;
import com.jobshop.platform.matching.api.client.AiMatchingClient;
import com.jobshop.platform.matching.model.dto.AiCareerPredictionDTO;
import com.jobshop.platform.matching.model.dto.AiMatchItemDTO;
import com.jobshop.platform.matching.model.dto.AiRecommendationDTO;
import com.jobshop.platform.matching.model.dto.AiRetrainDTO;
import com.jobshop.platform.matching.model.generated.RecommendationRequest;
import com.jobshop.platform.post.annotation.imports.ImportPostCore;
import com.jobshop.platform.post.annotation.imports.ImportPostRepository;
import com.jobshop.platform.post.model.generated.PostDTO;
import com.jobshop.platform.user.annotation.imports.ImportUserCore;
import com.jobshop.platform.user.annotation.imports.ImportUserRepository;
import com.jobshop.platform.user.model.generated.SigninRequest;
import com.jobshop.platform.user.model.generated.SignupCompanyRequest;
import com.jobshop.platform.user.model.generated.SignupJobSeekerRequest;
import org.junit.jupiter.api.Test;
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

import static org.mockito.ArgumentMatchers.anyDouble;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(classes = MatchingModuleIntegrationTest.TestApplication.class)
@AutoConfigureMockMvc
@TestPropertySource(properties = {
        "spring.datasource.url=jdbc:h2:mem:matching_test_db;MODE=MySQL;DB_CLOSE_DELAY=-1;DATABASE_TO_LOWER=TRUE",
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
class MatchingModuleIntegrationTest {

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
    @ImportJobSeekerRepository
    @ImportJobSeekerCore
    @ImportPostRepository
    @ImportPostCore
    @ImportMatchingRepository
    @ImportAiMatchingAdapter
    @ImportMatchingCore
    static class TestApplication {
    }

    @Autowired private MockMvc mockMvc;
    @Autowired private ObjectMapper objectMapper;

    @MockitoBean private MQClientService mqClientService;
    @MockitoBean private AiMatchingClient aiMatchingClient;

    @Test
    void matchedFeedRecommendationsFallbackAndRetrainAuthorizationWorkEndToEnd() throws Exception {
        String adminJwt = signupCompany("Match Corp", "admin@match.dev");
        String seekerJwt = signupSeeker("Mona Seeker", "mona@match.dev");

        long javaId = postAndExtractId("/api/v1/catalog/skills", adminJwt, SkillDTO.builder()
                .title(TitleTO.builder().titleEn("Java").titleAr("جافا").build()).build());
        long dockerId = postAndExtractId("/api/v1/catalog/skills", adminJwt, SkillDTO.builder()
                .title(TitleTO.builder().titleEn("Docker").titleAr("دوكر").build()).build());
        long qualId = postAndExtractId("/api/v1/catalog/qualifications", adminJwt, QualificationDTO.builder()
                .title(TitleTO.builder().titleEn("B.Sc. Software").titleAr("هندسة برمجيات").build()).build());
        long fieldId = postAndExtractId("/api/v1/catalog/fields", adminJwt, FieldDTO.builder()
                .title(TitleTO.builder().titleEn("Backend Systems").titleAr("أنظمة الخلفية").build())
                .description(DescriptionTO.builder().descriptionEn("Backend").build()).build());
        long templateId = postAndExtractId("/api/v1/catalog/job-templates", adminJwt, JobTemplateDTO.builder()
                .fieldId(fieldId)
                .title(TitleTO.builder().titleEn("Java Developer").titleAr("مطور جافا").build())
                .skillIds(List.of(javaId, dockerId))
                .qualificationIds(List.of(qualId))
                .build());

        long companyFieldId = postAndExtractId("/api/v1/companies/me/fields", adminJwt, CreateCompanyFieldRequest.builder()
                .fieldId(fieldId)
                .skillIds(List.of(javaId, dockerId))
                .qualificationIds(List.of(qualId))
                .jobTemplateIds(List.of(templateId))
                .build());

        mockMvc.perform(post("/api/v1/companies/me/employers")
                        .header("Authorization", "Bearer " + adminJwt)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(ProvisionEmployerRequest.builder()
                                .userName("Match Employer")
                                .email("emp@match.dev")
                                .password("EmpPass123!")
                                .companyFieldIds(List.of(companyFieldId))
                                .build())))
                .andExpect(status().isCreated());
        String employerJwt = signin("emp@match.dev", "EmpPass123!");

        // Create two posts: Post A needs only Java (100% match for seeker); Post B needs Java+Docker+B.Sc. (33%)
        long postAId = postAndExtractId("/api/v1/posts", employerJwt, PostDTO.builder()
                .title("Core Java Engineer")
                .description("Java backend development")
                .companyFieldId(companyFieldId)
                .skillIds(List.of(javaId))
                .build());
        long postBId = postAndExtractId("/api/v1/posts", employerJwt, PostDTO.builder()
                .title("Full Stack Architect")
                .description("Requires Java, Docker and B.Sc.")
                .companyFieldId(companyFieldId)
                .jobTemplateId(templateId)
                .build());

        mockMvc.perform(put("/api/v1/job-seekers/me/skills-qualifications")
                        .header("Authorization", "Bearer " + seekerJwt)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(SaveSkillsQualificationsRequest.builder()
                                .skills(List.of(SkillItemRequest.builder().skillId(javaId).skillDegree("EXPERT").build()))
                                .qualifications(List.of())
                                .build())))
                .andExpect(status().isOk());

        // 1. Feed ranks Post A (100%, eligible=true) ahead of Post B (33%, eligible=false)
        mockMvc.perform(get("/api/v1/matching/feed")
                        .header("Authorization", "Bearer " + seekerJwt))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.totalElements").value(2))
                .andExpect(jsonPath("$.content[0].postId").value(postAId))
                .andExpect(jsonPath("$.content[0].matchPercentage").value(100))
                .andExpect(jsonPath("$.content[0].eligible").value(true))
                .andExpect(jsonPath("$.content[1].postId").value(postBId))
                .andExpect(jsonPath("$.content[1].matchPercentage").value(33))
                .andExpect(jsonPath("$.content[1].eligible").value(false));

        // 2. Hybrid AI recommendations hydrate live Post B + return careers & RF predictions
        when(aiMatchingClient.recommend(anyList(), anyInt(), anyDouble())).thenReturn(
                AiRecommendationDTO.builder()
                        .fallbackUsed(false)
                        .recommendedPosts(List.of(AiMatchItemDTO.builder()
                                .postId(String.valueOf(postBId))
                                .jobTitle("Full Stack Architect")
                                .hybridScore(0.79)
                                .matchSource("HYBRID")
                                .build()))
                        .recommendedCareers(List.of(AiMatchItemDTO.builder()
                                .jobTitle("Spring Architect")
                                .hybridScore(0.84)
                                .similarityScore(0.81)
                                .skillCoverage(0.75)
                                .rfConfidence(0.88)
                                .matchedSkills(List.of("Java"))
                                .missingSkills(List.of("Docker"))
                                .build()))
                        .rfPredictedTitles(List.of(AiCareerPredictionDTO.builder().jobTitle("Spring Architect").confidence(0.88).build()))
                        .build()
        );

        mockMvc.perform(post("/api/v1/matching/recommendations")
                        .header("Authorization", "Bearer " + seekerJwt)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(RecommendationRequest.builder()
                                .skills(List.of("Java"))
                                .topK(10)
                                .threshold(0.2)
                                .build())))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.fallbackUsed").value(false))
                .andExpect(jsonPath("$.recommendedPosts[0].postId").value(postBId))
                .andExpect(jsonPath("$.recommendedPosts[0].source").value("HYBRID"))
                .andExpect(jsonPath("$.recommendedCareers[0].jobTitle").value("Spring Architect"))
                .andExpect(jsonPath("$.rfPredictedTitles[0]").value("Spring Architect"));

        // 3. Deterministic fallback when AI returns fallbackUsed=true
        when(aiMatchingClient.recommend(anyList(), anyInt(), anyDouble())).thenReturn(
                AiRecommendationDTO.builder().fallbackUsed(true).build()
        );

        mockMvc.perform(post("/api/v1/matching/recommendations")
                        .header("Authorization", "Bearer " + seekerJwt)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(RecommendationRequest.builder()
                                .skills(List.of("Java"))
                                .build())))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.fallbackUsed").value(true))
                .andExpect(jsonPath("$.recommendedPosts[0].source").value("DETERMINISTIC_FALLBACK"));

        // 4. Retrain endpoint enforces ADMIN scope 270003
        when(aiMatchingClient.retrain()).thenReturn(AiRetrainDTO.builder().status("retrained").accuracy(0.95).numSamples(150).build());
        mockMvc.perform(post("/api/v1/matching/ai/retrain")
                        .header("Authorization", "Bearer " + seekerJwt))
                .andExpect(status().isForbidden());

        mockMvc.perform(post("/api/v1/matching/ai/retrain")
                        .header("Authorization", "Bearer " + adminJwt))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("retrained"))
                .andExpect(jsonPath("$.corpusSize").value(150));
    }

    private String signupCompany(String companyName, String email) throws Exception {
        MvcResult res = mockMvc.perform(post("/api/v1/auth/companies/signup")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(SignupCompanyRequest.builder()
                                .userName(companyName)
                                .email(email)
                                .password("Secret123!")
                                .address("Cairo")
                                .build())))
                .andExpect(status().isCreated())
                .andReturn();
        return objectMapper.readTree(res.getResponse().getContentAsString()).get("token").asText();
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
                .andReturn();
        return objectMapper.readTree(res.getResponse().getContentAsString()).get("token").asText();
    }

    private String signin(String email, String password) throws Exception {
        MvcResult res = mockMvc.perform(post("/api/v1/auth/signin")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(SigninRequest.builder()
                                .email(email)
                                .password(password)
                                .build())))
                .andExpect(status().isOk())
                .andReturn();
        return objectMapper.readTree(res.getResponse().getContentAsString()).get("token").asText();
    }

    private long postAndExtractId(String uri, String jwt, Object body) throws Exception {
        MvcResult res = mockMvc.perform(post(uri)
                        .header("Authorization", "Bearer " + jwt)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(body)))
                .andExpect(status().isCreated())
                .andReturn();
        JsonNode json = objectMapper.readTree(res.getResponse().getContentAsString());
        return json.get("id").asLong();
    }
}
