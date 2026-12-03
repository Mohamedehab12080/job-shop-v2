package com.jobshop.platform.application.core.service;

import com.jobshop.lib.common.model.exception.BusinessException;
import com.jobshop.lib.logger.annotation.LogClass;
import com.jobshop.lib.mq.api.service.MQClientService;
import com.jobshop.lib.user.adapter.api.service.SyncedUserAdapterService;
import com.jobshop.platform.application.api.repository.ApplicationCvRepository;
import com.jobshop.platform.application.api.repository.ApplicationQualificationRepository;
import com.jobshop.platform.application.api.repository.ApplicationRepository;
import com.jobshop.platform.application.api.repository.ApplicationSkillRepository;
import com.jobshop.platform.application.api.service.ApplicationService;
import com.jobshop.platform.application.core.config.ApplicationProperties;
import com.jobshop.platform.application.core.mapper.ApplicationMapper;
import com.jobshop.platform.application.model.entity.Application;
import com.jobshop.platform.application.model.entity.ApplicationCv;
import com.jobshop.platform.application.model.entity.ApplicationQualification;
import com.jobshop.platform.application.model.entity.ApplicationSkill;
import com.jobshop.platform.application.model.enums.ApplicationErrors;
import com.jobshop.platform.application.model.enums.ApplicationEvents;
import com.jobshop.platform.application.model.enums.ApplicationStatus;
import com.jobshop.platform.application.model.event.data.ApplicationDecidedEventData;
import com.jobshop.platform.application.model.event.data.ApplicationSubmittedEventData;
import com.jobshop.platform.application.model.generated.ApplicationEligibilityVTO;
import com.jobshop.platform.application.model.generated.ApplicationPageVTO;
import com.jobshop.platform.application.model.generated.ApplicationQualificationVTO;
import com.jobshop.platform.application.model.generated.ApplicationSkillVTO;
import com.jobshop.platform.application.model.generated.ApplicationStatusVTO;
import com.jobshop.platform.application.model.generated.ApplicationVTO;
import com.jobshop.platform.application.model.generated.ApplyRequest;
import com.jobshop.platform.company.api.service.CompanyService;
import com.jobshop.platform.company.api.service.EmployerService;
import com.jobshop.platform.company.model.entity.CompanyAdmin;
import com.jobshop.platform.company.model.entity.Employer;
import com.jobshop.platform.file.model.generated.UploadFileVTO;
import com.jobshop.platform.file.model.helpers.FileInfo;
import com.jobshop.platform.file.proxy.service.FileMgtProxyService;
import com.jobshop.platform.jobseeker.api.service.JobSeekerCvService;
import com.jobshop.platform.jobseeker.api.service.JobSeekerInventoryService;
import com.jobshop.platform.jobseeker.api.service.JobSeekerProfileService;
import com.jobshop.platform.jobseeker.model.entity.JobSeeker;
import com.jobshop.platform.jobseeker.model.entity.JobSeekerCv;
import com.jobshop.platform.jobseeker.model.generated.JobSeekerInventoryVTO;
import com.jobshop.platform.jobseeker.model.generated.JobSeekerQualificationVTO;
import com.jobshop.platform.jobseeker.model.generated.JobSeekerSkillVTO;
import com.jobshop.platform.matching.api.service.MatchingService;
import com.jobshop.platform.matching.model.dto.MatchEvaluation;
import com.jobshop.platform.post.api.service.PostService;
import com.jobshop.platform.post.model.entity.Post;
import com.jobshop.platform.post.model.entity.PostQualification;
import com.jobshop.platform.post.model.entity.PostSkill;
import com.jobshop.platform.post.model.generated.PostVTO;
import com.jobshop.platform.user.api.service.UserAccountService;
import com.jobshop.platform.user.model.entity.User;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

@Slf4j
@Service
@LogClass
@RequiredArgsConstructor
public class ApplicationServiceImpl implements ApplicationService {

    private final ApplicationProperties properties;
    private final ApplicationRepository applicationRepository;
    private final ApplicationSkillRepository applicationSkillRepository;
    private final ApplicationQualificationRepository applicationQualificationRepository;
    private final ApplicationCvRepository applicationCvRepository;
    private final MatchingService matchingService;
    private final PostService postService;
    private final JobSeekerProfileService jobSeekerProfileService;
    private final JobSeekerInventoryService jobSeekerInventoryService;
    private final JobSeekerCvService jobSeekerCvService;
    private final EmployerService employerService;
    private final CompanyService companyService;
    private final UserAccountService userAccountService;
    private final SyncedUserAdapterService syncedUserAdapterService;
    private final ObjectProvider<MQClientService> mqClientServiceProvider;
    private final ObjectProvider<FileMgtProxyService> fileProxyProvider;
    private final ApplicationMapper mapper;

