package com.jobshop.platform.jobseeker.core.service;

import com.jobshop.lib.common.model.exception.BusinessException;
import com.jobshop.lib.logger.annotation.LogClass;
import com.jobshop.platform.catalog.api.service.QualificationService;
import com.jobshop.platform.catalog.api.service.SkillService;
import com.jobshop.platform.catalog.model.entity.Qualification;
import com.jobshop.platform.catalog.model.entity.Skill;
import com.jobshop.platform.jobseeker.api.repository.JobSeekerQualificationRepository;
import com.jobshop.platform.jobseeker.api.repository.JobSeekerSkillRepository;
import com.jobshop.platform.jobseeker.api.service.JobSeekerInventoryService;
import com.jobshop.platform.jobseeker.api.service.JobSeekerProfileService;
import com.jobshop.platform.jobseeker.core.mapper.JobSeekerMapper;
import com.jobshop.platform.jobseeker.model.entity.JobSeeker;
import com.jobshop.platform.jobseeker.model.entity.JobSeekerQualification;
import com.jobshop.platform.jobseeker.model.entity.JobSeekerSkill;
import com.jobshop.platform.jobseeker.model.enums.JobSeekerErrors;
import com.jobshop.platform.jobseeker.model.generated.JobSeekerInventoryVTO;
import com.jobshop.platform.jobseeker.model.generated.JobSeekerQualificationVTO;
import com.jobshop.platform.jobseeker.model.generated.JobSeekerSkillVTO;
import com.jobshop.platform.jobseeker.model.generated.JobSeekerStatusVTO;
import com.jobshop.platform.jobseeker.model.generated.QualificationItemRequest;
import com.jobshop.platform.jobseeker.model.generated.SaveSkillsQualificationsRequest;
import com.jobshop.platform.jobseeker.model.generated.SkillItemRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
@LogClass
@RequiredArgsConstructor
public class JobSeekerInventoryServiceImpl implements JobSeekerInventoryService {

    private final JobSeekerProfileService profileService;
    private final JobSeekerSkillRepository skillEntryRepository;
    private final JobSeekerQualificationRepository qualificationEntryRepository;
    private final SkillService catalogSkillService;
    private final QualificationService catalogQualificationService;
    private final JobSeekerMapper mapper;

    @Override
    @Transactional
    public JobSeekerInventoryVTO saveMySkillsAndQualifications(SaveSkillsQualificationsRequest request) {
        JobSeeker seeker = profileService.getOrCreateCurrentJobSeeker();

        if (request.getSkills() != null && !request.getSkills().isEmpty()) {
            List<Long> requestedSkillIds = request.getSkills().stream()
                    .map(SkillItemRequest::getSkillId)
                    .toList();
            catalogSkillService.getSkillsValidated(requestedSkillIds);

            for (SkillItemRequest item : request.getSkills()) {
                Integer resolvedLevel = SkillLevelHelper.resolveLevel(item.getSkillLevel(), item.getSkillDegree());
                String formattedDegree = SkillLevelHelper.formatDisplayDegree(resolvedLevel, item.getSkillDegree());
                Optional<JobSeekerSkill> existing = skillEntryRepository
                        .selectByJobSeekerIdAndSkillId(seeker.getId(), item.getSkillId());
                if (existing.isPresent()) {
                    JobSeekerSkill entry = existing.get();
                    if (Boolean.TRUE.equals(entry.getSoftDeletion().getIsDeleted())) {
                        entry.getSoftDeletion().setIsDeleted(false);
                    }
                    entry.setSkillLevel(resolvedLevel);
                    entry.setSkillDegree(formattedDegree);
                    skillEntryRepository.update(entry);
                } else {
                    skillEntryRepository.insert(JobSeekerSkill.builder()
                            .jobSeeker(seeker)
                            .skillId(item.getSkillId())
                            .skillLevel(resolvedLevel)
                            .skillDegree(formattedDegree)
                            .build());
                }
            }
        }

        if (request.getQualifications() != null && !request.getQualifications().isEmpty()) {
            List<Long> requestedQualificationIds = request.getQualifications().stream()
                    .map(QualificationItemRequest::getQualificationId)
                    .toList();
            catalogQualificationService.getQualificationsValidated(requestedQualificationIds);

            for (QualificationItemRequest item : request.getQualifications()) {
                Optional<JobSeekerQualification> existing = qualificationEntryRepository
                        .selectByJobSeekerIdAndQualificationId(seeker.getId(), item.getQualificationId());
                if (existing.isPresent()) {
                    JobSeekerQualification entry = existing.get();
                    if (Boolean.TRUE.equals(entry.getSoftDeletion().getIsDeleted())) {
                        entry.getSoftDeletion().setIsDeleted(false);
                    }
                    entry.setQualificationDegree(trimOrNull(item.getQualificationDegree()));
                    qualificationEntryRepository.update(entry);
                } else {
                    qualificationEntryRepository.insert(JobSeekerQualification.builder()
                            .jobSeeker(seeker)
                            .qualificationId(item.getQualificationId())
                            .qualificationDegree(trimOrNull(item.getQualificationDegree()))
                            .build());
                }
            }
        }

        return buildInventory(seeker.getId());
    }

