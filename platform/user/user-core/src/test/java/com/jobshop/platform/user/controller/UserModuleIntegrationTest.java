package com.jobshop.platform.user.controller;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.jobshop.lib.common.annotation.imports.ImportCommon;
import com.jobshop.lib.logger.annotation.imports.ImportLogger;
import com.jobshop.lib.mq.api.service.MQClientService;
import com.jobshop.lib.rest.annotation.imports.ImportRESTAdapter;
import com.jobshop.lib.security.annotation.imports.ImportSecurityAdapter;
import com.jobshop.lib.session.annotation.imports.ImportRequestContext;
import com.jobshop.lib.sql.db.adapter.annotation.ImportSQLDBAdapter;
import com.jobshop.platform.user.annotation.imports.ImportUserCore;
import com.jobshop.platform.user.annotation.imports.ImportUserRepository;
import com.jobshop.platform.user.api.repository.UserRepository;
import com.jobshop.platform.user.model.generated.PasswordResetConfirmRequest;
import com.jobshop.platform.user.model.generated.PasswordResetRequest;
import com.jobshop.platform.user.model.generated.SigninRequest;
import com.jobshop.platform.user.model.generated.SignupCompanyRequest;
import com.jobshop.platform.user.model.generated.SignupJobSeekerRequest;
import com.jobshop.platform.user.model.generated.UpdateContactsRequest;
import com.jobshop.platform.user.model.generated.UpdateUserProfileRequest;
import com.jobshop.platform.user.model.entity.User;
import com.jobshop.platform.user.model.enums.UserEvents;
import com.jobshop.platform.user.model.event.data.PasswordResetEventData;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringBootConfiguration;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.security.access.annotation.Secured;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(classes = UserModuleIntegrationTest.TestApplication.class)
@AutoConfigureMockMvc
@TestPropertySource(properties = {
        "spring.datasource.url=jdbc:h2:mem:user_test_db;MODE=MySQL;DB_CLOSE_DELAY=-1;DATABASE_TO_LOWER=TRUE",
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
class UserModuleIntegrationTest {

    @SpringBootConfiguration
    @EnableAutoConfiguration
    @ImportCommon
    @ImportLogger
    @ImportRequestContext
    @ImportRESTAdapter
    @ImportSecurityAdapter
    @ImportSQLDBAdapter
    @ImportUserRepository
    @ImportUserCore
    static class TestApplication {
        @RestController
        static class ForbiddenProbeController {
            @GetMapping("/api/v1/users/admin-only-probe")
            @Secured({"999999"})
            public String adminOnlyProbe() {
                return "ok";
            }
        }
    }

    @Autowired private MockMvc mockMvc;
    @Autowired private ObjectMapper objectMapper;
    @Autowired private UserRepository userRepository;

    @MockitoBean private MQClientService mqClientService;

    @Test
    void fullAuthProfileFollowResetAndSecurityErrorsLifecycle() throws Exception {
        // 1. Unauthenticated access -> 401 JWT_TOKEN-0005 JSON ErrorVTO
        mockMvc.perform(get("/api/v1/users/me"))
                .andExpect(status().isUnauthorized())
                .andExpect(jsonPath("$.code").value("JWT_TOKEN-0005"));

        // 2. Job seeker signup -> 201 + JWT + location created
        SignupJobSeekerRequest seekerReq = SignupJobSeekerRequest.builder()
                .userName("Sara Candidate")
                .email("sara@jobshop.dev")
                .password("Password123!")
                .address("Alexandria, Egypt")
                .contacts(List.of("01001234567"))
                .build();

        MvcResult signupRes = mockMvc.perform(post("/api/v1/auth/job-seekers/signup")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(seekerReq)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.token").isNotEmpty())
                .andExpect(jsonPath("$.role").value("ROLE_JOB_SEEKER"))
                .andReturn();

        JsonNode seekerAuth = objectMapper.readTree(signupRes.getResponse().getContentAsString());
        String seekerJwt = seekerAuth.get("token").asText();
        long seekerId = seekerAuth.get("userId").asLong();

        // 3. Duplicate email -> 409 USER-0002 ErrorVTO
        mockMvc.perform(post("/api/v1/auth/job-seekers/signup")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(seekerReq)))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.code").value("USER-0002"));

        // 4. Locations public endpoint returns newly added location
        mockMvc.perform(get("/api/v1/locations/values"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0]").value("Alexandria, Egypt"));

        // 5. Company signup -> 201
        SignupCompanyRequest companyReq = SignupCompanyRequest.builder()
                .userName("Acme Tech HR")
                .email("hr@acmetech.dev")
                .password("Company123!")
                .address("Cairo, Egypt")
                .build();
        MvcResult companyRes = mockMvc.perform(post("/api/v1/auth/companies/signup")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(companyReq)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.role").value("ROLE_ADMIN"))
                .andReturn();
        long companyId = objectMapper.readTree(companyRes.getResponse().getContentAsString()).get("userId").asLong();

        // 6. Authenticated /me returns profile (without passwordHash!)
        mockMvc.perform(get("/api/v1/users/me")
                        .header("Authorization", "Bearer " + seekerJwt))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.email").value("sara@jobshop.dev"))
                .andExpect(jsonPath("$.reqUser").value(true))
                .andExpect(jsonPath("$.passwordHash").doesNotExist());

        // 7. Missing required scope -> 403 JWT_TOKEN-0006 JSON ErrorVTO
        mockMvc.perform(get("/api/v1/users/admin-only-probe")
                        .header("Authorization", "Bearer " + seekerJwt))
                .andExpect(status().isForbidden())
                .andExpect(jsonPath("$.code").value("JWT_TOKEN-0006"));

        // 8. Update contacts cleanly deduplicates
        mockMvc.perform(put("/api/v1/users/me/contacts")
                        .header("Authorization", "Bearer " + seekerJwt)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(UpdateContactsRequest.builder()
                                .contacts(List.of("01001234567", " 01001234567 ", "github.com/sara"))
                                .build())))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.contacts.length()").value(2));

        // 8b. Update selective account profile fields without wiping pre-inserted address/firstName/contacts
        mockMvc.perform(put("/api/v1/users/me")
                        .header("Authorization", "Bearer " + seekerJwt)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(UpdateUserProfileRequest.builder()
                                .lastName("Hassan")
                                .build())))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.userName").value("Sara Candidate"))
                .andExpect(jsonPath("$.firstName").value("Sara Candidate"))
                .andExpect(jsonPath("$.lastName").value("Hassan"))
                .andExpect(jsonPath("$.address").value("Alexandria, Egypt"))
                .andExpect(jsonPath("$.contacts.length()").value(2));

        // 9. Self-follow rejected (FOLLOW-0001), following company toggles cleanly
        mockMvc.perform(put("/api/v1/users/" + seekerId + "/follow")
                        .header("Authorization", "Bearer " + seekerJwt))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.code").value("FOLLOW-0001"));

        mockMvc.perform(put("/api/v1/users/" + companyId + "/follow")
                        .header("Authorization", "Bearer " + seekerJwt))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.followed").value(true))
                .andExpect(jsonPath("$.followersCount").value(1));

        // 10. Password reset request publishes MQ event, confirm updates BCrypt hash
        mockMvc.perform(post("/api/v1/auth/password-reset/requests")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(new PasswordResetRequest("sara@jobshop.dev"))))
                .andExpect(status().isAccepted());

        ArgumentCaptor<PasswordResetEventData> resetCaptor = ArgumentCaptor.forClass(PasswordResetEventData.class);
        verify(mqClientService).sendTransactionalMessage(eq(UserEvents.PASSWORD_RESET_REQUESTED), resetCaptor.capture());
        String resetToken = resetCaptor.getValue().getResetToken();

        mockMvc.perform(post("/api/v1/auth/password-reset/confirm")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(PasswordResetConfirmRequest.builder()
                                .token(resetToken)
                                .newPassword("UpdatedPass99!")
                                .build())))
                .andExpect(status().isOk());

        // Old password fails with 401, new password succeeds with 200
        mockMvc.perform(post("/api/v1/auth/signin")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(new SigninRequest("sara@jobshop.dev", "Password123!"))))
                .andExpect(status().isUnauthorized())
                .andExpect(jsonPath("$.code").value("AUTH-0001"));

        mockMvc.perform(post("/api/v1/auth/signin")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(new SigninRequest("sara@jobshop.dev", "UpdatedPass99!"))))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.token").isNotEmpty());

        User persisted = userRepository.selectByEmail("sara@jobshop.dev").orElseThrow();
        assertNotEquals("UpdatedPass99!", persisted.getPasswordHash());
    }
}
