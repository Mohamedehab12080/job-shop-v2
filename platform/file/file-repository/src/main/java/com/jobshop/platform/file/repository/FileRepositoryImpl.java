package com.jobshop.platform.file.repository;

import com.jobshop.lib.logger.annotation.LogClass;
import com.jobshop.platform.file.api.repository.FileRepository;
import com.jobshop.platform.file.model.entity.FlFile;
import com.jobshop.platform.file.model.filter.FileSearchFilter;
import com.jobshop.platform.file.repository.jpa.FileJPARepository;
import com.jobshop.platform.file.repository.query.FileQueryBuilder;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@LogClass
@RequiredArgsConstructor
public class FileRepositoryImpl implements FileRepository {

    private final FileJPARepository jpaRepository;
    private final FileQueryBuilder queryBuilder;

    @Override
    public FlFile insert(FlFile flFile) {
        return jpaRepository.save(flFile);
    }

    @Override
    public FlFile update(FlFile flFile) {
        return jpaRepository.save(flFile);
    }

    @Override
    public Optional<FlFile> selectByFId(String fid) {
        return jpaRepository.findByFid(fid);
    }

    @Override
    public Optional<FlFile> selectById(Long id) {
        return jpaRepository.findById(id);
    }

    @Override
    public List<FlFile> selectAllByFilters(FileSearchFilter filter) {
        return queryBuilder.selectAllByFilters(filter != null ? filter : new FileSearchFilter());
    }

    @Override
    public long countAllByFilters(FileSearchFilter filter) {
        return queryBuilder.countAllByFilters(filter != null ? filter : new FileSearchFilter());
    }

    @Override
    public void deleteById(Long id) {
        jpaRepository.deleteById(id);
    }

    @Override
    public void deleteAll(List<FlFile> files) {
        jpaRepository.deleteAll(files);
    }
}
