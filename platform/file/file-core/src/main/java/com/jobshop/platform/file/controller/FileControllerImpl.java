package com.jobshop.platform.file.controller;

import com.jobshop.lib.common.model.enums.AppLanguages;
import com.jobshop.platform.file.api.service.FileService;
import com.jobshop.platform.file.controller.config.SecurityAPIScopes;
import com.jobshop.platform.file.controller.generated.FileController;
import com.jobshop.platform.file.core.mapper.FileMapper;
import com.jobshop.platform.file.core.service.utils.StorageServiceImpl;
import com.jobshop.platform.file.model.generated.FileVTO;
import com.jobshop.platform.file.model.generated.UploadFileVTO;
import com.jobshop.platform.file.model.helpers.FileInfo;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.core.io.Resource;
import org.springframework.http.ContentDisposition;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.MediaTypeFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.annotation.Secured;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.nio.charset.StandardCharsets;

import static com.jobshop.lib.rest.model.config.ServiceAPIScopes.INTERNAL_SERVICE;

@RestController
@RequiredArgsConstructor
public class FileControllerImpl implements FileController {

    private final FileService fileService;
    private final FileMapper mapper;

    @Override
    @Secured({SecurityAPIScopes.SC_DOWNLOAD_FILE, INTERNAL_SERVICE})
    public ResponseEntity<Resource> _downloadFile(String fid, AppLanguages language) {
        FileInfo fileInfo = fileService.downloadFile(fid, language);
        String safeFilename = StorageServiceImpl.sanitizeFilename(fileInfo.getOriginalFilename());
        MediaType contentType = MediaTypeFactory.getMediaType(safeFilename)
                .orElse(MediaType.APPLICATION_OCTET_STREAM);

        ByteArrayResource resource = new ByteArrayResource(fileInfo.getContent());
        ContentDisposition disposition = ContentDisposition.attachment()
                .filename(safeFilename, StandardCharsets.UTF_8)
                .build();

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, disposition.toString())
                .contentType(contentType)
                .contentLength(fileInfo.getContent().length)
                .body(resource);
    }

    @Override
    @Secured({SecurityAPIScopes.SC_READ_FILE, INTERNAL_SERVICE})
    public ResponseEntity<FileVTO> _getFileMetadata(String fid) {
        return ResponseEntity.ok(fileService.getFileByFID(fid));
    }

    @Override
    @Secured({SecurityAPIScopes.SC_UPLOAD_FILE, INTERNAL_SERVICE})
    public ResponseEntity<UploadFileVTO> _uploadFile(Integer domainId, MultipartFile file, AppLanguages language) {
        FileInfo fileInfo = mapper.toFileInfo(file);
        return ResponseEntity.ok(fileService.uploadFile(fileInfo, domainId, language));
    }

    @Override
    @Secured({SecurityAPIScopes.SC_DELETE_FILE, INTERNAL_SERVICE})
    public ResponseEntity<Void> _deleteFile(String fid) {
        fileService.deleteByFid(fid);
        return ResponseEntity.noContent().build();
    }
}
