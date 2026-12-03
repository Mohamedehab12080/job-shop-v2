package com.jobshop.platform.file.controller;

import com.jobshop.platform.file.api.service.FileVersionService;
import com.jobshop.platform.file.controller.config.SecurityAPIScopes;
import com.jobshop.platform.file.controller.generated.FileVersionController;
import com.jobshop.platform.file.core.mapper.FileMapper;
import com.jobshop.platform.file.model.generated.FileVTO;
import com.jobshop.platform.file.model.generated.UploadFileVTO;
import com.jobshop.platform.file.model.helpers.FileInfo;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.annotation.Secured;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

import static com.jobshop.lib.rest.model.config.ServiceAPIScopes.INTERNAL_SERVICE;

@RestController
@RequiredArgsConstructor
public class FileVersionControllerImpl implements FileVersionController {

    private final FileVersionService fileVersionService;
    private final FileMapper mapper;

    @Override
    @Secured({SecurityAPIScopes.SC_READ_ALL_FILE_VERSIONS, INTERNAL_SERVICE})
    public ResponseEntity<List<FileVTO>> _getAllVersions(String fid) {
        return ResponseEntity.ok(fileVersionService.getAllVersions(fid));
    }

    @Override
    @Secured({SecurityAPIScopes.SC_UPLOAD_FILE_VERSION, INTERNAL_SERVICE})
    public ResponseEntity<UploadFileVTO> _uploadNewVersion(String fid, MultipartFile file) {
        FileInfo fileInfo = mapper.toFileInfo(file);
        return ResponseEntity.ok(fileVersionService.uploadNewVersion(fid, fileInfo));
    }
}
