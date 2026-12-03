package com.jobshop.platform.jobseeker.core.service;

import com.jobshop.lib.common.model.exception.BusinessException;
import com.jobshop.lib.logger.annotation.LogClass;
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
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Base64;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

@Service
@LogClass
@RequiredArgsConstructor
public class JobSeekerCvServiceImpl implements JobSeekerCvService {

    private final JobSeekerProfileService profileService;
    private final JobSeekerCvRepository cvRepository;
    private final JobSeekerMapper mapper;

    @Override
    @Transactional
    public JobSeekerCvVTO uploadMyCv(UploadCvRequest request) {
        JobSeeker current = profileService.getOrCreateCurrentJobSeeker();
        byte[] decoded = decodeBase64Payload(request.getContentBase64());
        JobSeekerCv saved = cvRepository.insert(JobSeekerCv.builder()
                .jobSeeker(current)
                .fileName(request.getFileName().trim())
                .contentType(request.getContentType().trim())
                .fileSize((long) decoded.length)
                .fileData(decoded)
                .build());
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
            throw new BusinessException(JobSeekerErrors.CV_INVALID_INPUT, "contentBase64 must not be blank");
        }
        try {
            byte[] decoded = Base64.getDecoder().decode(base64.trim());
            if (decoded.length == 0) {
                throw new BusinessException(JobSeekerErrors.CV_INVALID_INPUT, "decoded file content is empty");
            }
            return decoded;
        } catch (IllegalArgumentException ex) {
            throw new BusinessException(ex, JobSeekerErrors.CV_INVALID_INPUT, "malformed base64 encoding");
        }
    }
}
