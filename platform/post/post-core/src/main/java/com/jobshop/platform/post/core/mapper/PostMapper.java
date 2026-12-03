package com.jobshop.platform.post.core.mapper;

import com.jobshop.lib.user.adapter.model.entity.CreationAudit;
import com.jobshop.lib.user.adapter.model.entity.ModificationAudit;
import com.jobshop.lib.user.adapter.model.entity.SyncedUser;
import com.jobshop.lib.user.adapter.model.generated.CreationVTO;
import com.jobshop.lib.user.adapter.model.generated.LightUserVTO;
import com.jobshop.lib.user.adapter.model.generated.ModificationVTO;
import com.jobshop.platform.post.model.entity.Post;
import com.jobshop.platform.post.model.generated.PostVTO;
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
public abstract class PostMapper {

    public abstract CreationVTO toCreationVTO(CreationAudit audit);

    public abstract ModificationVTO toModificationVTO(ModificationAudit audit);

    @Mapping(target = "fullName", expression = "java(formatUserFullName(user))")
    public abstract LightUserVTO toLightUserVTO(SyncedUser user);

    @Mapping(target = "id", source = "post.id")
    @Mapping(target = "companyId", source = "post.companyAdminId")
    @Mapping(target = "companyProfileId", source = "post.companyProfileId")
    @Mapping(target = "employerId", source = "post.employerId")
    @Mapping(target = "state", expression = "java(post.getState() != null ? post.getState().name() : null)")
    @Mapping(target = "isActive", source = "post.activation.isActive")
    @Mapping(target = "isDeleted", source = "post.softDeletion.isDeleted")
    @Mapping(target = "creation", source = "post.creation")
    @Mapping(target = "lastModification", source = "post.lastModification")
    @Mapping(target = "companyName", source = "companyName")
    @Mapping(target = "employerUserName", source = "employerUserName")
    @Mapping(target = "employerEmail", source = "employerEmail")
    @Mapping(target = "companyFieldId", source = "companyFieldId")
    @Mapping(target = "fieldId", source = "fieldId")
    @Mapping(target = "fieldName", source = "fieldName")
    @Mapping(target = "jobTemplateId", source = "jobTemplateId")
    @Mapping(target = "jobTemplateName", source = "jobTemplateName")
    @Mapping(target = "skills", source = "skills")
    @Mapping(target = "qualifications", source = "qualifications")
    public abstract PostVTO toPostVTO(
            Post post,
            String companyName,
            String employerUserName,
            String employerEmail,
            Long companyFieldId,
            Long fieldId,
            String fieldName,
            Long jobTemplateId,
            String jobTemplateName,
            List<String> skills,
            List<String> qualifications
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