    @Override
    @Transactional(readOnly = true)
    public ApplicationEligibilityVTO checkApplicationEligibility(Long postId) {
        JobSeeker seeker = jobSeekerProfileService.getOrCreateCurrentJobSeeker();
        MatchEvaluation evaluation = matchingService.evaluateMatchForCurrentSeeker(
                postId,
                properties.getMinMatchRatio()
        );
        boolean alreadyApplied = applicationRepository.existsActiveByJobSeekerIdAndPostId(seeker.getId(), postId);

        return ApplicationEligibilityVTO.builder()
                .postId(postId)
                .jobSeekerId(seeker.getId())
                .alreadyApplied(alreadyApplied)
                .eligible(evaluation.isEligible())
                .requiredMinRatio(properties.getMinMatchRatio())
                .matchRatio(evaluation.getMatchRatio())
                .matchPercentage(evaluation.getMatchPercentage())
                .matchedSkills(safeList(evaluation.getMatchedSkills()))
                .remainedSkills(safeList(evaluation.getRemainedSkills()))
                .matchedQualifications(safeList(evaluation.getMatchedQualifications()))
                .remainedQualifications(safeList(evaluation.getRemainedQualifications()))
                .build();
    }

    @Override
    @Transactional
    public ApplicationVTO submitApplication(Long postId, ApplyRequest request) {
        JobSeeker seeker = jobSeekerProfileService.getOrCreateCurrentJobSeeker();

        if (applicationRepository.existsActiveByJobSeekerIdAndPostId(seeker.getId(), postId)
                || applicationRepository.selectByJobSeekerIdAndPostId(seeker.getId(), postId).isPresent()) {
            throw new BusinessException(ApplicationErrors.DUPLICATE_APPLICATION, postId);
        }

        double minRatio = properties.getMinMatchRatio();
        MatchEvaluation eval = matchingService.evaluateMatchForCurrentSeeker(postId, minRatio);
        if (!eval.isEligible()) {
            int requiredPct = (int) Math.round(minRatio * 100.0d);
            throw new BusinessException(
                    ApplicationErrors.ELIGIBILITY_THRESHOLD_NOT_MET,
                    eval.getMatchPercentage(),
                    requiredPct,
                    postId
            );
        }

        Post post = postService.getPostValidated(postId);
        JobSeekerInventoryVTO inventory = jobSeekerInventoryService.getSkillsAndQualifications(seeker.getId());
        Set<String> seekerSkills = extractNormalizedSkills(inventory);
        Set<String> seekerQuals = extractNormalizedQualifications(inventory);

        String experience = request != null && request.getExperience() != null && !request.getExperience().isBlank()
                ? request.getExperience().trim()
                : seeker.getExperience();

        Application saved = applicationRepository.insert(Application.builder()
                .jobSeekerId(seeker.getId())
                .postId(postId)
                .status(ApplicationStatus.PENDING)
                .experience(experience)
                .matchRatio(eval.getMatchRatio())
                .matchPercentage(eval.getMatchPercentage())
                .remainedSkillsSummary(joinTruncated(eval.getRemainedSkills()))
                .remainedQualificationsSummary(joinTruncated(eval.getRemainedQualifications()))
                .build());

        List<ApplicationSkill> skillRows = postService.getPostSkills(postId).stream()
                .map(ps -> buildSkillRow(saved, ps, seekerSkills))
                .toList();
        List<ApplicationSkill> savedSkills = applicationSkillRepository.insertAll(skillRows);

        List<ApplicationQualification> qualRows = postService.getPostQualifications(postId).stream()
                .map(pq -> buildQualificationRow(saved, pq, seekerQuals))
                .toList();
        List<ApplicationQualification> savedQuals = applicationQualificationRepository.insertAll(qualRows);

        ApplicationCv savedCv = snapshotOptionalCv(saved, seeker.getId(), request != null ? request.getCvId() : null);

        CompanyAdmin companyAdmin = companyService.getCompanyAdminValidated(post.getCompanyAdminId());
        Employer employer = employerService.getEmployerValidated(post.getEmployerId());
        User seekerUser = userAccountService.getUserValidated(seeker.getUserId());

        publishSubmittedEvent(saved, post, companyAdmin, employer, seeker, seekerUser);

        return mapper.toApplicationVTO(
                saved,
                post.getTitle(),
                companyAdmin.getCompanyName(),
                safeList(eval.getRemainedSkills()),
                safeList(eval.getRemainedQualifications()),
                savedSkills.stream().map(mapper::toSkillVTO).toList(),
                savedQuals.stream().map(mapper::toQualificationVTO).toList(),
                savedCv != null ? savedCv.getFileName() : null,
                savedCv != null ? savedCv.getFileFid() : null
        );
    }

