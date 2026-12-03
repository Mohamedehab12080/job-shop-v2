package com.jobshop.platform.file.api.repository;

import com.jobshop.platform.file.model.entity.FlFileVersion;
import com.jobshop.platform.file.model.filter.FileVersionSearchFilter;

import java.util.List;
import java.util.Optional;

public interface FileVersionRepository {
    FlFileVersion insert(FlFileVersion fileVersion);
    Optional<FlFileVersion> selectById(Long id);
    List<FlFileVersion> selectAllByFilters(FileVersionSearchFilter filter);
    long countAllByFilters(FileVersionSearchFilter filter);
    void delete(Long id);
    void deleteAll(List<FlFileVersion> versions);
}
