package com.jobshop.platform.file.core.service;

import com.jobshop.lib.common.model.enums.AppLanguages;
import com.jobshop.lib.common.model.exception.BusinessException;
import com.jobshop.lib.logger.annotation.LogClass;
import com.jobshop.lib.mq.api.service.MQClientService;
import com.jobshop.lib.sql.db.adapter.model.dto.PaginationInfo;
import com.jobshop.lib.sql.db.adapter.model.dto.SortingInfo;
import com.jobshop.lib.sql.db.adapter.model.generated.OrderDirections;
import com.jobshop.platform.file.api.repository.FileDomainConfigRepository;
import com.jobshop.platform.file.api.repository.FileRepository;
import com.jobshop.platform.file.api.repository.FileVersionRepository;
import com.jobshop.platform.file.api.service.FileDomainConfigService;
import com.jobshop.platform.file.api.service.FileService;
import com.jobshop.platform.file.api.service.utils.FileIdGeneratorService;
import com.jobshop.platform.file.api.service.utils.StorageService;
import com.jobshop.platform.file.core.mapper.FileMapper;
import com.jobshop.platform.file.model.config.AbstractFileConfig;
import com.jobshop.platform.file.model.entity.FlDomainConfig;
import com.jobshop.platform.file.model.entity.FlFile;
import com.jobshop.platform.file.model.entity.FlFileVersion;
import com.jobshop.platform.file.model.enums.FileErrors;
import com.jobshop.platform.file.model.event.data.FileEventData;
import com.jobshop.platform.file.model.event.data.FileVersionEventData;
import com.jobshop.platform.file.model.filter.FileSearchFilter;
import com.jobshop.platform.file.model.filter.FileVersionSearchFilter;
import com.jobshop.platform.file.model.generated.FileVTO;
import com.jobshop.platform.file.model.generated.UploadFileVTO;
import com.jobshop.platform.file.model.helpers.FileInfo;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.MediaTypeFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

import static com.jobshop.lib.service.context.model.enums.ServiceContextErrors.DOMAIN_NOT_FOUND;
import static com.jobshop.platform.file.core.service.utils.FileIdGeneratorServiceImpl.*;
import static com.jobshop.platform.file.model.enums.FileEvents.*;

@Service
@LogClass
@RequiredArgsConstructor
public class FileServiceImpl implements FileService {

    private final FileRepository fileRepository;
    private final FileVersionRepository fileVersionRepository;
    private final FileDomainConfigRepository domainRepository;
    private final FileIdGeneratorService fileIdGeneratorService;
    private final FileMapper fileMapper;
    private final StorageService storageService;
    private final FileDomainConfigService domainService;
    private final AbstractFileConfig fileConfig;
    private final MQClientService mqClientService;

    @Override
    @Transactional
    public UploadFileVTO uploadFile(FileInfo fileInfo, Integer domainId, AppLanguages language) {
        FlDomainConfig domain = domainRepository.selectById(domainId)
                .orElseThrow(() -> new BusinessException(DOMAIN_NOT_FOUND, domainId));

        domainService.validateFile(domain, fileInfo);

        String fidVersion = fileIdGeneratorService.generate(domainId);
        String fid = fileIdGeneratorService.extractFId(fidVersion);

        FlFile flFile = fileMapper.toFlFile(fileInfo, domain, fid, language);
        flFile.setLastVersion(1);
        flFile = fileRepository.insert(flFile);

        FlFileVersion fileVersion = fileMapper.toFlFileVersion(fileInfo, flFile, 1, fidVersion);
        fileVersion.setFile(flFile);
        fileVersion = fileVersionRepository.insert(fileVersion);

        Path locationPath = Paths.get(fileConfig.getRootBaseUrl(), flFile.getDomain().getBaseFolder());
        storageService.write(locationPath.toString(), fileVersion.getServerFileName(), fileInfo.getContent());

        FileVersionEventData eventData = fileMapper.toFileVersionEventData(fileVersion);
        mqClientService.sendMessage(UPLOAD_FILE, eventData);
        return new UploadFileVTO().fid(fid);
    }

