package com.jobshop.platform.catalog.core.service;

import com.jobshop.lib.common.model.exception.BusinessException;
import com.jobshop.lib.common.model.generated.TitleTO;
import com.jobshop.lib.sql.db.adapter.model.entity.Title;
import com.jobshop.platform.catalog.api.repository.FieldRepository;
import com.jobshop.platform.catalog.api.repository.JobTemplateQualificationRepository;
import com.jobshop.platform.catalog.api.repository.JobTemplateRepository;
import com.jobshop.platform.catalog.api.repository.JobTemplateSkillRepository;
import com.jobshop.platform.catalog.api.repository.QualificationRepository;
import com.jobshop.platform.catalog.api.repository.SkillRepository;
import com.jobshop.platform.catalog.api.service.FieldService;
import com.jobshop.platform.catalog.api.service.QualificationService;
import com.jobshop.platform.catalog.api.service.SkillService;
import com.jobshop.platform.catalog.core.mapper.CatalogMapper;
import com.jobshop.platform.catalog.model.entity.Skill;
import com.jobshop.platform.catalog.model.enums.CatalogErrors;
import com.jobshop.platform.catalog.model.generated.FieldDTO;
import com.jobshop.platform.catalog.model.generated.SkillDTO;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mapstruct.factory.Mappers;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.ObjectProvider;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CatalogServiceUnitTest {

    @Mock private SkillRepository skillRepository;
    @Mock private QualificationRepository qualificationRepository;
    @Mock private FieldRepository fieldRepository;
    @Mock private JobTemplateRepository jobTemplateRepository;
    @Mock private JobTemplateSkillRepository jobTemplateSkillRepository;
    @Mock private JobTemplateQualificationRepository jobTemplateQualificationRepository;
    @Mock private ObjectProvider<com.jobshop.platform.catalog.api.spi.CompanyCatalogExclusionProvider> exclusionProvider;

    private final CatalogMapper catalogMapper = Mappers.getMapper(CatalogMapper.class);

    @Test
    void createSkill_duplicateTitleThrows409() {
        SkillService service = new SkillServiceImpl(skillRepository, catalogMapper);
        when(skillRepository.selectByTitleEnIgnoreCase("Java")).thenReturn(Optional.of(Skill.builder()
                .id(1L)
                .title(Title.builder().titleEn("Java").titleAr("جافا").build())
                .build()));

        BusinessException ex = assertThrows(BusinessException.class, () ->
                service.createSkill(SkillDTO.builder()
                        .title(TitleTO.builder().titleEn("  Java ").titleAr("جافا").build())
                        .build()));

        assertEquals(CatalogErrors.SKILL_ALREADY_EXISTS, ex.getError());
        assertEquals(409, ex.getError().httpStatusCode());
    }

    @Test
    void getSkillsValidated_missingSkillThrows404() {
        SkillService service = new SkillServiceImpl(skillRepository, catalogMapper);
        when(skillRepository.selectByIds(java.util.Set.of(1L, 99L)))
                .thenReturn(List.of(Skill.builder().id(1L).build()));

        BusinessException ex = assertThrows(BusinessException.class, () ->
                service.getSkillsValidated(List.of(1L, 99L)));

        assertEquals(CatalogErrors.SKILL_NOT_FOUND, ex.getError());
        assertEquals(404, ex.getError().httpStatusCode());
    }

    @Test
    void createField_duplicateTitleThrows409() {
        FieldService service = new FieldServiceImpl(fieldRepository, catalogMapper, exclusionProvider);
        when(fieldRepository.selectByTitleEnIgnoreCase("Backend")).thenReturn(Optional.of(
                com.jobshop.platform.catalog.model.entity.Field.builder().id(10L).build()));

        BusinessException ex = assertThrows(BusinessException.class, () ->
                service.createField(FieldDTO.builder()
                        .title(TitleTO.builder().titleEn("Backend").build())
                        .build()));

        assertEquals(CatalogErrors.FIELD_ALREADY_EXISTS, ex.getError());
        assertEquals(409, ex.getError().httpStatusCode());
    }
}
