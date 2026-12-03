package com.jobshop.platform.file.api.repository;

import com.jobshop.platform.file.model.entity.FlDailyCounter;
import com.jobshop.platform.file.model.filter.DailyCounterSearchFilter;

import java.util.List;
import java.util.Optional;

public interface DailyCounterRepository {
    Optional<FlDailyCounter> selectById(Integer id);
    FlDailyCounter update(FlDailyCounter counter);
    List<FlDailyCounter> selectAllByFilters(DailyCounterSearchFilter filter);
    long countAllByFilters(DailyCounterSearchFilter filter);
}
