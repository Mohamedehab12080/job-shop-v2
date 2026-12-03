package com.jobshop.platform.file.core.mapper;

import com.jobshop.lib.common.model.enums.AppLanguages;
import com.jobshop.lib.common.model.event.data.TitleEventData;
import com.jobshop.lib.common.model.exception.BusinessException;
import com.jobshop.lib.common.model.generated.LookupVTO;
import com.jobshop.lib.service.context.model.entity.SCDomain;
import com.jobshop.lib.sql.db.adapter.model.entity.Title;
import com.jobshop.lib.user.adapter.model.entity.CreationAudit;
import com.jobshop.lib.user.adapter.model.entity.ModificationAudit;
import com.jobshop.lib.user.adapter.model.event.data.CreationEventData;
import com.jobshop.lib.user.adapter.model.event.data.ModificationEventData;
import com.jobshop.platform.file.core.service.utils.StorageServiceImpl;
import com.jobshop.platform.file.model.entity.FlDomainConfig;
import com.jobshop.platform.file.model.entity.FlFile;
import com.jobshop.platform.file.model.entity.FlFileVersion;
import com.jobshop.platform.file.model.enums.FileErrors;
import com.jobshop.platform.file.model.event.data.DomainEventData;
import com.jobshop.platform.file.model.event.data.FileEventData;
import com.jobshop.platform.file.model.event.data.FileVersionEventData;
import com.jobshop.platform.file.model.generated.FileVTO;
import com.jobshop.platform.file.model.helpers.FileInfo;
import org.mapstruct.InjectionStrategy;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;

@Mapper(
        componentModel = "spring",
        injectionStrategy = InjectionStrategy.CONSTRUCTOR,
        unmappedTargetPolicy = ReportingPolicy.IGNORE
)
public abstract class FileMapper {

    public abstract TitleEventData toTitleEventData(Title title);

    public TitleEventData toDomainTitleEventData(SCDomain domain) {
        if (domain == null) {
            return null;
        }
        return TitleEventData.builder()
                .titleEn(domain.getTitleEn())
                .titleAr(domain.getTitleAr())
                .build();
    }

    public abstract CreationEventData toCreationEventData(CreationAudit creation);

    public abstract ModificationEventData toModificationEventData(ModificationAudit modification);

    public OffsetDateTime map(LocalDateTime value) {
        return value != null ? value.atOffset(ZoneOffset.UTC) : null;
    }

    @Mapping(target = "id", expression = "java(config != null && config.getDomainId() != null ? config.getDomainId().longValue() : null)")
    @Mapping(target = "titleEn", source = "domain.titleEn")
    @Mapping(target = "titleAr", source = "domain.titleAr")
    public abstract LookupVTO toLookupVTO(FlDomainConfig config);

    @Mapping(target = "domain", source = "file.domain")
    @Mapping(target = "extension", source = "file.extension")
    @Mapping(target = "lastVersion", source = "version")
    @Mapping(target = "fid", source = "fidVersion")
    @Mapping(target = "createdOn", source = "creation.createdOn")
    @Mapping(target = "createdById", source = "creation.createdBy.id")
    public abstract FileVTO toFileVTO(FlFileVersion version);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "extension", source = "fileInfo.extension")
    @Mapping(target = "domain", source = "domain")
    @Mapping(target = "fid", source = "fid")
    @Mapping(target = "entityId", ignore = true)
    @Mapping(target = "language", source = "language")
    @Mapping(target = "lastVersion", constant = "1")
    @Mapping(target = "creation", ignore = true)
    @Mapping(target = "lastModification", ignore = true)
    public abstract FlFile toFlFile(FileInfo fileInfo, FlDomainConfig domain, String fid, AppLanguages language);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "file", source = "flFile")
    @Mapping(target = "version", source = "version")
    @Mapping(target = "size", source = "fileInfo.size")
    @Mapping(target = "originalFilename", source = "fileInfo.originalFilename")
    @Mapping(target = "fidVersion", source = "fidVersion")
    @Mapping(target = "serverLocation", expression = "java(generateServerLocation(flFile))")
    @Mapping(target = "serverFileName", expression = "java(generateServerFileName(flFile, fileInfo, fidVersion))")
    @Mapping(target = "creation", ignore = true)
    public abstract FlFileVersion toFlFileVersion(FileInfo fileInfo, FlFile flFile, Integer version, String fidVersion);

    @Mapping(target = "title", expression = "java(toDomainTitleEventData(config != null ? config.getDomain() : null))")
    public abstract DomainEventData toDomainEventData(FlDomainConfig config);

    @Mapping(target = "domain", source = "file.domain")
    public abstract FileEventData toFileEventData(FlFile file);

    @Mapping(target = "file", source = "fileVersion.file")
    public abstract FileVersionEventData toFileVersionEventData(FlFileVersion fileVersion);

    public String generateServerLocation(FlFile file) {
        return Paths.get(file.getDomain().getBaseFolder()).toString();
    }

    public String generateServerFileName(FlFile file, FileInfo fileInfo, String fidVersion) {
        String ext = (fileInfo != null && fileInfo.getExtension() != null && !fileInfo.getExtension().isBlank())
                ? fileInfo.getExtension()
                : file.getExtension();
        return file.getDomain().getLabel() + "-" + fidVersion + "." + ext;
    }

    public FileInfo toFileInfo(MultipartFile multipartFile) {
        if (multipartFile == null) {
            throw new BusinessException(FileErrors.FILE_UPLOAD_FAILED, "File cannot be null");
        }
        if (multipartFile.isEmpty()) {
            throw new BusinessException(FileErrors.FILE_UPLOAD_FAILED, "File cannot be empty");
        }

        String sanitizedFilename = StorageServiceImpl.sanitizeFilename(multipartFile.getOriginalFilename());
        if (sanitizedFilename.isEmpty()) {
            throw new BusinessException(FileErrors.FILE_UPLOAD_FAILED, "Filename cannot be null or empty");
        }

        String extension = StorageServiceImpl.extractExtension(sanitizedFilename);
        byte[] content;
        try {
            content = multipartFile.getBytes();
        } catch (IOException e) {
            throw new BusinessException(e, FileErrors.FILE_UPLOAD_FAILED, "Failed to read file content");
        }

        return FileInfo.builder()
                .originalFilename(sanitizedFilename)
                .extension(extension)
                .size(multipartFile.getSize())
                .contentType(multipartFile.getContentType())
                .content(content)
                .build();
    }
}
