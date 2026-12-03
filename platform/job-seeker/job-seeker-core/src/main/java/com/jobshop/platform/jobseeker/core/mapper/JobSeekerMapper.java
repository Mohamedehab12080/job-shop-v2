package com.jobshop.platform.jobseeker.core.mapper;

import com.jobshop.lib.user.adapter.model.entity.CreationAudit;
import com.jobshop.lib.user.adapter.model.entity.ModificationAudit;
import com.jobshop.lib.user.adapter.model.entity.SyncedUser;
import com.jobshop.lib.user.adapter.model.generated.CreationVTO;
import com.jobshop.lib.user.adapter.model.generated.LightUserVTO;
import com.jobshop.lib.user.adapter.model.generated.ModificationVTO;
import com.jobshop.platform.catalog.model.entity.Qualification;
import com.jobshop.platform.catalog.model.entity.Skill;
import com.jobshop.platform.jobseeker.model.entity.JobSeeker;
import com.jobshop.platform.jobseeker.model.entity.JobSeekerCv;
import com.jobshop.platform.jobseeker.model.entity.JobSeekerProfile;
import com.jobshop.platform.jobseeker.model.entity.JobSeekerQualification;
import com.jobshop.platform.jobseeker.model.entity.JobSeekerSkill;
import com.jobshop.platform.jobseeker.model.generated.JobSeekerCvVTO;
import com.jobshop.platform.jobseeker.model.generated.JobSeekerProfileVTO;
import com.jobshop.platform.jobseeker.model.generated.JobSeekerQualificationVTO;
import com.jobshop.platform.jobseeker.model.generated.JobSeekerSkillVTO;
import com.jobshop.platform.user.model.entity.User;
import org.mapstruct.InjectionStrategy;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

import java.util.Objects;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Mapper(
        componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.IGNORE,
        injectionStrategy = InjectionStrategy.CONSTRUCTOR
)
public abstract class JobSeekerMapper {

    public abstract CreationVTO toCreationVTO(CreationAudit audit);

    public abstract ModificationVTO toModificationVTO(ModificationAudit audit);

    @Mapping(target = "fullName", expression = "java(formatUserFullName(user))")
    public abstract LightUserVTO toLightUserVTO(SyncedUser user);

    @Mapping(target = "id", source = "seeker.id")
    @Mapping(target = "userId", source = "seeker.userId")
    @Mapping(target = "userName", source = "user.userName")
    @Mapping(target = "email", source = "user.email")
    @Mapping(target = "address", source = "user.address")
    @Mapping(target = "picture", source = "user.picture")
    @Mapping(target = "contacts", source = "user.contacts")
    @Mapping(target = "education", source = "seeker.education")
    @Mapping(target = "employmentState", source = "seeker.employmentState")
    @Mapping(target = "experience", source = "seeker.experience")
    @Mapping(target = "description", source = "seeker.description")
    @Mapping(target = "birthDate", source = "seeker.birthDate")
    @Mapping(target = "headline", source = "profile.headline")
    @Mapping(target = "summary", source = "profile.summary")
    @Mapping(target = "linkedinUrl", source = "profile.linkedinUrl")
    @Mapping(target = "githubUrl", source = "profile.githubUrl")
    @Mapping(target = "portfolioUrl", source = "profile.portfolioUrl")
    @Mapping(target = "isActive", source = "seeker.activation.isActive")
    @Mapping(target = "creation", source = "seeker.creation")
    @Mapping(target = "lastModification", source = "seeker.lastModification")
    public abstract JobSeekerProfileVTO toProfileVTO(JobSeeker seeker, JobSeekerProfile profile, User user);

    @Mapping(target = "id", source = "entry.id")
    @Mapping(target = "skillId", source = "entry.skillId")
    @Mapping(target = "skillTitleEn", source = "skill.title.titleEn")
    @Mapping(target = "skillTitleAr", source = "skill.title.titleAr")
    @Mapping(target = "skillDegree", source = "entry.skillDegree")
    public abstract JobSeekerSkillVTO toSkillVTO(JobSeekerSkill entry, Skill skill);

    @Mapping(target = "id", source = "entry.id")
    @Mapping(target = "qualificationId", source = "entry.qualificationId")
    @Mapping(target = "qualificationTitleEn", source = "qualification.title.titleEn")
    @Mapping(target = "qualificationTitleAr", source = "qualification.title.titleAr")
    @Mapping(target = "qualificationDegree", source = "entry.qualificationDegree")
    public abstract JobSeekerQualificationVTO toQualificationVTO(JobSeekerQualification entry, Qualification qualification);

    @Mapping(target = "jobSeekerId", source = "jobSeeker.id")
    @Mapping(target = "isActive", source = "activation.isActive")
    public abstract JobSeekerCvVTO toCvVTO(JobSeekerCv cv);

    protected String formatUserFullName(SyncedUser user) {
        if (user == null) {
            return null;
        }
        return Stream.of(user.getFirstName(), user.getLastName())
                .filter(Objects::nonNull)
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .collect(Collectors.joining(" "));
    }
}
