package com.jobshop.platform.catalog.core.service;

import com.jobshop.lib.common.model.exception.BusinessException;
import com.jobshop.lib.logger.annotation.LogClass;
import com.jobshop.lib.sql.db.adapter.model.entity.Title;
import com.jobshop.platform.catalog.api.repository.FieldRepository;
import com.jobshop.platform.catalog.api.service.FieldService;
import com.jobshop.platform.catalog.api.spi.CompanyCatalogExclusionProvider;
import com.jobshop.platform.catalog.core.mapper.CatalogMapper;
import com.jobshop.platform.catalog.model.entity.Field;
import com.jobshop.platform.catalog.model.enums.CatalogErrors;
import com.jobshop.platform.catalog.model.filter.FieldSearchFilter;
import com.jobshop.platform.catalog.model.generated.FieldDTO;
import com.jobshop.platform.catalog.model.generated.FieldVTO;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Set;

@Service
@LogClass
@RequiredArgsConstructor
public class FieldServiceImpl implements FieldService {

    private final FieldRepository fieldRepository;
    private final CatalogMapper catalogMapper;
    private final ObjectProvider<CompanyCatalogExclusionProvider> exclusionProvider;

    @Override
    @Transactional
    public FieldVTO createField(FieldDTO request) {
        Title title = CatalogSupport.normalizeTitle(request.getTitle());
        if (fieldRepository.selectByTitleEnIgnoreCase(title.getTitleEn()).isPresent()) {
            throw new BusinessException(CatalogErrors.FIELD_ALREADY_EXISTS, title.getTitleEn());
        }
        Field entity = Field.builder()
                .title(title)
                .description(CatalogSupport.normalizeDescription(request.getDescription()))
                .build();
        return catalogMapper.toFieldVTO(fieldRepository.insert(entity));
    }

    @Override
    @Transactional(readOnly = true)
    public List<FieldVTO> getFields(String query, Boolean availableForCompany, int page, int size) {
        Set<Long> excludeIds = null;
        if (Boolean.TRUE.equals(availableForCompany)) {
            CompanyCatalogExclusionProvider provider = exclusionProvider.getIfAvailable();
            if (provider != null) {
                excludeIds = provider.getAssignedFieldIdsForCurrentCompany();
            }
        }
        FieldSearchFilter.FieldSearchFilterBuilder<?, ?> builder = FieldSearchFilter.builder();
        CatalogSupport.populateBrowseFilter(builder, query, page, size, excludeIds);
        return catalogMapper.toFieldVTOList(fieldRepository.selectAllByFilters(builder.build()));
    }

    @Override
    @Transactional(readOnly = true)
    public FieldVTO getFieldById(Long id) {
        return catalogMapper.toFieldVTO(getFieldValidated(id));
    }

    @Override
    @Transactional(readOnly = true)
    public Field getFieldValidated(Long id) {
        return fieldRepository.selectById(id)
                .filter(f -> !Boolean.TRUE.equals(f.getSoftDeletion().getIsDeleted()))
                .orElseThrow(() -> new BusinessException(CatalogErrors.FIELD_NOT_FOUND, id));
    }
}