    @Override
    public FileInfo downloadFile(String fid, AppLanguages language) {
        FlFileVersion fileVersion = resolveVersion(fid, language);

        String filePath = Paths.get(fileConfig.getRootBaseUrl(),
                fileVersion.getServerLocation(),
                fileVersion.getServerFileName()).toString();
        byte[] fileData = storageService.read(filePath);

        String detectedContentType = MediaTypeFactory.getMediaType(fileVersion.getOriginalFilename())
                .map(MediaType::toString)
                .orElse(MediaType.APPLICATION_OCTET_STREAM_VALUE);

        FileInfo fileInfo = FileInfo.builder()
                .extension(fileVersion.getFile().getExtension())
                .size(fileVersion.getSize() != null ? fileVersion.getSize() : fileData.length)
                .contentType(detectedContentType)
                .content(fileData)
                .originalFilename(fileVersion.getOriginalFilename())
                .build();

        FileVersionEventData eventData = fileMapper.toFileVersionEventData(fileVersion);
        mqClientService.sendMessage(DOWNLOAD_FILE, eventData);
        return fileInfo;
    }

    @Override
    @Transactional
    public void updateFileUsage(Integer domainId, String entityId, List<String> fids) {
        List<String> normalizedFids = fids == null
                ? List.of()
                : fids.stream().filter(Objects::nonNull).filter(s -> !s.isBlank()).toList();

        FileSearchFilter domainAndEntityFilter = FileSearchFilter.builder()
                .domainId(domainId)
                .entityId(entityId)
                .pagination(PaginationInfo.noPagination())
                .build();
        List<FlFile> existingFiles = fileRepository.selectAllByFilters(domainAndEntityFilter);

        Set<String> targetFidSet = new HashSet<>(normalizedFids);
        List<FlFile> targetFiles = normalizedFids.isEmpty()
                ? List.of()
                : fileRepository.selectAllByFilters(FileSearchFilter.builder()
                        .fids(new ArrayList<>(targetFidSet))
                        .pagination(PaginationInfo.noPagination())
                        .build());

        if (targetFiles.size() != targetFidSet.size()) {
            Set<String> foundFids = targetFiles.stream().map(FlFile::getFid).collect(Collectors.toSet());
            List<String> missingFids = targetFidSet.stream()
                    .filter(f -> !foundFids.contains(f))
                    .toList();
            throw new BusinessException(FileErrors.FIDS_NOT_FOUND, missingFids);
        }

        for (FlFile target : targetFiles) {
            if (domainId != null && !Objects.equals(domainId, target.getDomain().getDomainId())) {
                throw new BusinessException(FileErrors.INVALID_FID, target.getFid());
            }
            if (target.getEntityId() != null && !Objects.equals(entityId, target.getEntityId())) {
                throw new BusinessException(FileErrors.FILE_ALREADY_USED, target.getFid());
            }
        }

        Map<String, FlFile> existingFileMap = existingFiles.stream()
                .collect(Collectors.toMap(FlFile::getFid, Function.identity(), (a, b) -> a));
        Map<String, FlFile> targetFileMap = targetFiles.stream()
                .collect(Collectors.toMap(FlFile::getFid, Function.identity(), (a, b) -> a));

        targetFileMap.entrySet().stream()
                .filter(entry -> !existingFileMap.containsKey(entry.getKey()))
                .map(Map.Entry::getValue)
                .forEach(file -> {
                    file.setEntityId(entityId);
                    fileRepository.update(file);
                });

        existingFileMap.entrySet().stream()
                .filter(entry -> !targetFileMap.containsKey(entry.getKey()))
                .map(Map.Entry::getValue)
                .forEach(file -> {
                    file.setEntityId(null);
                    fileRepository.update(file);
                });
    }

    @Override
    public FileVTO getFileByFID(String fid) {
        FlFileVersion version = resolveVersion(fid, null);
        return fileMapper.toFileVTO(version);
    }