    @Override
    @Transactional(readOnly = true)
    public ApplicationPageVTO getMyApplications(Integer page, Integer size) {
        int safePage = page != null && page >= 0 ? page : 0;
        int safeSize = size != null && size > 0 ? Math.min(size, 100) : 20;

        JobSeeker seeker = jobSeekerProfileService.getOrCreateCurrentJobSeeker();
        List<Application> rows = applicationRepository.selectByJobSeekerIdPaged(seeker.getId(), safePage, safeSize);
        long total = applicationRepository.countByJobSeekerId(seeker.getId());

        return ApplicationPageVTO.builder()
                .content(assembleBatch(rows))
                .totalElements(total)
                .page(safePage)
                .size(safeSize)
                .build();
    }

    @Override
    @Transactional(readOnly = true)
    public List<ApplicationVTO> getRankedPostApplications(Long postId) {
        postService.assertCallerOwnsPost(postId);
        List<Application> rows = applicationRepository.selectByPostIdOrderByMatchDesc(postId);
        return assembleBatch(rows);
    }

    @Override
    @Transactional
    public ApplicationVTO acceptApplication(Long applicationId) {
        return decideApplication(applicationId, ApplicationStatus.ACCEPTED);
    }

    @Override
    @Transactional
    public ApplicationVTO rejectApplication(Long applicationId) {
        return decideApplication(applicationId, ApplicationStatus.REJECTED);
    }

    @Override
    @Transactional
    public ApplicationStatusVTO withdrawApplication(Long applicationId) {
        Application app = applicationRepository.selectById(applicationId)
                .orElseThrow(() -> new BusinessException(ApplicationErrors.APPLICATION_NOT_FOUND, applicationId));
        JobSeeker currentSeeker = jobSeekerProfileService.getOrCreateCurrentJobSeeker();
        if (!app.getJobSeekerId().equals(currentSeeker.getId())) {
            throw new BusinessException(ApplicationErrors.APPLICATION_OWNERSHIP_DENIED, applicationId);
        }
        if (app.getStatus() != ApplicationStatus.PENDING) {
            throw new BusinessException(
                    ApplicationErrors.INVALID_APPLICATION_TRANSITION,
                    applicationId,
                    app.getStatus(),
                    ApplicationStatus.WITHDRAWN
            );
        }
        app.setStatus(ApplicationStatus.WITHDRAWN);
        app.getSoftDeletion().setIsDeleted(true);
        applicationRepository.update(app);
        return ApplicationStatusVTO.builder()
                .status(true)
                .message("Application withdrawn successfully")
                .build();
    }

    private ApplicationVTO decideApplication(Long applicationId, ApplicationStatus targetStatus) {
        Application app = applicationRepository.selectById(applicationId)
                .orElseThrow(() -> new BusinessException(ApplicationErrors.APPLICATION_NOT_FOUND, applicationId));
        postService.assertCallerOwnsPost(app.getPostId());

        if (app.getStatus() != ApplicationStatus.PENDING) {
            throw new BusinessException(
                    ApplicationErrors.INVALID_APPLICATION_TRANSITION,
                    applicationId,
                    app.getStatus(),
                    targetStatus
            );
        }

        Long callerUserId = syncedUserAdapterService.getCurrentUserId();
        app.setStatus(targetStatus);
        app.setDecidedByUserId(callerUserId);
        app.setDecidedOn(LocalDateTime.now());
        Application saved = applicationRepository.update(app);

        Post post = postService.getPostValidated(saved.getPostId());
        CompanyAdmin companyAdmin = companyService.getCompanyAdminValidated(post.getCompanyAdminId());
        JobSeeker seeker = jobSeekerProfileService.getJobSeekerValidated(saved.getJobSeekerId());
        User seekerUser = userAccountService.getUserValidated(seeker.getUserId());

        publishDecidedEvent(saved, post, companyAdmin, seeker, seekerUser);
        return assembleBatch(List.of(saved)).get(0);
    }

