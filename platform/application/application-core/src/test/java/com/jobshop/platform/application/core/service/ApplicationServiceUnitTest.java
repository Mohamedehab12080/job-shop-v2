package com.jobshop.platform.application.core.service;

import com.jobshop.lib.common.model.exception.BusinessException;
import com.jobshop.lib.mq.api.service.MQClientService;
import com.jobshop.lib.user.adapter.api.service.SyncedUserAdapterService;
import com.jobshop.platform.application.api.repository.ApplicationCvRepository;
import com.jobshop.platform.application.api.repository.ApplicationQualificationRepository;
import com.jobshop.platform.application.api.repository.ApplicationRepository;
import com.jobshop.platform.application.api.repository.ApplicationSkillRepository;
import com.jobshop.platform.application.core.config.ApplicationProperties;
import com.jobshop.platform.application.core.mapper.ApplicationMapper;
import com.jobshop.platform.application.core.mapper.ApplicationMapperImpl;
import com.jobshop.platform.application.model.entity.Application;
import com.jobshop.platform.application.model.enums.ApplicationErrors;
import com.jobshop.platform.application.model.enums.ApplicationStatus;
import com.jobshop.platform.application.model.generated.ApplicationEligibilityVTO;
import com.jobshop.platform.application.model.generated.ApplyRequest;
import com.jobshop.platform.company.api.service.CompanyService;
import com.jobshop.platform.company.api.service.EmployerService;
import com.jobshop.platform.file.proxy.service.FileMgtProxyService;
import com.jobshop.platform.jobseeker.api.service.JobSeekerCvService;
import com.jobshop.platform.jobseeker.api.service.JobSeekerInventoryService;
import com.jobshop.platform.jobseeker.api.service.JobSeekerProfileService;
import com.jobshop.platform.jobseeker.model.entity.JobSeeker;
import com.jobshop.platform.matching.api.service.MatchingService;
import com.jobshop.platform.matching.model.dto.MatchEvaluation;
import com.jobshop.platform.post.api.service.PostService;
import com.jobshop.platform.post.model.enums.PostErrors;
import com.jobshop.platform.user.api.service.UserAccountService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.ObjectProvider;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class ApplicationServiceUnitTest {

    private ApplicationRepository applicationRepository;
    private ApplicationSkillRepository skillRepository;
    private ApplicationQualificationRepository qualRepository;
    private ApplicationCvRepository cvRepository;
    private MatchingService matchingService;
    private PostService postService;
    private JobSeekerProfileService profileService;
    private JobSeekerInventoryService inventoryService;
    private JobSeekerCvService cvService;
    private EmployerService employerService;
    private CompanyService companyService;
    private UserAccountService userAccountService;
    private SyncedUserAdapterService syncedUserAdapterService;
    private MQClientService mqClientService;
    private ApplicationServiceImpl service;

    @BeforeEach
    void setUp() {
        ApplicationProperties props = new ApplicationProperties();
        props.setMinMatchRatio(0.50);

        applicationRepository = mock(ApplicationRepository.class);
        skillRepository = mock(ApplicationSkillRepository.class);
        qualRepository = mock(ApplicationQualificationRepository.class);
        cvRepository = mock(ApplicationCvRepository.class);
        matchingService = mock(MatchingService.class);
        postService = mock(PostService.class);
        profileService = mock(JobSeekerProfileService.class);
        inventoryService = mock(JobSeekerInventoryService.class);
        cvService = mock(JobSeekerCvService.class);
        employerService = mock(EmployerService.class);
        companyService = mock(CompanyService.class);
        userAccountService = mock(UserAccountService.class);
        syncedUserAdapterService = mock(SyncedUserAdapterService.class);
        mqClientService = mock(MQClientService.class);

        @SuppressWarnings("unchecked")
        ObjectProvider<MQClientService> mqProvider = mock(ObjectProvider.class);
        when(mqProvider.getIfAvailable()).thenReturn(mqClientService);

        @SuppressWarnings("unchecked")
        ObjectProvider<FileMgtProxyService> fileProxyProvider = mock(ObjectProvider.class);

        ApplicationMapper mapper = new ApplicationMapperImpl();

        service = new ApplicationServiceImpl(
                props,
                applicationRepository,
                skillRepository,
                qualRepository,
                cvRepository,
                matchingService,
                postService,
                profileService,
                inventoryService,
                cvService,
                employerService,
                companyService,
                userAccountService,
                syncedUserAdapterService,
                mqProvider,
                fileProxyProvider,
                mapper
        );
    }

    @Test
    void rejectsSubmissionWhenMatchBelow50PercentWithoutPersistingOrPublishing() {
        JobSeeker seeker = JobSeeker.builder().id(11L).userId(101L).build();
        when(profileService.getOrCreateCurrentJobSeeker()).thenReturn(seeker);
        when(applicationRepository.existsActiveByJobSeekerIdAndPostId(11L, 99L)).thenReturn(false);
        when(applicationRepository.selectByJobSeekerIdAndPostId(11L, 99L)).thenReturn(Optional.empty());
        when(matchingService.evaluateMatchForCurrentSeeker(99L, 0.50)).thenReturn(MatchEvaluation.builder()
                .postId(99L)
                .matchRatio(0.49d)
                .matchPercentage(49)
                .eligible(false)
                .matchedSkills(List.of("Java"))
                .remainedSkills(List.of("Kubernetes"))
                .matchedQualifications(List.of())
                .remainedQualifications(List.of("B.Sc."))
                .build());

        ApplicationEligibilityVTO preview = service.checkApplicationEligibility(99L);
        assertFalse(preview.getEligible());
        assertEquals(49, preview.getMatchPercentage());
        assertEquals(List.of("Kubernetes"), preview.getRemainedSkills());

        BusinessException ex = assertThrows(BusinessException.class, () ->
                service.submitApplication(99L, ApplyRequest.builder().experience("1 yr").build()));
        assertEquals(ApplicationErrors.ELIGIBILITY_THRESHOLD_NOT_MET, ex.getError());
        assertEquals(422, ex.getError().httpStatusCode());

        verify(applicationRepository, never()).insert(any());
        verify(mqClientService, never()).sendTransactionalMessage(any(), any());
    }

    @Test
    void enforcesDuplicateConflictAndOwnershipAndStateTransitions() {
        JobSeeker seeker = JobSeeker.builder().id(12L).userId(102L).build();
        when(profileService.getOrCreateCurrentJobSeeker()).thenReturn(seeker);
        when(applicationRepository.existsActiveByJobSeekerIdAndPostId(12L, 55L)).thenReturn(true);

        BusinessException dupEx = assertThrows(BusinessException.class, () ->
                service.submitApplication(55L, ApplyRequest.builder().build()));
        assertEquals(ApplicationErrors.DUPLICATE_APPLICATION, dupEx.getError());
        assertEquals(409, dupEx.getError().httpStatusCode());

        doThrow(new BusinessException(PostErrors.POST_OWNERSHIP_DENIED, 55L))
                .when(postService).assertCallerOwnsPost(55L);
        BusinessException ownEx = assertThrows(BusinessException.class, () ->
                service.getRankedPostApplications(55L));
        assertEquals(403, ownEx.getError().httpStatusCode());

        when(applicationRepository.selectById(700L)).thenReturn(Optional.of(
                Application.builder().id(700L).postId(88L).jobSeekerId(12L).status(ApplicationStatus.ACCEPTED).build()));
        BusinessException transitionEx = assertThrows(BusinessException.class, () ->
                service.rejectApplication(700L));
        assertEquals(ApplicationErrors.INVALID_APPLICATION_TRANSITION, transitionEx.getError());
        assertEquals(409, transitionEx.getError().httpStatusCode());
    }
}
