package com.jobshop.platform.jobseeker.core.service;

import com.jobshop.lib.common.model.exception.BusinessException;
import com.jobshop.lib.user.adapter.api.service.SyncedUserAdapterService;
import com.jobshop.platform.catalog.api.service.QualificationService;
import com.jobshop.platform.catalog.api.service.SkillService;
import com.jobshop.platform.jobseeker.api.repository.JobSeekerCvRepository;
import com.jobshop.platform.jobseeker.api.repository.JobSeekerQualificationRepository;
import com.jobshop.platform.jobseeker.api.repository.JobSeekerSkillRepository;
import com.jobshop.platform.jobseeker.api.service.JobSeekerProfileService;
import com.jobshop.platform.jobseeker.core.mapper.JobSeekerMapper;
import com.jobshop.platform.jobseeker.model.entity.JobSeeker;
import com.jobshop.platform.jobseeker.model.entity.JobSeekerCv;
import com.jobshop.platform.jobseeker.model.entity.JobSeekerSkill;
import com.jobshop.platform.jobseeker.model.enums.JobSeekerErrors;
import com.jobshop.platform.jobseeker.model.generated.JobSeekerCvVTO;
import com.jobshop.platform.jobseeker.model.generated.UploadCvRequest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class JobSeekerServiceUnitTest {

    @Mock private JobSeekerProfileService profileService;
    @Mock private JobSeekerSkillRepository skillEntryRepository;
    @Mock private JobSeekerQualificationRepository qualificationEntryRepository;
    @Mock private SkillService catalogSkillService;
    @Mock private QualificationService catalogQualificationService;
    @Mock private JobSeekerCvRepository cvRepository;
    @Mock private JobSeekerMapper mapper;

    @Test
    void deleteMySkillRejectsNonOwnerWithForbidden() {
        JobSeekerInventoryServiceImpl service = new JobSeekerInventoryServiceImpl(
                profileService, skillEntryRepository, qualificationEntryRepository,
                catalogSkillService, catalogQualificationService, mapper
        );
        JobSeeker caller = JobSeeker.builder().id(10L).userId(100L).build();
        JobSeeker otherSeeker = JobSeeker.builder().id(20L).userId(200L).build();
        JobSeekerSkill entry = JobSeekerSkill.builder().id(55L).jobSeeker(otherSeeker).skillId(1L).build();

        when(profileService.getOrCreateCurrentJobSeeker()).thenReturn(caller);
        when(skillEntryRepository.selectById(55L)).thenReturn(Optional.of(entry));

        BusinessException ex = assertThrows(BusinessException.class, () -> service.deleteMySkill(55L));
        assertEquals(JobSeekerErrors.SEEKER_OWNERSHIP_DENIED, ex.getError());
    }

    @Test
    void uploadCvRejectsInvalidBase64AndPersistsDecodedBytes() {
        JobSeekerCvServiceImpl cvService = new JobSeekerCvServiceImpl(profileService, cvRepository, mapper);
        JobSeeker caller = JobSeeker.builder().id(10L).userId(100L).build();
        when(profileService.getOrCreateCurrentJobSeeker()).thenReturn(caller);

        UploadCvRequest badReq = UploadCvRequest.builder()
                .fileName("resume.pdf")
                .contentType("application/pdf")
                .contentBase64("%%%not-base64%%%")
                .build();
        BusinessException ex = assertThrows(BusinessException.class, () -> cvService.uploadMyCv(badReq));
        assertEquals(JobSeekerErrors.CV_INVALID_INPUT, ex.getError());

        byte[] pdfBytes = "%PDF-1.4 sample resume".getBytes(StandardCharsets.UTF_8);
        UploadCvRequest validReq = UploadCvRequest.builder()
                .fileName("resume.pdf")
                .contentType("application/pdf")
                .contentBase64(Base64.getEncoder().encodeToString(pdfBytes))
                .build();
        when(cvRepository.insert(any(JobSeekerCv.class))).thenAnswer(inv -> inv.getArgument(0));
        when(mapper.toCvVTO(any(JobSeekerCv.class))).thenReturn(JobSeekerCvVTO.builder().fileName("resume.pdf").build());

        cvService.uploadMyCv(validReq);

        ArgumentCaptor<JobSeekerCv> captor = ArgumentCaptor.forClass(JobSeekerCv.class);
        verify(cvRepository).insert(captor.capture());
        assertArrayEquals(pdfBytes, captor.getValue().getFileData());
        assertEquals((long) pdfBytes.length, captor.getValue().getFileSize());
    }
}