    private ApplicationCv snapshotOptionalCv(Application savedApp, Long seekerId, Long requestedCvId) {
        Optional<JobSeekerCv> cvOpt = requestedCvId != null
                ? Optional.of(jobSeekerCvService.getCvValidatedForSeeker(seekerId, requestedCvId))
                : jobSeekerCvService.getLatestCv(seekerId);

        if (cvOpt.isEmpty()) {
            return null;
        }
        JobSeekerCv sourceCv = cvOpt.get();
        FileMgtProxyService fileProxy = fileProxyProvider.getIfAvailable();
        if (fileProxy == null) {
            throw new IllegalStateException("FileMgtProxyService is required to snapshot application CVs");
        }
        FileInfo downloaded = fileProxy.downloadFile(sourceCv.getFileFid(), null);
        String ext = downloaded.getExtension();
        if ((ext == null || ext.isBlank()) && sourceCv.getFileName() != null && sourceCv.getFileName().contains(".")) {
            ext = sourceCv.getFileName().substring(sourceCv.getFileName().lastIndexOf('.') + 1).toLowerCase(Locale.ROOT);
        }
        FileInfo snapshotPayload = FileInfo.builder()
                .originalFilename(sourceCv.getFileName())
                .extension(ext)
                .size(downloaded.getContent() != null ? downloaded.getContent().length : sourceCv.getFileSize())
                .contentType(sourceCv.getContentType())
                .content(downloaded.getContent())
                .build();
        UploadFileVTO uploadedSnapshot = fileProxy.uploadFile(2601, snapshotPayload, null);
        fileProxy.updateFileUsage(2601, "APPLICATION_CV_" + savedApp.getId(), List.of(uploadedSnapshot.getFid()));

        return applicationCvRepository.insert(ApplicationCv.builder()
                .application(savedApp)
                .sourceCvId(sourceCv.getId())
                .fileName(sourceCv.getFileName())
                .contentType(sourceCv.getContentType())
                .fileSize(snapshotPayload.getSize())
                .fileFid(uploadedSnapshot.getFid())
                .build());
    }

    private List<ApplicationVTO> assembleBatch(List<Application> applications) {
        if (applications == null || applications.isEmpty()) {
            return Collections.emptyList();
        }
        List<Long> appIds = applications.stream().map(Application::getId).toList();
        List<Long> postIds = applications.stream().map(Application::getPostId).distinct().toList();

        Map<Long, PostVTO> postsById = postService.getPostsByIds(postIds).stream()
                .filter(p -> p.getId() != null)
                .collect(Collectors.toMap(PostVTO::getId, p -> p, (a, b) -> a));
        Map<Long, List<ApplicationSkill>> skillsByAppId = applicationSkillRepository.selectByApplicationIds(appIds)
                .stream()
                .collect(Collectors.groupingBy(s -> s.getApplication().getId()));
        Map<Long, List<ApplicationQualification>> qualsByAppId = applicationQualificationRepository
                .selectByApplicationIds(appIds)
                .stream()
                .collect(Collectors.groupingBy(q -> q.getApplication().getId()));
        Map<Long, ApplicationCv> cvsByAppId = applicationCvRepository.selectByApplicationIds(appIds).stream()
                .collect(Collectors.toMap(c -> c.getApplication().getId(), c -> c, (a, b) -> a));

        return applications.stream().map(app -> {
            PostVTO post = postsById.get(app.getPostId());
            List<ApplicationSkill> skillEntities = skillsByAppId.getOrDefault(app.getId(), Collections.emptyList());
            List<ApplicationQualification> qualEntities = qualsByAppId.getOrDefault(app.getId(), Collections.emptyList());
            ApplicationCv cv = cvsByAppId.get(app.getId());

            List<String> remainedSkills = skillEntities.stream()
                    .filter(s -> !Boolean.TRUE.equals(s.getMatched()))
                    .map(ApplicationSkill::getSkillName)
                    .toList();
            List<String> remainedQuals = qualEntities.stream()
                    .filter(q -> !Boolean.TRUE.equals(q.getMatched()))
                    .map(ApplicationQualification::getQualificationName)
                    .toList();

            List<ApplicationSkillVTO> skillVtos = skillEntities.stream().map(mapper::toSkillVTO).toList();
            List<ApplicationQualificationVTO> qualVtos = qualEntities.stream().map(mapper::toQualificationVTO).toList();

            return mapper.toApplicationVTO(
                    app,
                    post != null ? post.getTitle() : null,
                    post != null ? post.getCompanyName() : null,
                    remainedSkills,
                    remainedQuals,
                    skillVtos,
                    qualVtos,
                    cv != null ? cv.getFileName() : null,
                    cv != null ? cv.getFileFid() : null
            );
        }).toList();
    }

