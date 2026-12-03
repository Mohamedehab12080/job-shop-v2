package com.jobshop.platform.file.api.service;

import com.jobshop.platform.file.model.generated.FileVTO;
import com.jobshop.platform.file.model.generated.UploadFileVTO;
import com.jobshop.platform.file.model.helpers.FileInfo;

import java.util.List;

public interface FileVersionService {
    UploadFileVTO uploadNewVersion(String fid, FileInfo fileInfo);
    List<FileVTO> getAllVersions(String fid);
}
