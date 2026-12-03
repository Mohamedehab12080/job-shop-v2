package com.jobshop.platform.file.core.service;

import com.jobshop.lib.common.model.exception.BusinessException;
import com.jobshop.platform.file.core.service.utils.StorageServiceImpl;
import com.jobshop.platform.file.model.config.AbstractFileConfig;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;

class StorageAndFilenameUnitTest {

    @TempDir
    Path tempDir;

    @Test
    void storageService_writeReadDeleteAndRejectPathTraversal() {
        AbstractFileConfig config = new AbstractFileConfig(tempDir.toString(), 15) {
        };
        StorageServiceImpl storageService = new StorageServiceImpl(config);

        Path domainFolder = tempDir.resolve("cvs");
        byte[] payload = "resume-content".getBytes(StandardCharsets.UTF_8);

        storageService.write(domainFolder.toString(), "JSCV-240326120300001001.pdf", payload);
        Path expectedFile = domainFolder.resolve("JSCV-240326120300001001.pdf");
        assertArrayEquals(payload, storageService.read(expectedFile.toString()));

        // Traversal attempt outside root must fail
        assertThrows(BusinessException.class,
                () -> storageService.write(domainFolder.toString(), "../../escape.txt", payload));
        assertThrows(BusinessException.class,
                () -> storageService.read(tempDir.resolve("../outside.txt").toString()));

        // Deleting an existing file removes it, and deleting again is idempotent
        storageService.delete(expectedFile.toString());
        assertFalse(Files.exists(expectedFile));
        assertDoesNotThrow(() -> storageService.delete(expectedFile.toString()));
    }

    @Test
    void sanitizeFilename_stripsDirectoriesAndQuotes() {
        assertEquals("resume.pdf", StorageServiceImpl.sanitizeFilename("C:\\fakepath\\resume.pdf"));
        assertEquals("cv_final.docx", StorageServiceImpl.sanitizeFilename("../../dir/\"cv_final\".docx\r\n"));
    }
}
