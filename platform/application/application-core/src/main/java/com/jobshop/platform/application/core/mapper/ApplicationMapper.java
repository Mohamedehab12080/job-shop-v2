package com.jobshop.platform.application.core.mapper;

import com.jobshop.lib.user.adapter.model.entity.CreationAudit;
import com.jobshop.lib.user.adapter.model.entity.ModificationAudit;
import com.jobshop.lib.user.adapter.model.entity.SyncedUser;
import com.jobshop.lib.user.adapter.model.generated.CreationVTO;
import com.jobshop.lib.user.adapter.model.generated.LightUserVTO;
import com.jobshop.lib.user.adapter.model.generated.ModificationVTO;
import com.jobshop.platform.application.model.entity.Application;
import com.jobshop.platform.application.model.entity.ApplicationQualification;
import com.jobshop.platform.application.model.entity.ApplicationSkill;
import com.jobshop.platform.application.model.generated.ApplicationQualificationVTO;
import com.jobshop.platform.application.model.generated.ApplicationSkillVTO;
import com.jobshop.platform.application.model.generated.ApplicationVTO;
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
public abstract class ApplicationMapper {

    public abstract CreationVTO toCreationVTO(CreationAudit audit);

    public abstract ModificationVTO toModificationVTO(ModificationAudit audit);

    @Mapping(target = "fullName", expression = "java(formatUserFullName(user))")
    public abstract LightUserVTO toLightUserVTO(SyncedUser user);

    public abstract ApplicationSkillVTO toSkillVTO(ApplicationSkill entity);

    public abstract ApplicationQualificationVTO toQualificationVTO(ApplicationQualification entity);

    @Mapping(target = "id", source = "app.id")
    @Mapping(target = "status", expression = "java(app.getStatus() != null ? app.getStatus().name() : null)")
    @Mapping(target = "creation", source = "app.creation")
    @Mapping(target = "lastModification", source = "app.lastModification")
    @Mapping(target = "postTitle", source = "postTitle")
    @Mapping(target = "companyName", source = "companyName")
    @Mapping(target = "remainedSkills", source = "remainedSkills")
    @Mapping(target = "remainedQualifications", source = "remainedQualifications")
    @Mapping(target = "skills", source = "skills")
    @Mapping(target = "qualifications", source = "qualifications")
    @Mapping(target = "attachedCvFileName", source = "attachedCvFileName")
    @Mapping(target = "attachedCvFid", source = "attachedCvFid")
    public abstract ApplicationVTO toApplicationVTO(
            Application app,
            String postTitle,
            String companyName,
            List<String> remainedSkills,
            List<String> remainedQualifications,
            List<ApplicationSkillVTO> skills,
            List<ApplicationQualificationVTO> qualifications,
            String attachedCvFileName,
            String attachedCvFid
    );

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
