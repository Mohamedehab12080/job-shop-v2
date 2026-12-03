package com.jobshop.platform.file.repository;

import com.jobshop.lib.logger.annotation.LogClass;
import com.jobshop.platform.file.api.repository.DailyCounterRepository;
import com.jobshop.platform.file.model.entity.FlDailyCounter;
import com.jobshop.platform.file.model.filter.DailyCounterSearchFilter;
import com.jobshop.platform.file.repository.jpa.DailyCounterJPARepository;
import com.jobshop.platform.file.repository.query.DailyCounterQueryBuilder;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@LogClass
@RequiredArgsConstructor
public class DailyCounterRepositoryImpl implements DailyCounterRepository {

    private final DailyCounterJPARepository jpaRepository;
    private final DailyCounterQueryBuilder queryBuilder;

    @Override
    public Optional<FlDailyCounter> selectById(Integer id) {
        return jpaRepository.findById(id);
    }

    @Override
    public FlDailyCounter update(FlDailyCounter counter) {
        return jpaRepository.save(counter);
    }

    @Override
    public List<FlDailyCounter> selectAllByFilters(DailyCounterSearchFilter filter) {
        return queryBuilder.selectAllByFilters(filter != null ? filter : new DailyCounterSearchFilter());
    }

    @Override
    public long countAllByFilters(DailyCounterSearchFilter filter) {
        return queryBuilder.countAllByFilters(filter != null ? filter : new DailyCounterSearchFilter());
    }
}
