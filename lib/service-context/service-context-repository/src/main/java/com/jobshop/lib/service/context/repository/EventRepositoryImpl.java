package com.jobshop.lib.service.context.repository;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Repository;
import com.jobshop.lib.logger.annotation.LogClass;
import com.jobshop.lib.service.context.api.repository.EventRepository;
import com.jobshop.lib.service.context.model.entity.SCEvent;
import com.jobshop.lib.service.context.model.filter.EventSearchFilter;
import com.jobshop.lib.service.context.repository.jpa.EventJPARepository;
import com.jobshop.lib.service.context.repository.query.EventQueryBuilder;

import java.util.List;
import java.util.Optional;

@Repository
@LogClass
@AllArgsConstructor
public class EventRepositoryImpl implements EventRepository {
    private final EventJPARepository eventJPARepository;
    private final EventQueryBuilder queryBuilder;

    @Override
    public Optional<SCEvent> selectById(Integer id) {
        return eventJPARepository.findById(id);
    }

    @Override
    public List<SCEvent> selectAllByFilters(EventSearchFilter searchFilter) {
        return queryBuilder.selectAllByFilters(searchFilter);
    }

    @Override
    public Long countAllByFilters(EventSearchFilter searchFilter) {
        return queryBuilder.countAllByFilters(searchFilter);
    }
}