    @Override
    @Transactional
    public JobSeekerInventoryVTO getMySkillsAndQualifications() {
        JobSeeker seeker = profileService.getOrCreateCurrentJobSeeker();
        return buildInventory(seeker.getId());
    }

    @Override
    @Transactional(readOnly = true)
    public JobSeekerInventoryVTO getSkillsAndQualifications(Long jobSeekerId) {
        JobSeeker seeker = profileService.getJobSeekerValidated(jobSeekerId);
        return buildInventory(seeker.getId());
    }

    @Override
    @Transactional
    public JobSeekerStatusVTO deleteMySkill(Long skillEntryId) {
        JobSeeker current = profileService.getOrCreateCurrentJobSeeker();
        JobSeekerSkill entry = skillEntryRepository.selectById(skillEntryId)
                .orElseThrow(() -> new BusinessException(JobSeekerErrors.SEEKER_SKILL_NOT_FOUND, skillEntryId));
        if (!entry.getJobSeeker().getId().equals(current.getId())) {
            throw new BusinessException(JobSeekerErrors.SEEKER_OWNERSHIP_DENIED);
        }
        entry.getSoftDeletion().setIsDeleted(true);
        skillEntryRepository.update(entry);
        return JobSeekerStatusVTO.builder().status(true).message("Skill deleted successfully").build();
    }

    @Override
    @Transactional
    public JobSeekerStatusVTO deleteMyQualification(Long qualificationEntryId) {
        JobSeeker current = profileService.getOrCreateCurrentJobSeeker();
        JobSeekerQualification entry = qualificationEntryRepository.selectById(qualificationEntryId)
                .orElseThrow(() -> new BusinessException(JobSeekerErrors.SEEKER_SKILL_NOT_FOUND, qualificationEntryId));
        if (!entry.getJobSeeker().getId().equals(current.getId())) {
            throw new BusinessException(JobSeekerErrors.SEEKER_OWNERSHIP_DENIED);
        }
        entry.getSoftDeletion().setIsDeleted(true);
        qualificationEntryRepository.update(entry);
        return JobSeekerStatusVTO.builder().status(true).message("Qualification deleted successfully").build();
    }

    private JobSeekerInventoryVTO buildInventory(Long jobSeekerId) {
        List<JobSeekerSkill> skillEntries = skillEntryRepository.selectActiveByJobSeekerId(jobSeekerId);
        Map<Long, Skill> skillMap = catalogSkillService.getSkillsValidated(
                skillEntries.stream().map(JobSeekerSkill::getSkillId).toList()
        ).stream().collect(Collectors.toMap(Skill::getId, Function.identity(), (a, b) -> a));

        List<JobSeekerSkillVTO> skillVTOs = skillEntries.stream()
                .map(entry -> mapper.toSkillVTO(entry, skillMap.get(entry.getSkillId())))
                .toList();

        List<JobSeekerQualification> qualEntries = qualificationEntryRepository.selectActiveByJobSeekerId(jobSeekerId);
        Map<Long, Qualification> qualMap = catalogQualificationService.getQualificationsValidated(
                qualEntries.stream().map(JobSeekerQualification::getQualificationId).toList()
        ).stream().collect(Collectors.toMap(Qualification::getId, Function.identity(), (a, b) -> a));

        List<JobSeekerQualificationVTO> qualVTOs = qualEntries.stream()
                .map(entry -> mapper.toQualificationVTO(entry, qualMap.get(entry.getQualificationId())))
                .toList();

        return JobSeekerInventoryVTO.builder()
                .jobSeekerId(jobSeekerId)
                .skills(skillVTOs)
                .qualifications(qualVTOs)
                .build();
    }

    private String trimOrNull(String value) {
        if (value == null) {
            return null;
        }
        String trimmed = value.trim();
        return trimmed.isEmpty() ? null : trimmed;
    }
}
