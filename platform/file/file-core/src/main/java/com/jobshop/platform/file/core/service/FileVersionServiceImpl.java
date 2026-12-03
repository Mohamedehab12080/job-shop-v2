package com.jobshop.platform.file.core.service;

import com.jobshop.lib.common.model.exception.BusinessException;
import com.jobshop.lib.logger.annotation.LogClass;
import com.jobshop.lib.mq.api.service.MQClientService;
import com.jobshop.lib.sql.db.adapter.model.dto.PaginationInfo;
import com.jobshop.lib.sql.db.adapter.model.dto.SortingInfo;
import com.jobshop.lib.sql.db.adapter.model.generated.OrderDirections;
import com.jobshop.platform.file.api.repository.FileRepository;
import com.jobshop.platform.file.api.repository.FileVersionRepository;
import com.jobshop.platform.file.api.service.FileDomainConfigService;
import com.jobshop.platform.file.api.service.FileVersionService;
import com.jobshop.platform.file.api.service.utils.FileIdGeneratorService;
import com.jobshop.platform.file.api.service.utils.StorageService;
import com.jobshop.platform.file.core.mapper.FileMapper;
import com.jobshop.platform.file.model.config.AbstractFileConfig;
import com.jobshop.platform.file.model.entity.FlFile;
import com.jobshop.platform.file.model.entity.FlFileVersion;
import com.jobshop.platform.file.model.event.data.FileVersionEventData;
import com.jobshop.platform.file.model.filter.FileVersionSearchFilter;
import com.jobshop.platform.file.model.generated.FileVTO;
import com.jobshop.platform.file.model.generated.UploadFileVTO;
import com.jobshop.platform.file.model.helpers.FileInfo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

import static com.jobshop.platform.file.model.enums.FileErrors.FILE_NOT_FOUND;
import static com.jobshop.platform.file.model.enums.FileEvents.UPLOAD_FILE;

@Service
@LogClass
@RequiredArgsConstructor
public class FileVersionServiceImpl implements FileVersionService {

    private final FileRepository fileRepository;
    private final FileVersionRepository fileVersionRepository;
    private final FileDomainConfigService domainService;
    private final FileIdGeneratorService fileIdGeneratorService;
    private final FileMapper fileMapper;
    private final StorageService storageService;
    private final AbstractFileConfig fileConfig;
    private final MQClientService mqClientService;

    @Override
    @Transactional
    public UploadFileVTO uploadNewVersion(String fid, FileInfo fileInfo) {
        FlFile originalFile = fileRepository.selectByFId(fid)
                .orElseThrow(() -> new BusinessException(FILE_NOT_FOUND, fid));
        domainService.validateFile(originalFile.getDomain(), fileInfo);

        Integer nextVersion = (originalFile.getLastVersion() != null ? originalFile.getLastVersion() : 0) + 1;
        String versionFid = fileIdGeneratorService.generate(originalFile.getFid(), nextVersion);

        originalFile.setLastVersion(nextVersion);
        if (fileInfo.getExtension() != null && !fileInfo.getExtension().isBlank()) {
            originalFile.setExtension(fileInfo.getExtension());
        }
        originalFile = fileRepository.update(originalFile);

        FlFileVersion newVersion = fileMapper.toFlFileVersion(fileInfo, originalFile, nextVersion, versionFid);
        FlFileVersion savedVersion = fileVersionRepository.insert(newVersion);

        Path storagePath = Paths.get(fileConfig.getRootBaseUrl(), originalFile.getDomain().getBaseFolder());
        storageService.write(storagePath.toString(), savedVersion.getServerFileName(), fileInfo.getContent());

        FileVersionEventData eventData = fileMapper.toFileVersionEventData(savedVersion);
        mqClientService.sendMessage(UPLOAD_FILE, eventData);

        return new UploadFileVTO().fid(versionFid);
    }

    @Override
    public List<FileVTO> getAllVersions(String fid) {
        FlFile file = fileRepository.selectByFId(fid)
                .orElseThrow(() -> new BusinessException(FILE_NOT_FOUND, fid));

        FileVersionSearchFilter filter = FileVersionSearchFilter.builder()
                .fileIds(List.of(file.getId()))
                .sorting(new SortingInfo<>(FileVersionSearchFilter.OrderByAttributes.VERSION, OrderDirections.ASC))
                .pagination(PaginationInfo.noPagination())
                .build();

        List<FlFileVersion> versions = fileVersionRepository.selectAllByFilters(filter);
        if (versions.isEmpty()) {
            return List.of();
        }
        return versions.stream()
                .map(fileMapper::toFileVTO)
                .toList();
    }
}
