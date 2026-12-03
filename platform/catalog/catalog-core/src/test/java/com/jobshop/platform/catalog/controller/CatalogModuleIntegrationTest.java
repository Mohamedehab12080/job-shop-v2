package com.jobshop.platform.catalog.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.jobshop.lib.common.annotation.imports.ImportCommon;
import com.jobshop.lib.common.model.generated.DescriptionTO;
import com.jobshop.lib.common.model.generated.TitleTO;
import com.jobshop.lib.logger.annotation.imports.ImportLogger;
import com.jobshop.lib.rest.annotation.imports.ImportRESTAdapter;
import com.jobshop.lib.security.annotation.imports.ImportSecurityAdapter;
import com.jobshop.lib.security.annotation.imports.ImportSecurityAdapterMock;
import com.jobshop.lib.session.annotation.imports.ImportRequestContext;
import com.jobshop.lib.sql.db.adapter.annotation.ImportSQLDBAdapter;
import com.jobshop.lib.user.adapter.mock.annotation.imports.ImportUserAdapterMock;
import com.jobshop.lib.user.adapter.mock.core.service.MockUsers;
import com.jobshop.platform.catalog.annotation.imports.ImportCatalogCore;
import com.jobshop.platform.catalog.annotation.imports.ImportCatalogRepository;
import com.jobshop.platform.catalog.controller.config.SecurityAPIScopes;
import com.jobshop.platform.catalog.model.generated.FieldDTO;
import com.jobshop.platform.catalog.model.generated.JobTemplateDTO;
import com.jobshop.platform.catalog.model.generated.QualificationDTO;
import com.jobshop.platform.catalog.model.generated.SkillDTO;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringBootConfiguration;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import java.util.List;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(classes = CatalogModuleIntegrationTest.TestApplication.class)
@AutoConfigureMockMvc
@TestPropertySource(properties = {
        "spring.datasource.url=jdbc:h2:mem:catalog_test_db;MODE=MySQL;DB_CLOSE_DELAY=-1;DATABASE_TO_LOWER=TRUE",
        "spring.datasource.driver-class-name=org.h2.Driver",
        "spring.datasource.username=sa",
        "spring.datasource.password=",
        "spring.jpa.hibernate.ddl-auto=validate",
        "spring.liquibase.change-log=classpath:db/changelog-catalog-test.xml",
        "com.jobshop.lib.security.jwt-salt=test-super-secret-jwt-signing-key-at-least-32-bytes",
        "com.jobshop.lib.security.expiration-time-in-hours=24"
})
class CatalogModuleIntegrationTest {

    @SpringBootConfiguration
    @EnableAutoConfiguration
    @ImportCommon
    @ImportLogger
    @ImportRequestContext
    @ImportRESTAdapter
    @ImportSecurityAdapter
    @ImportSecurityAdapterMock
    @ImportSQLDBAdapter
    @ImportUserAdapterMock
    @ImportCatalogRepository
    @ImportCatalogCore
    static class TestApplication {
    }

    @Autowired private MockMvc mockMvc;
    @Autowired private ObjectMapper objectMapper;

    @BeforeAll
    static void assignMockScopes() {
        MockUsers.findByUsername(MockUsers.Usernames.SUPER_ADMIN)
                .ifPresent(u -> u.setScopes(List.of(SecurityAPIScopes.SC_READ_CATALOG, SecurityAPIScopes.SC_MANAGE_CATALOG)));
        MockUsers.findByUsername(MockUsers.Usernames.REQUEST_EMPLOYEE)
                .ifPresent(u -> u.setScopes(List.of(SecurityAPIScopes.SC_READ_CATALOG)));
    }