    private void publishSubmittedEvent(
            Application app,
            Post post,
            CompanyAdmin companyAdmin,
            Employer employer,
            JobSeeker seeker,
            User seekerUser
    ) {
        MQClientService mq = mqClientServiceProvider.getIfAvailable();
        if (mq == null) {
            log.debug("MQClientService unavailable; skipping APPLICATION_SUBMITTED event for applicationId={}", app.getId());
            return;
        }
        mq.sendTransactionalMessage(
                ApplicationEvents.APPLICATION_SUBMITTED,
                ApplicationSubmittedEventData.builder()
                        .applicationId(app.getId())
                        .postId(post.getId())
                        .postTitle(post.getTitle())
                        .companyId(companyAdmin.getId())
                        .companyName(companyAdmin.getCompanyName())
                        .employerUserId(employer.getUserId())
                        .jobSeekerId(seeker.getId())
                        .jobSeekerUserId(seeker.getUserId())
                        .jobSeekerName(seekerUser.getUserName())
                        .matchRatio(app.getMatchRatio())
                        .matchPercentage(app.getMatchPercentage())
                        .build()
        );
    }

    private void publishDecidedEvent(
            Application app,
            Post post,
            CompanyAdmin companyAdmin,
            JobSeeker seeker,
            User seekerUser
    ) {
        MQClientService mq = mqClientServiceProvider.getIfAvailable();
        if (mq == null) {
            log.debug("MQClientService unavailable; skipping APPLICATION_DECIDED event for applicationId={}", app.getId());
            return;
        }
        mq.sendTransactionalMessage(
                ApplicationEvents.APPLICATION_DECIDED,
                ApplicationDecidedEventData.builder()
                        .applicationId(app.getId())
                        .postId(post.getId())
                        .postTitle(post.getTitle())
                        .companyName(companyAdmin.getCompanyName())
                        .jobSeekerId(seeker.getId())
                        .jobSeekerUserId(seeker.getUserId())
                        .jobSeekerName(seekerUser.getUserName())
                        .decision(app.getStatus().name())
                        .decidedByUserId(app.getDecidedByUserId())
                        .build()
        );
    }

    private ApplicationSkill buildSkillRow(Application app, PostSkill ps, Set<String> seekerSkills) {
        boolean matched = seekerSkills.contains(normalize(ps.getSkillName()));
        return ApplicationSkill.builder()
                .application(app)
                .skillId(ps.getSkillId())
                .skillName(ps.getSkillName())
                .matched(matched)
                .build();
    }

    private ApplicationQualification buildQualificationRow(Application app, PostQualification pq, Set<String> seekerQuals) {
        boolean matched = seekerQuals.contains(normalize(pq.getQualificationName()));
        return ApplicationQualification.builder()
                .application(app)
                .qualificationId(pq.getQualificationId())
                .qualificationName(pq.getQualificationName())
                .matched(matched)
                .build();
    }

    private Set<String> extractNormalizedSkills(JobSeekerInventoryVTO inventory) {
        if (inventory == null || inventory.getSkills() == null) {
            return Collections.emptySet();
        }
        return inventory.getSkills().stream()
                .map(JobSeekerSkillVTO::getSkillTitleEn)
                .filter(s -> s != null && !s.isBlank())
                .map(this::normalize)
                .collect(Collectors.toSet());
    }

    private Set<String> extractNormalizedQualifications(JobSeekerInventoryVTO inventory) {
        if (inventory == null || inventory.getQualifications() == null) {
            return Collections.emptySet();
        }
        return inventory.getQualifications().stream()
                .map(JobSeekerQualificationVTO::getQualificationTitleEn)
                .filter(q -> q != null && !q.isBlank())
                .map(this::normalize)
                .collect(Collectors.toSet());
    }

    private String normalize(String value) {
        return value == null ? "" : value.trim().toLowerCase(Locale.ROOT);
    }

    private String joinTruncated(List<String> items) {
        if (items == null || items.isEmpty()) {
            return "";
        }
        String joined = String.join(", ", items);
        return joined.length() > 1000 ? joined.substring(0, 1000) : joined;
    }

    private <T> List<T> safeList(List<T> items) {
        return items != null ? items : Collections.emptyList();
    }
}
