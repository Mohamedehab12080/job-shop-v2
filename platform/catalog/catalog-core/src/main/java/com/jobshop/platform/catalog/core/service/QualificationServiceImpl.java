package com.jobshop.platform.catalog.core.service;

import com.jobshop.lib.common.model.exception.BusinessException;
import com.jobshop.lib.logger.annotation.LogClass;
import com.jobshop.lib.sql.db.adapter.model.entity.Title;
import com.jobshop.platform.catalog.api.repository.QualificationRepository;
import com.jobshop.platform.catalog.api.service.QualificationService;
import com.jobshop.platform.catalog.core.mapper.CatalogMapper;
import com.jobshop.platform.catalog.model.entity.Qualification;
import com.jobshop.platform.catalog.model.enums.CatalogErrors;
import com.jobshop.platform.catalog.model.filter.QualificationSearchFilter;
import com.jobshop.platform.catalog.model.generated.QualificationDTO;
import com.jobshop.platform.catalog.model.generated.QualificationVTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collection;
import java.util.List;

@Service
@LogClass
@RequiredArgsConstructor
public class QualificationServiceImpl implements QualificationService {

    private final QualificationRepository qualificationRepository;
    private final CatalogMapper catalogMapper;

    @Override
    @Transactional
    public QualificationVTO createQualification(QualificationDTO request) {
        Title title = CatalogSupport.normalizeTitle(request.getTitle());
        if (qualificationRepository.selectByTitleEnIgnoreCase(title.getTitleEn()).isPresent()) {
            throw new BusinessException(CatalogErrors.QUALIFICATION_ALREADY_EXISTS, title.getTitleEn());
        }
        Qualification entity = Qualification.builder()
                .title(title)
                .build();
        return catalogMapper.toQualificationVTO(qualificationRepository.insert(entity));
    }

    @Override
    @Transactional(readOnly = true)
    public List<QualificationVTO> getQualifications(String query, int page, int size) {
        QualificationSearchFilter.QualificationSearchFilterBuilder<?, ?> builder = QualificationSearchFilter.builder();
        CatalogSupport.populateBrowseFilter(builder, query, page, size, null);
        return catalogMapper.toQualificationVTOList(qualificationRepository.selectAllByFilters(builder.build()));
    }

    @Override
    @Transactional(readOnly = true)
    public QualificationVTO getQualificationById(Long id) {
        return catalogMapper.toQualificationVTO(getQualificationValidated(id));
    }

    @Override
    @Transactional(readOnly = true)
    public Qualification getQualificationValidated(Long id) {
        return qualificationRepository.selectById(id)
                .filter(q -> !Boolean.TRUE.equals(q.getSoftDeletion().getIsDeleted()))
                .orElseThrow(() -> new BusinessException(CatalogErrors.QUALIFICATION_NOT_FOUND, id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<Qualification> getQualificationsValidated(Collection<Long> ids) {
        return CatalogSupport.resolveInOrder(
                ids,
                qualificationRepository::selectByIds,
                Qualification::getId,
                CatalogErrors.QUALIFICATION_NOT_FOUND
        );
    }
}