    @Test
    void catalogLifecycleSecurityAndTemplateComposition() throws Exception {
        // 1. Unauthenticated request -> 401 JWT_TOKEN-0005
        mockMvc.perform(get("/api/v1/catalog/skills"))
                .andExpect(status().isUnauthorized())
                .andExpect(jsonPath("$.code").value("JWT_TOKEN-0005"));

        // 2. Read-only user blocked from catalog writes -> 403 JWT_TOKEN-0006
        SkillDTO javaSkill = SkillDTO.builder()
                .title(TitleTO.builder().titleEn("Java").titleAr("جافا").build())
                .build();
        mockMvc.perform(post("/api/v1/catalog/skills")
                        .header("Authorization", "Bearer " + MockUsers.Usernames.REQUEST_EMPLOYEE)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(javaSkill)))
                .andExpect(status().isForbidden())
                .andExpect(jsonPath("$.code").value("JWT_TOKEN-0006"));

        // 3. Create Skill, Qualification, Field, and JobTemplate as SUPER_ADMIN
        MvcResult skillRes = mockMvc.perform(post("/api/v1/catalog/skills")
                        .header("Authorization", "Bearer " + MockUsers.Usernames.SUPER_ADMIN)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(javaSkill)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.title.titleEn").value("Java"))
                .andReturn();
        long skillId = objectMapper.readTree(skillRes.getResponse().getContentAsString()).get("id").asLong();

        // Duplicate skill -> 409 SKILL-0002
        mockMvc.perform(post("/api/v1/catalog/skills")
                        .header("Authorization", "Bearer " + MockUsers.Usernames.SUPER_ADMIN)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(javaSkill)))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.code").value("SKILL-0002"));

        QualificationDTO csDegree = QualificationDTO.builder()
                .title(TitleTO.builder().titleEn("B.Sc. Computer Science").titleAr("بكالوريوس علوم الحاسب").build())
                .build();
        MvcResult qualRes = mockMvc.perform(post("/api/v1/catalog/qualifications")
                        .header("Authorization", "Bearer " + MockUsers.Usernames.SUPER_ADMIN)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(csDegree)))
                .andExpect(status().isCreated())
                .andReturn();
        long qualId = objectMapper.readTree(qualRes.getResponse().getContentAsString()).get("id").asLong();

        FieldDTO backendField = FieldDTO.builder()
                .title(TitleTO.builder().titleEn("Backend Engineering").titleAr("تطوير الواجهات الخلفية").build())
                .description(DescriptionTO.builder().descriptionEn("Server-side services").build())
                .build();
        MvcResult fieldRes = mockMvc.perform(post("/api/v1/catalog/fields")
                        .header("Authorization", "Bearer " + MockUsers.Usernames.SUPER_ADMIN)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(backendField)))
                .andExpect(status().isCreated())
                .andReturn();
        long fieldId = objectMapper.readTree(fieldRes.getResponse().getContentAsString()).get("id").asLong();

        JobTemplateDTO template = JobTemplateDTO.builder()
                .fieldId(fieldId)
                .title(TitleTO.builder().titleEn("Senior Java Engineer").titleAr("مهندس جافا أول").build())
                .skillIds(List.of(skillId))
                .qualificationIds(List.of(qualId))
                .build();
        MvcResult tplRes = mockMvc.perform(post("/api/v1/catalog/job-templates")
                        .header("Authorization", "Bearer " + MockUsers.Usernames.SUPER_ADMIN)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(template)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.skills[0].title.titleEn").value("Java"))
                .andExpect(jsonPath("$.qualifications[0].title.titleEn").value("B.Sc. Computer Science"))
                .andReturn();
        long templateId = objectMapper.readTree(tplRes.getResponse().getContentAsString()).get("id").asLong();

        // 4. Read user can browse skills, fields, templates, and sub-resources
        mockMvc.perform(get("/api/v1/catalog/job-templates/" + templateId + "/skills")
                        .header("Authorization", "Bearer " + MockUsers.Usernames.REQUEST_EMPLOYEE))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(skillId));

        mockMvc.perform(get("/api/v1/catalog/job-templates/" + templateId + "/qualifications")
                        .header("Authorization", "Bearer " + MockUsers.Usernames.REQUEST_EMPLOYEE))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(qualId));
    }
}
