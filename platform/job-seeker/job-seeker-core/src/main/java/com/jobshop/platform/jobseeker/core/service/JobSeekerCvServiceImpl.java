package com.jobshop.platform.jobseeker.core.service;

import com.jobshop.lib.common.model.enums.AppLanguages;
import com.jobshop.lib.common.model.exception.BusinessException;
import com.jobshop.lib.logger.annotation.LogClass;
import com.jobshop.platform.file.model.generated.FileVTO;
import com.jobshop.platform.file.model.generated.UploadFileVTO;
import com.jobshop.platform.file.model.helpers.FileInfo;
import com.jobshop.platform.file.proxy.service.FileMgtProxyService;
import com.jobshop.platform.jobseeker.api.repository.JobSeekerCvRepository;
import com.jobshop.platform.jobseeker.api.service.JobSeekerCvService;
import com.jobshop.platform.jobseeker.api.service.JobSeekerProfileService;
import com.jobshop.platform.jobseeker.core.mapper.JobSeekerMapper;
import com.jobshop.platform.jobseeker.model.entity.JobSeeker;
import com.jobshop.platform.jobseeker.model.entity.JobSeekerCv;
import com.jobshop.platform.jobseeker.model.enums.JobSeekerErrors;
import com.jobshop.platform.jobseeker.model.generated.JobSeekerCvVTO;
import com.jobshop.platform.jobseeker.model.generated.JobSeekerStatusVTO;
import com.jobshop.platform.jobseeker.model.generated.UploadCvRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Base64;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Optional;

@Service
@LogClass
@RequiredArgsConstructor
public class JobSeekerCvServiceImpl implements JobSeekerCvService {

    private static final int JOB_SEEKER_CV_DOMAIN_ID = 2403;

    private final JobSeekerProfileService profileService;
    private final JobSeekerCvRepository cvRepository;
    private final ObjectProvider<FileMgtProxyService> fileProxyProvider;
    private final JobSeekerMapper mapper;

    @Override
    @Transactional
    public JobSeekerCvVTO uploadMyCv(UploadCvRequest request) {
        JobSeeker current = profileService.getOrCreateCurrentJobSeeker();
        FileMgtProxyService fileProxy = fileProxyProvider.getIfAvailable();
        if (fileProxy == null) {
            throw new IllegalStateException("FileMgtProxyService is required for CV file storage");
        }

        String sanitizedFileName = request.getFileName().trim();
        String contentType = request.getContentType().trim();
        String resolvedFid;
        long resolvedSize;

        if (request.getFid() != null && !request.getFid().isBlank()) {
            resolvedFid = normalizeBaseFid(request.getFid().trim());
            FileVTO meta = fileProxy.getFileByFID(request.getFid().trim());
            resolvedSize = meta != null && meta.getSize() != null ? meta.getSize() : 0L;
        } else {
            byte[] decoded = decodeBase64Payload(request.getContentBase64());
            resolvedSize = decoded.length;
            FileInfo fileInfo = FileInfo.builder()
                    .originalFilename(sanitizedFileName)
                    .extension(resolveExtension(sanitizedFileName, contentType))
                    .size(resolvedSize)
                    .contentType(contentType)
                    .content(decoded)
                    .build();
            UploadFileVTO uploaded = fileProxy.uploadFile(JOB_SEEKER_CV_DOMAIN_ID, fileInfo, AppLanguages.EN);
            resolvedFid = uploaded.getFid();
        }

        JobSeekerCv saved = cvRepository.insert(JobSeekerCv.builder()
                .jobSeeker(current)
                .fileName(sanitizedFileName)
                .contentType(contentType)
                .fileSize(resolvedSize)
                .fileFid(resolvedFid)
                .build());

        fileProxy.updateFileUsage(JOB_SEEKER_CV_DOMAIN_ID, "JOB_SEEKER_CV_" + saved.getId(), List.of(resolvedFid));
        return mapper.toCvVTO(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public List<JobSeekerCvVTO> getJobSeekerCvs(Long jobSeekerId) {
        JobSeeker seeker = profileService.getJobSeekerValidated(jobSeekerId);
        return cvRepository.selectActiveByJobSeekerId(seeker.getId()).stream()
                .map(mapper::toCvVTO)
                .toList();
    }

    @Override
    @Transactional
    public JobSeekerStatusVTO deleteMyCv(Long cvId) {
        JobSeeker current = profileService.getOrCreateCurrentJobSeeker();
        JobSeekerCv cv = cvRepository.selectById(cvId)
                .orElseThrow(() -> new BusinessException(JobSeekerErrors.CV_NOT_FOUND, cvId));
        if (!cv.getJobSeeker().getId().equals(current.getId())) {
            throw new BusinessException(JobSeekerErrors.SEEKER_OWNERSHIP_DENIED);
        }
        cv.getSoftDeletion().setIsDeleted(true);
        cvRepository.update(cv);

        FileMgtProxyService fileProxy = fileProxyProvider.getIfAvailable();
        if (fileProxy != null && cv.getFileFid() != null && !cv.getFileFid().isBlank()) {
            fileProxy.deleteAllByFids(List.of(normalizeBaseFid(cv.getFileFid())));
        }
        return JobSeekerStatusVTO.builder().status(true).message("CV deleted successfully").build();
    }

    @Override
    @Transactional(readOnly = true)
    public JobSeekerCv getCvValidatedForSeeker(Long jobSeekerId, Long cvId) {
        JobSeekerCv cv = cvRepository.selectById(cvId)
                .filter(existing -> existing.getSoftDeletion() == null
                        || !Boolean.TRUE.equals(existing.getSoftDeletion().getIsDeleted()))
                .orElseThrow(() -> new BusinessException(JobSeekerErrors.CV_NOT_FOUND, cvId));
        if (!cv.getJobSeeker().getId().equals(jobSeekerId)) {
            throw new BusinessException(JobSeekerErrors.SEEKER_OWNERSHIP_DENIED);
        }
        return cv;
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<JobSeekerCv> getLatestCv(Long jobSeekerId) {
        return cvRepository.selectActiveByJobSeekerId(jobSeekerId).stream()
                .max(Comparator.comparing(JobSeekerCv::getId));
    }

    private byte[] decodeBase64Payload(String base64) {
        if (base64 == null || base64.isBlank()) {
            throw new BusinessException(JobSeekerErrors.CV_INVALID_INPUT, "Either fid or contentBase64 must be provided");
        }
        try {
            byte[] decoded = Base64.getDecoder().decode(base64.trim());
            if (decoded.length == 0) {
                throw new BusinessException(JobSeekerErrors.CV_INVALID_INPUT, "decoded file content is empty");
            }
            return decoded;
        } catch (IllegalArgumentException ex) {
            throw new BusinessException(ex, JobSeekerErrors.CV_INVALID_INPUT, "contentBase64 is not valid Base64");
        }
    }

    private static String normalizeBaseFid(String fid) {
        return fid.length() == 18 ? fid.substring(0, 15) : fid;
    }

    private static String resolveExtension(String fileName, String contentType) {
        int dot = fileName.lastIndexOf('.');
        if (dot >= 0 && dot < fileName.length() - 1) {
            return fileName.substring(dot + 1).toLowerCase(Locale.ROOT);
        }
        if ("application/pdf".equalsIgnoreCase(contentType)) {
            return "pdf";
        }
        if ("application/msword".equalsIgnoreCase(contentType)) {
            return "doc";
        }
        if ("application/vnd.openxmlformats-officedocument.wordprocessingml.document".equalsIgnoreCase(contentType)) {
            return "docx";
        }
        return "";
    }
}