    @Override
    @Transactional
    public void cleanUpOrphanFiles() {
        int intervalMinutes = fileConfig.getFileCleanupSchedulerIntervalInMin() != null
                ? fileConfig.getFileCleanupSchedulerIntervalInMin()
                : 15;
        LocalDateTime threshold = LocalDateTime.now().minusMinutes(intervalMinutes);

        FileSearchFilter nullEntityFilter = FileSearchFilter.builder()
                .isEntityIdIsNull(true)
                .createdBefore(threshold)
                .pagination(PaginationInfo.noPagination())
                .build();

        List<FlFile> orphanFiles = fileRepository.selectAllByFilters(nullEntityFilter);
        if (orphanFiles.isEmpty()) {
            return;
        }

        List<Long> orphanIds = orphanFiles.stream().map(FlFile::getId).toList();
        List<FlFileVersion> versions = fileVersionRepository.selectAllByFilters(FileVersionSearchFilter.builder()
                .fileIds(orphanIds)
                .pagination(PaginationInfo.noPagination())
                .build());

        for (FlFileVersion version : versions) {
            storageService.delete(resolveStoragePath(version));
        }
        fileVersionRepository.deleteAll(versions);
        fileRepository.deleteAll(orphanFiles);

        orphanFiles.stream()
                .map(fileMapper::toFileEventData)
                .forEach(event -> mqClientService.sendMessage(ORPHAN_DELETE_FILE, event));
    }

    @Override
    @Transactional
    public void deleteByFid(String fid) {
        if (fid == null) {
            throw new BusinessException(FileErrors.INVALID_FID, "null");
        }
        if (fid.matches(FILE_VER_FID_REGEX)) {
            List<FlFileVersion> matched = fileVersionRepository.selectAllByFilters(FileVersionSearchFilter.builder()
                    .fidVersions(List.of(fid))
                    .pagination(PaginationInfo.builder().pageSize(1).build())
                    .build());
            if (matched.size() != 1) {
                throw new BusinessException(FileErrors.FILE_VERSION_NOT_FOUND, fid);
            }

            FlFileVersion targetVersion = matched.get(0);
            FlFile parentFile = targetVersion.getFile();
            storageService.delete(resolveStoragePath(targetVersion));
            fileVersionRepository.delete(targetVersion.getId());

            List<FlFileVersion> remaining = fileVersionRepository.selectAllByFilters(FileVersionSearchFilter.builder()
                    .fileIds(List.of(parentFile.getId()))
                    .sorting(new SortingInfo<>(FileVersionSearchFilter.OrderByAttributes.VERSION, OrderDirections.DESC))
                    .pagination(PaginationInfo.noPagination())
                    .build());

            if (remaining.isEmpty()) {
                fileRepository.deleteById(parentFile.getId());
            } else {
                Integer maxVersion = remaining.get(0).getVersion();
                if (!Objects.equals(parentFile.getLastVersion(), maxVersion)) {
                    parentFile.setLastVersion(maxVersion);
                    fileRepository.update(parentFile);
                }
            }

            FileEventData eventData = fileMapper.toFileEventData(parentFile);
            mqClientService.sendMessage(DELETE_FILE, eventData);
        } else if (fid.matches(FILE_FID_REGEX)) {
            FlFile file = fileRepository.selectByFId(fid)
                    .orElseThrow(() -> new BusinessException(FileErrors.FILE_NOT_FOUND, fid));
            List<FlFileVersion> versions = fileVersionRepository.selectAllByFilters(FileVersionSearchFilter.builder()
                    .fileIds(List.of(file.getId()))
                    .pagination(PaginationInfo.noPagination())
                    .build());

            for (FlFileVersion version : versions) {
                storageService.delete(resolveStoragePath(version));
            }
            fileVersionRepository.deleteAll(versions);
            fileRepository.deleteById(file.getId());

            FileEventData eventData = fileMapper.toFileEventData(file);
            mqClientService.sendMessage(DELETE_FILE, eventData);
        } else {
            throw new BusinessException(FileErrors.INVALID_FID, fid);
        }
    }

