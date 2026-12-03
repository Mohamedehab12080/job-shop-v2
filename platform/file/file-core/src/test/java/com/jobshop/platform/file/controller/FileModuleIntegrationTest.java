package com.jobshop.platform.file.controller;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.jobshop.lib.common.annotation.imports.ImportCommon;
import com.jobshop.lib.common.model.enums.AppLanguages;
import com.jobshop.lib.logger.annotation.imports.ImportLogger;
import com.jobshop.lib.mq.api.service.MQClientService;
import com.jobshop.lib.rest.annotation.imports.ImportRESTAdapter;
import com.jobshop.lib.security.annotation.imports.ImportSecurityAdapter;
import com.jobshop.lib.service.context.annotation.imports.ImportServiceContextRepository;
import com.jobshop.lib.session.annotation.imports.ImportRequestContext;
import com.jobshop.lib.sql.db.adapter.annotation.ImportSQLDBAdapter;
import com.jobshop.platform.file.annotation.imports.ImportFileCore;
import com.jobshop.platform.file.annotation.imports.ImportFileRepository;
import com.jobshop.platform.file.api.repository.DailyCounterRepository;
import com.jobshop.platform.file.api.repository.FileDomainConfigRepository;
import com.jobshop.platform.file.api.repository.FileRepository;
import com.jobshop.platform.file.api.repository.FileVersionRepository;
import com.jobshop.platform.file.model.filter.DailyCounterSearchFilter;
import com.jobshop.platform.file.model.filter.FileDomainConfigSearchFilter;
import com.jobshop.platform.file.model.filter.FileSearchFilter;
import com.jobshop.platform.file.model.filter.FileVersionSearchFilter;
import com.jobshop.platform.file.model.generated.FileVTO;
import com.jobshop.platform.file.model.generated.UploadFileVTO;
import com.jobshop.platform.file.model.helpers.FileInfo;
import com.jobshop.platform.file.proxy.annotation.ImportFileProxy;
import com.jobshop.platform.file.proxy.service.FileMgtProxyService;
import com.jobshop.platform.user.annotation.imports.ImportUserCore;
import com.jobshop.platform.user.annotation.imports.ImportUserRepository;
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
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.multipart;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(classes = FileModuleIntegrationTest.TestApplication.class)
@AutoConfigureMockMvc
@TestPropertySource(properties = {
        "spring.datasource.url=jdbc:h2:mem:file_test_db;MODE=MySQL;DB_CLOSE_DELAY=-1;DATABASE_TO_LOWER=TRUE",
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
class FileModuleIntegrationTest {

    @TempDir
    static Path tempStorageRoot;

    @DynamicPropertySource
    static void registerFileStorageProperties(DynamicPropertyRegistry registry) {
        registry.add("com.jobshop.platform.file.root-base-url", () -> tempStorageRoot.toString());
        registry.add("com.jobshop.platform.file.file-cleanup-scheduler-interval-in-min", () -> "15");
    }

    @SpringBootConfiguration
    @EnableAutoConfiguration(exclude = {ArtemisAutoConfiguration.class})
    @ImportCommon
    @ImportLogger
    @ImportRequestContext
    @ImportRESTAdapter
    @ImportSecurityAdapter
    @ImportSQLDBAdapter
    @ImportServiceContextRepository
    @ImportUserRepository
    @ImportUserCore
    @ImportFileRepository
    @ImportFileCore
    @ImportFileProxy
    static class TestApplication {
    }

    @Autowired private MockMvc mockMvc;
    @Autowired private ObjectMapper objectMapper;
    @Autowired private FileMgtProxyService fileMgtProxyService;
    @Autowired private FileRepository fileRepository;
    @Autowired private FileVersionRepository fileVersionRepository;
    @Autowired private FileDomainConfigRepository domainConfigRepository;
    @Autowired private DailyCounterRepository dailyCounterRepository;

    @MockitoBean
    private MQClientService mqClientService;

    @Test
    void uploadDownloadVersioningProxyLinkingAndQueryBuildersWorkEndToEnd() throws Exception {
        // 1. Register job seeker & extract JWT
        String email = "file.seeker@jobshop.dev";
        SignupJobSeekerRequest signup = SignupJobSeekerRequest.builder()
                .userName("File Tester")
                .email(email)
                .password("Secret123!")
                .address("Cairo")
                .build();

        MvcResult signupResult = mockMvc.perform(post("/api/v1/auth/job-seekers/signup")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(signup)))
                .andExpect(status().isCreated())
                .andReturn();
        String jwt = "Bearer " + objectMapper.readTree(signupResult.getResponse().getContentAsString())
                .get("token").asText();

        // 2. Upload v1 CV PDF to domain 2403
        byte[] v1Bytes = "%PDF-1.4\nCV Version 1".getBytes(StandardCharsets.UTF_8);
        MockMultipartFile v1Part = new MockMultipartFile(
                "file", "cv-v1.pdf", MediaType.APPLICATION_PDF_VALUE, v1Bytes);

        MvcResult uploadResult = mockMvc.perform(multipart("/api/v1/files/domains/2403/upload")
                        .file(v1Part)
                        .header("Authorization", jwt))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.fid").isString())
                .andReturn();
        JsonNode uploadJson = objectMapper.readTree(uploadResult.getResponse().getContentAsString());
        String fid = uploadJson.get("fid").asText();
        assertTrue(fid.startsWith("2403"));
        assertEquals(15, fid.length());

        // 3. Unauthenticated download must be rejected (401)
        mockMvc.perform(get("/api/v1/files/" + fid + "/download"))
                .andExpect(status().isUnauthorized());

        // 4. Disallowed extension (.exe) must fail with 400
        MockMultipartFile exePart = new MockMultipartFile(
                "file", "malware.exe", MediaType.APPLICATION_OCTET_STREAM_VALUE, "MZ".getBytes(StandardCharsets.UTF_8));
        mockMvc.perform(multipart("/api/v1/files/domains/2403/upload")
                        .file(exePart)
                        .header("Authorization", jwt))
                .andExpect(status().isBadRequest());

        // 5. Upload v2 for same FID and verify both versions exist
        byte[] v2Bytes = "%PDF-1.4\nCV Version 2 Updated".getBytes(StandardCharsets.UTF_8);
        MockMultipartFile v2Part = new MockMultipartFile(
                "file", "cv-v2.pdf", MediaType.APPLICATION_PDF_VALUE, v2Bytes);

        MvcResult v2Result = mockMvc.perform(multipart("/api/v1/files/" + fid + "/versions/upload")
                        .file(v2Part)
                        .header("Authorization", jwt))
                .andExpect(status().isOk())
                .andReturn();
        String v2Fid = objectMapper.readTree(v2Result.getResponse().getContentAsString()).get("fid").asText();
        assertEquals(18, v2Fid.length());
        assertTrue(v2Fid.endsWith("002"));

        mockMvc.perform(get("/api/v1/files/" + fid + "/versions")
                        .header("Authorization", jwt))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2));

        // 6. Download latest (15-digit -> v2) and specific v1 (18-digit -> v1)
        byte[] latestDownloaded = mockMvc.perform(get("/api/v1/files/" + fid + "/download")
                        .header("Authorization", jwt))
                .andExpect(status().isOk())
                .andReturn().getResponse().getContentAsByteArray();
        assertArrayEquals(v2Bytes, latestDownloaded);

        byte[] v1Downloaded = mockMvc.perform(get("/api/v1/files/" + fid + "001/download")
                        .header("Authorization", jwt))
                .andExpect(status().isOk())
                .andReturn().getResponse().getContentAsByteArray();
        assertArrayEquals(v1Bytes, v1Downloaded);

        // 7. Proxy linking & QueryBuilder verification
        UploadFileVTO proxyUploaded = fileMgtProxyService.uploadFile(
                2403,
                FileInfo.builder()
                        .originalFilename("proxy-cv.pdf")
                        .extension("pdf")
                        .size(12)
                        .contentType(MediaType.APPLICATION_PDF_VALUE)
                        .content("proxy-bytes!".getBytes(StandardCharsets.UTF_8))
                        .build(),
                AppLanguages.EN);
        fileMgtProxyService.updateFileUsage(2403, "SEEKER_CV_99", List.of(proxyUploaded.getFid()));

        FileVTO meta = fileMgtProxyService.getFileByFID(proxyUploaded.getFid());
        assertEquals("proxy-cv.pdf", meta.getOriginalFilename());

        assertEquals(1, fileRepository.countAllByFilters(FileSearchFilter.builder()
                .domainId(2403)
                .entityId("SEEKER_CV_99")
                .build()));
        assertEquals(2, fileVersionRepository.countAllByFilters(FileVersionSearchFilter.builder()
                .fids(List.of(fid))
                .build()));
        assertEquals(1, domainConfigRepository.countAllByFilters(FileDomainConfigSearchFilter.builder()
                .domainId(2403)
                .build()));
        assertEquals(1, dailyCounterRepository.countAllByFilters(DailyCounterSearchFilter.builder()
                .id(1)
                .build()));

        // 8. Delete v1 only via REST and verify v2 remains, then delete whole file
        mockMvc.perform(delete("/api/v1/files/" + fid + "001")
                        .header("Authorization", jwt))
                .andExpect(status().isNoContent());
        mockMvc.perform(get("/api/v1/files/" + fid + "/versions")
                        .header("Authorization", jwt))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1));

        mockMvc.perform(delete("/api/v1/files/" + fid)
                        .header("Authorization", jwt))
                .andExpect(status().isNoContent());
    }
}
