package com.jobshop.platform.jobseeker.core.service;

import com.jobshop.lib.common.model.exception.BusinessException;
import com.jobshop.lib.logger.annotation.LogClass;
import com.jobshop.lib.user.adapter.api.service.SyncedUserAdapterService;
import com.jobshop.platform.file.proxy.service.FileMgtProxyService;
import com.jobshop.platform.jobseeker.api.repository.JobSeekerProfileRepository;
import com.jobshop.platform.jobseeker.api.repository.JobSeekerRepository;
import com.jobshop.platform.jobseeker.api.service.JobSeekerProfileService;
import com.jobshop.platform.jobseeker.core.mapper.JobSeekerMapper;
import com.jobshop.platform.jobseeker.model.entity.JobSeeker;
import com.jobshop.platform.jobseeker.model.entity.JobSeekerProfile;
import com.jobshop.platform.jobseeker.model.enums.JobSeekerErrors;
import com.jobshop.platform.jobseeker.model.generated.JobSeekerProfileVTO;
import com.jobshop.platform.jobseeker.model.generated.UpdateJobSeekerProfileRequest;
import com.jobshop.platform.jobseeker.model.generated.UpdatePictureRequest;
import com.jobshop.platform.user.api.service.UserAccountService;
import com.jobshop.platform.user.model.entity.User;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@LogClass
@RequiredArgsConstructor
public class JobSeekerProfileServiceImpl implements JobSeekerProfileService {

    private final JobSeekerRepository jobSeekerRepository;
    private final JobSeekerProfileRepository profileRepository;
    private final UserAccountService userAccountService;
    private final SyncedUserAdapterService syncedUserAdapterService;
    private final ObjectProvider<FileMgtProxyService> fileProxyProvider;
    private final JobSeekerMapper mapper;

    @Override
    @Transactional
    public JobSeekerProfileVTO getMyProfile() {
        JobSeeker seeker = getOrCreateCurrentJobSeeker();
        JobSeekerProfile profile = getOrCreateProfile(seeker);
        User user = userAccountService.getUserValidated(seeker.getUserId());
        return mapper.toProfileVTO(seeker, profile, user);
    }

    @Override
    @Transactional
    public JobSeekerProfileVTO updateMyProfile(UpdateJobSeekerProfileRequest request) {
        JobSeeker seeker = getOrCreateCurrentJobSeeker();
        JobSeekerProfile profile = getOrCreateProfile(seeker);

        if (request.getEducation() != null) {
            seeker.setEducation(trimToNull(request.getEducation()));
        }
        if (request.getEmploymentState() != null) {
            seeker.setEmploymentState(trimToNull(request.getEmploymentState()));
        }
        if (request.getExperience() != null) {
            seeker.setExperience(trimToNull(request.getExperience()));
        }
        if (request.getDescription() != null) {
            seeker.setDescription(trimToNull(request.getDescription()));
        }
        if (request.getBirthDate() != null) {
            seeker.setBirthDate(request.getBirthDate());
        }
        seeker = jobSeekerRepository.update(seeker);

        if (request.getHeadline() != null) {
            profile.setHeadline(trimToNull(request.getHeadline()));
        }
        if (request.getSummary() != null) {
            profile.setSummary(trimToNull(request.getSummary()));
        }
        if (request.getLinkedinUrl() != null) {
            profile.setLinkedinUrl(trimToNull(request.getLinkedinUrl()));
        }
        if (request.getGithubUrl() != null) {
            profile.setGithubUrl(trimToNull(request.getGithubUrl()));
        }
        if (request.getPortfolioUrl() != null) {
            profile.setPortfolioUrl(trimToNull(request.getPortfolioUrl()));
        }
        profile = profileRepository.update(profile);

        User updatedUser = userAccountService.updateUserAccount(
                seeker.getUserId(),
                request.getUserName(),
                request.getAddress(),
                null,
                request.getContacts()
        );
        return mapper.toProfileVTO(seeker, profile, updatedUser);
    }

    @Override
    @Transactional
    public JobSeekerProfileVTO updateMyPicture(UpdatePictureRequest request) {
        JobSeeker seeker = getOrCreateCurrentJobSeeker();
        JobSeekerProfile profile = getOrCreateProfile(seeker);
        User updatedUser = userAccountService.updateUserAccount(
                seeker.getUserId(),
                null,
                null,
                request.getPicture(),
                null
        );
        String picture = request.getPicture() != null ? request.getPicture().trim() : null;
        FileMgtProxyService fileProxy = fileProxyProvider.getIfAvailable();
        if (fileProxy != null && picture != null && picture.matches("\\d{15}(\\d{3})?")) {
            String baseFid = picture.length() == 18 ? picture.substring(0, 15) : picture;
            fileProxy.updateFileUsage(2101, "USER_" + seeker.getUserId(), List.of(baseFid));
        }
        return mapper.toProfileVTO(seeker, profile, updatedUser);
    }

    @Override
    @Transactional(readOnly = true)
    public JobSeekerProfileVTO getProfileById(Long jobSeekerId) {
        JobSeeker seeker = getJobSeekerValidated(jobSeekerId);
        JobSeekerProfile profile = profileRepository.selectByJobSeekerId(seeker.getId()).orElse(new JobSeekerProfile());
        User user = userAccountService.getUserValidated(seeker.getUserId());
        return mapper.toProfileVTO(seeker, profile, user);
    }

    @Override
    @Transactional(readOnly = true)
    public JobSeeker getJobSeekerValidated(Long jobSeekerId) {
        if (jobSeekerId == null) {
            throw new BusinessException(JobSeekerErrors.JOB_SEEKER_NOT_FOUND, "null");
        }
        return jobSeekerRepository.selectById(jobSeekerId)
                .orElseThrow(() -> new BusinessException(JobSeekerErrors.JOB_SEEKER_NOT_FOUND, jobSeekerId));
    }

    @Override
    @Transactional
    public JobSeeker getOrCreateCurrentJobSeeker() {
        Long userId = syncedUserAdapterService.getCurrentUserId();
        User user = userAccountService.getUserValidated(userId);
        return jobSeekerRepository.selectByUserId(user.getId())
                .orElseGet(() -> {
                    JobSeeker created = jobSeekerRepository.insert(JobSeeker.builder()
                            .userId(user.getId())
                            .build());
                    profileRepository.insert(JobSeekerProfile.builder()
                            .jobSeeker(created)
                            .build());
                    return created;
                });
    }

    private JobSeekerProfile getOrCreateProfile(JobSeeker seeker) {
        return profileRepository.selectByJobSeekerId(seeker.getId())
                .orElseGet(() -> profileRepository.insert(JobSeekerProfile.builder()
                        .jobSeeker(seeker)
                        .build()));
    }

    private String trimToNull(String value) {
        String trimmed = value == null ? null : value.trim();
        return (trimmed == null || trimmed.isEmpty()) ? null : trimmed;
    }
}