    @Override
    @Transactional
    public void deleteAllByFids(List<String> fids) {
        if (fids == null || fids.isEmpty()) {
            return;
        }
        Set<String> fidSet = fids.stream()
                .filter(Objects::nonNull)
                .collect(Collectors.toSet());

        Set<String> versionFids = fidSet.stream()
                .filter(fid -> fid.matches(FILE_VER_FID_REGEX))
                .collect(Collectors.toSet());
        Set<String> fileFids = fidSet.stream()
                .filter(fid -> fid.matches(FILE_FID_REGEX))
                .collect(Collectors.toSet());

        if (versionFids.size() + fileFids.size() != fidSet.size()) {
            List<String> invalid = fidSet.stream()
                    .filter(fid -> !fid.matches(FILE_FID_REGEX) && !fid.matches(FILE_VER_FID_REGEX))
                    .toList();
            throw new BusinessException(FileErrors.INVALID_FID, invalid);
        }

        Set<FlFileVersion> allVersions = new HashSet<>();
        if (!versionFids.isEmpty()) {
            List<FlFileVersion> fileVersions = fileVersionRepository.selectAllByFilters(FileVersionSearchFilter.builder()
                    .fidVersions(new ArrayList<>(versionFids))
                    .pagination(PaginationInfo.noPagination())
                    .build());
            if (fileVersions.size() != versionFids.size()) {
                Set<String> found = fileVersions.stream().map(FlFileVersion::getFidVersion).collect(Collectors.toSet());
                List<String> missing = versionFids.stream().filter(f -> !found.contains(f)).toList();
                throw new BusinessException(FileErrors.FIDS_NOT_FOUND, missing);
            }
            allVersions.addAll(fileVersions);
        }

        List<FlFile> files = new ArrayList<>();
        if (!fileFids.isEmpty()) {
            files = fileRepository.selectAllByFilters(FileSearchFilter.builder()
                    .fids(new ArrayList<>(fileFids))
                    .pagination(PaginationInfo.noPagination())
                    .build());
            if (files.size() != fileFids.size()) {
                Set<String> found = files.stream().map(FlFile::getFid).collect(Collectors.toSet());
                List<String> missing = fileFids.stream().filter(f -> !found.contains(f)).toList();
                throw new BusinessException(FileErrors.FIDS_NOT_FOUND, missing);
            }
            List<Long> fileIds = files.stream().map(FlFile::getId).toList();
            List<FlFileVersion> fileSpecificVersions = fileVersionRepository.selectAllByFilters(
                    FileVersionSearchFilter.builder()
                            .fileIds(fileIds)
                            .pagination(PaginationInfo.noPagination())
                            .build());
            allVersions.addAll(fileSpecificVersions);
        }

        if (!allVersions.isEmpty()) {
            for (FlFileVersion version : allVersions) {
                storageService.delete(resolveStoragePath(version));
            }
            fileVersionRepository.deleteAll(new ArrayList<>(allVersions));
        }

        if (!files.isEmpty()) {
            fileRepository.deleteAll(files);
            files.stream()
                    .map(fileMapper::toFileEventData)
                    .forEach(event -> mqClientService.sendMessage(DELETE_FILE, event));
        }
    }

    private FlFileVersion resolveVersion(String fid, AppLanguages requestedLanguage) {
        if (fid == null) {
            throw new BusinessException(FileErrors.INVALID_FID, "null");
        }
        String versionFid;
        if (fid.matches(FILE_FID_REGEX)) {
            FlFile file = fileRepository.selectByFId(fid)
                    .orElseThrow(() -> new BusinessException(FileErrors.FILE_NOT_FOUND, fid));
            if (requestedLanguage != null && file.getLanguage() != null
                    && !requestedLanguage.equals(file.getLanguage())) {
                throw new BusinessException(FileErrors.FILE_VERSION_NOT_FOUND, fid);
            }
            int lastVer = file.getLastVersion() != null ? file.getLastVersion() : 1;
            versionFid = fid + String.format("%03d", lastVer);
        } else if (fid.matches(FILE_VER_FID_REGEX)) {
            versionFid = fid;
        } else {
            throw new BusinessException(FileErrors.INVALID_FID, fid);
        }

        List<FlFileVersion> versions = fileVersionRepository.selectAllByFilters(FileVersionSearchFilter.builder()
                .fidVersions(List.of(versionFid))
                .pagination(PaginationInfo.builder().pageSize(1).build())
                .build());
        if (versions.size() != 1) {
            throw new BusinessException(FileErrors.FILE_VERSION_NOT_FOUND, versionFid);
        }
        FlFileVersion version = versions.get(0);
        if (requestedLanguage != null && version.getFile().getLanguage() != null
                && !requestedLanguage.equals(version.getFile().getLanguage())) {
            throw new BusinessException(FileErrors.FILE_VERSION_NOT_FOUND, versionFid);
        }
        return version;
    }

    private String resolveStoragePath(FlFileVersion version) {
        return Paths.get(fileConfig.getRootBaseUrl(),
                version.getServerLocation(),
                version.getServerFileName()).toString();
    }
}
