package com.jobshop.platform.file.api.repository;

import com.jobshop.platform.file.model.entity.FlFile;
import com.jobshop.platform.file.model.filter.FileSearchFilter;

import java.util.List;
import java.util.Optional;

public interface FileRepository {
    FlFile insert(FlFile flFile);
    FlFile update(FlFile flFile);
    Optional<FlFile> selectByFId(String fid);
    Optional<FlFile> selectById(Long id);
    List<FlFile> selectAllByFilters(FileSearchFilter filter);
    long countAllByFilters(FileSearchFilter filter);
    void deleteById(Long id);
    void deleteAll(List<FlFile> files);
}
