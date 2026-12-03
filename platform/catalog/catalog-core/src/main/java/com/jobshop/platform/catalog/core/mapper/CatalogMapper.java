package com.jobshop.platform.catalog.core.mapper;

import com.jobshop.lib.common.model.generated.DescriptionTO;
import com.jobshop.lib.common.model.generated.TitleTO;
import com.jobshop.lib.sql.db.adapter.model.entity.Description;
import com.jobshop.lib.sql.db.adapter.model.entity.Title;
import com.jobshop.lib.user.adapter.model.entity.CreationAudit;
import com.jobshop.lib.user.adapter.model.entity.ModificationAudit;
import com.jobshop.lib.user.adapter.model.entity.SyncedUser;
import com.jobshop.lib.user.adapter.model.generated.CreationVTO;
import com.jobshop.lib.user.adapter.model.generated.LightUserVTO;
import com.jobshop.lib.user.adapter.model.generated.ModificationVTO;
import com.jobshop.platform.catalog.model.entity.Field;
import com.jobshop.platform.catalog.model.entity.JobTemplate;
import com.jobshop.platform.catalog.model.entity.Qualification;
import com.jobshop.platform.catalog.model.entity.Skill;
import com.jobshop.platform.catalog.model.generated.FieldVTO;
import com.jobshop.platform.catalog.model.generated.JobTemplateVTO;
import com.jobshop.platform.catalog.model.generated.QualificationVTO;
import com.jobshop.platform.catalog.model.generated.SkillVTO;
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
public abstract class CatalogMapper {

    public abstract TitleTO toTitleTO(Title title);

    public abstract DescriptionTO toDescriptionTO(Description description);

    public abstract CreationVTO toCreationVTO(CreationAudit audit);

    public abstract ModificationVTO toModificationVTO(ModificationAudit audit);

    @Mapping(target = "fullName", expression = "java(formatUserFullName(user))")
    public abstract LightUserVTO toLightUserVTO(SyncedUser user);

    @Mapping(target = "isActive", source = "activation.isActive")
    public abstract SkillVTO toSkillVTO(Skill entity);

    public abstract List<SkillVTO> toSkillVTOList(List<Skill> entities);

    @Mapping(target = "isActive", source = "activation.isActive")
    public abstract QualificationVTO toQualificationVTO(Qualification entity);

    public abstract List<QualificationVTO> toQualificationVTOList(List<Qualification> entities);

    @Mapping(target = "isActive", source = "activation.isActive")
    public abstract FieldVTO toFieldVTO(Field entity);

    public abstract List<FieldVTO> toFieldVTOList(List<Field> entities);

    @Mapping(target = "fieldId", source = "template.field.id")
    @Mapping(target = "fieldTitle", source = "template.field.title")
    @Mapping(target = "isActive", source = "template.activation.isActive")
    public abstract JobTemplateVTO toJobTemplateVTO(
            JobTemplate template,
            List<Skill> skills,
            List<Qualification> qualifications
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
