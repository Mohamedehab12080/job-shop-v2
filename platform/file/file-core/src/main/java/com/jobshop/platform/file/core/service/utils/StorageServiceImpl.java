package com.jobshop.platform.file.core.service.utils;

import com.jobshop.lib.common.model.exception.BusinessException;
import com.jobshop.platform.file.api.service.utils.StorageService;
import com.jobshop.platform.file.model.config.AbstractFileConfig;
import com.jobshop.platform.file.model.enums.FileErrors;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.Locale;

@Service
@RequiredArgsConstructor
public class StorageServiceImpl implements StorageService {

    public static String sanitizeFilename(String rawFilename) {
        if (rawFilename == null) {
            return "";
        }
        String nameOnly = rawFilename.replace('\\', '/');
        int lastSlash = nameOnly.lastIndexOf('/');
        if (lastSlash >= 0) {
            nameOnly = nameOnly.substring(lastSlash + 1);
        }
        return nameOnly.replaceAll("[\\r\\n\\t\\p{Cntrl}\"]", "").trim();
    }

    public static String extractExtension(String filename) {
        if (filename == null) {
            return "";
        }
        int dotIndex = filename.lastIndexOf('.');
        if (dotIndex < 0 || dotIndex == filename.length() - 1) {
            return "";
        }
        return filename.substring(dotIndex + 1).toLowerCase(Locale.ROOT);
    }

    private final AbstractFileConfig fileConfig;

    @Override
    public void write(String folderBase, String fileName, byte[] file) {
        Path basePath = Paths.get(folderBase).toAbsolutePath().normalize();
        Path targetPath = basePath.resolve(fileName).normalize();
        assertWithinRoot(targetPath, fileName);
        if (!targetPath.startsWith(basePath)) {
            throw new BusinessException(FileErrors.FILE_UPLOAD_FAILED, "Invalid target filename: " + fileName);
        }
        try (InputStream inputStream = new ByteArrayInputStream(file)) {
            if (!Files.exists(targetPath.getParent())) {
                Files.createDirectories(targetPath.getParent());
            }
            Files.copy(inputStream, targetPath, StandardCopyOption.REPLACE_EXISTING);
        } catch (IOException e) {
            throw new BusinessException(e, FileErrors.FILE_UPLOAD_FAILED, fileName);
        }
    }

    @Override
    public byte[] read(String completePath) {
        Path filePath = Paths.get(completePath).toAbsolutePath().normalize();
        assertWithinRoot(filePath, completePath);
        try {
            return Files.readAllBytes(filePath);
        } catch (IOException e) {
            throw new BusinessException(e, FileErrors.FILE_NOT_FOUND, completePath);
        }
    }

    @Override
    public void delete(String filePath) {
        Path path = Paths.get(filePath).toAbsolutePath().normalize();
        assertWithinRoot(path, filePath);
        try {
            Files.deleteIfExists(path);
        } catch (IOException e) {
            throw new BusinessException(e, FileErrors.FILE_DELETE_FAILED, filePath);
        }
    }

    private void assertWithinRoot(Path candidate, String description) {
        Path root = Paths.get(fileConfig.getRootBaseUrl()).toAbsolutePath().normalize();
        if (!candidate.startsWith(root)) {
            throw new BusinessException(FileErrors.INVALID_FID, description);
        }
    }
}
