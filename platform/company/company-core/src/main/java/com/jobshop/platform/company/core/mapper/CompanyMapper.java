package com.jobshop.platform.company.core.mapper;

import com.jobshop.lib.common.model.generated.TitleTO;
import com.jobshop.lib.sql.db.adapter.model.entity.Title;
import com.jobshop.lib.user.adapter.model.entity.CreationAudit;
import com.jobshop.lib.user.adapter.model.entity.ModificationAudit;
import com.jobshop.lib.user.adapter.model.entity.SyncedUser;
import com.jobshop.lib.user.adapter.model.generated.CreationVTO;
import com.jobshop.lib.user.adapter.model.generated.LightUserVTO;
import com.jobshop.lib.user.adapter.model.generated.ModificationVTO;
import com.jobshop.platform.company.model.entity.CompanyAdmin;
import com.jobshop.platform.company.model.entity.CompanyField;
import com.jobshop.platform.company.model.entity.CompanyFieldJob;
import com.jobshop.platform.company.model.entity.CompanyFieldQualification;
import com.jobshop.platform.company.model.entity.CompanyFieldSkill;
import com.jobshop.platform.company.model.entity.CompanyProfile;
import com.jobshop.platform.company.model.entity.Employer;
import com.jobshop.platform.company.model.entity.EmployerField;
import com.jobshop.platform.company.model.entity.EmployerProfile;
import com.jobshop.platform.company.model.generated.CompanyFieldJobVTO;
import com.jobshop.platform.company.model.generated.CompanyFieldQualificationVTO;
import com.jobshop.platform.company.model.generated.CompanyFieldSkillVTO;
import com.jobshop.platform.company.model.generated.CompanyFieldVTO;
import com.jobshop.platform.company.model.generated.CompanyProfileVTO;
import com.jobshop.platform.company.model.generated.EmployerFieldVTO;
import com.jobshop.platform.company.model.generated.EmployerVTO;
import com.jobshop.platform.user.model.entity.User;
import org.mapstruct.InjectionStrategy;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Mapper(
        componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.IGNORE,
        injectionStrategy = InjectionStrategy.CONSTRUCTOR
)
public abstract class CompanyMapper {

    public abstract TitleTO toTitleTO(Title title);

    public abstract CreationVTO toCreationVTO(CreationAudit audit);

    public abstract ModificationVTO toModificationVTO(ModificationAudit audit);

    @Mapping(target = "fullName", expression = "java(formatUserFullName(user))")
    public abstract LightUserVTO toLightUserVTO(SyncedUser user);

    @Mapping(target = "id", source = "admin.id")
    @Mapping(target = "userId", source = "admin.userId")
    @Mapping(target = "companyName", source = "admin.companyName")
    @Mapping(target = "description", source = "admin.description")
    @Mapping(target = "website", source = "profile.website")
    @Mapping(target = "industry", source = "profile.industry")
    @Mapping(target = "headquarters", source = "profile.headquarters")
    @Mapping(target = "email", source = "user.email")
    @Mapping(target = "userName", source = "user.userName")
    @Mapping(target = "address", source = "user.address")
    @Mapping(target = "picture", source = "user.picture")
    @Mapping(target = "creation", source = "admin.creation")
    @Mapping(target = "lastModification", source = "admin.lastModification")
    public abstract CompanyProfileVTO toCompanyProfileVTO(CompanyAdmin admin, CompanyProfile profile, User user);

    @Mapping(target = "skillId", source = "skill.id")
    @Mapping(target = "title", source = "skill.title")
    public abstract CompanyFieldSkillVTO toFieldSkillVTO(CompanyFieldSkill entity);

    @Mapping(target = "qualificationId", source = "qualification.id")
    @Mapping(target = "title", source = "qualification.title")
    public abstract CompanyFieldQualificationVTO toFieldQualificationVTO(CompanyFieldQualification entity);

    @Mapping(target = "jobTemplateId", source = "jobLink.jobTemplate.id")
    @Mapping(target = "title", source = "jobLink.jobTemplate.title")
    @Mapping(target = "skillNames", source = "skillNames")
    public abstract CompanyFieldJobVTO toFieldJobVTO(CompanyFieldJob jobLink, List<String> skillNames);

    @Mapping(target = "id", source = "entity.id")
    @Mapping(target = "companyAdminId", source = "entity.companyAdmin.id")
    @Mapping(target = "fieldId", source = "entity.field.id")
    @Mapping(target = "fieldTitle", source = "entity.field.title")
    @Mapping(target = "isActive", source = "entity.activation.isActive")
    @Mapping(target = "skills", source = "skills")
    @Mapping(target = "qualifications", source = "qualifications")
    @Mapping(target = "jobs", source = "jobs")
    public abstract CompanyFieldVTO toCompanyFieldVTO(
            CompanyField entity,
            List<CompanyFieldSkillVTO> skills,
            List<CompanyFieldQualificationVTO> qualifications,
            List<CompanyFieldJobVTO> jobs
    );

    @Mapping(target = "id", source = "employerField.id")
    @Mapping(target = "companyFieldId", source = "companyFieldVTO.id")
    @Mapping(target = "fieldId", source = "companyFieldVTO.fieldId")
    @Mapping(target = "fieldTitle", source = "companyFieldVTO.fieldTitle")
    @Mapping(target = "skills", source = "companyFieldVTO.skills")
    @Mapping(target = "qualifications", source = "companyFieldVTO.qualifications")
    @Mapping(target = "jobs", source = "companyFieldVTO.jobs")
    public abstract EmployerFieldVTO toEmployerFieldVTO(EmployerField employerField, CompanyFieldVTO companyFieldVTO);

    @Mapping(target = "id", source = "employer.id")
    @Mapping(target = "userId", source = "employer.userId")
    @Mapping(target = "companyAdminId", source = "employer.companyAdmin.id")
    @Mapping(target = "companyName", source = "employer.companyAdmin.companyName")
    @Mapping(target = "userName", source = "user.userName")
    @Mapping(target = "email", source = "user.email")
    @Mapping(target = "address", source = "user.address")
    @Mapping(target = "picture", source = "user.picture")
    @Mapping(target = "title", source = "profile.title")
    @Mapping(target = "department", source = "profile.department")
    @Mapping(target = "isActive", source = "employer.activation.isActive")
    @Mapping(target = "assignedFields", source = "assignedFields")
    @Mapping(target = "creation", source = "employer.creation")
    @Mapping(target = "lastModification", source = "employer.lastModification")
    public abstract EmployerVTO toEmployerVTO(
            Employer employer,
            EmployerProfile profile,
            User user,
            List<EmployerFieldVTO> assignedFields
    );

    protected String formatUserFullName(SyncedUser user) {
        if (user == null) {
            return null;
        }
        String joined = Stream.of(user.getFirstName(), user.getLastName())
                .filter(Objects::nonNull)
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .collect(Collectors.joining(" "));
        return joined.isEmpty() ? null : joined;
    }
}
