package com.jobshop.platform.company.api.repository;

import com.jobshop.platform.company.model.entity.EmployerField;
import com.jobshop.platform.company.model.filter.EmployerFieldSearchFilter;

import java.util.Collection;
import java.util.List;

public interface EmployerFieldRepository {
    List<EmployerField> replaceForEmployer(Long employerId, List<EmployerField> fields);

    void deleteByCompanyFieldId(Long companyFieldId);

    void deleteByEmployerId(Long employerId);

    List<EmployerField> findByEmployerId(Long employerId);

    List<EmployerField> findByEmployerIds(Collection<Long> employerIds);

    boolean existsByEmployerIdAndCompanyFieldId(Long employerId, Long companyFieldId);

    List<EmployerField> selectAllByFilters(EmployerFieldSearchFilter filter);

    Long countAllByFilters(EmployerFieldSearchFilter filter);
}
