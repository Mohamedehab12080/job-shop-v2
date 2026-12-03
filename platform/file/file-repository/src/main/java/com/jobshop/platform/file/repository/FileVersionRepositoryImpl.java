package com.jobshop.platform.file.repository;

import com.jobshop.lib.logger.annotation.LogClass;
import com.jobshop.platform.file.api.repository.FileVersionRepository;
import com.jobshop.platform.file.model.entity.FlFileVersion;
import com.jobshop.platform.file.model.filter.FileVersionSearchFilter;
import com.jobshop.platform.file.repository.jpa.FileVersionJPARepository;
import com.jobshop.platform.file.repository.query.FileVersionQueryBuilder;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@LogClass
@RequiredArgsConstructor
public class FileVersionRepositoryImpl implements FileVersionRepository {

    private final FileVersionJPARepository jpaRepository;
    private final FileVersionQueryBuilder queryBuilder;

    @Override
    public FlFileVersion insert(FlFileVersion fileVersion) {
        return jpaRepository.save(fileVersion);
    }

    @Override
    public Optional<FlFileVersion> selectById(Long id) {
        return jpaRepository.findById(id);
    }

    @Override
    public List<FlFileVersion> selectAllByFilters(FileVersionSearchFilter filter) {
        return queryBuilder.selectAllByFilters(filter != null ? filter : new FileVersionSearchFilter());
    }

    @Override
    public long countAllByFilters(FileVersionSearchFilter filter) {
        return queryBuilder.countAllByFilters(filter != null ? filter : new FileVersionSearchFilter());
    }

    @Override
    public void delete(Long id) {
        jpaRepository.deleteById(id);
    }

    @Override
    public void deleteAll(List<FlFileVersion> versions) {
        jpaRepository.deleteAll(versions);
    }
}
