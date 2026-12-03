package com.jobshop.lib.service.context.api.repository;

import com.jobshop.lib.service.context.model.entity.SCEvent;
import com.jobshop.lib.service.context.model.filter.EventSearchFilter;

import java.util.List;
import java.util.Optional;

public interface EventRepository {

    Optional<SCEvent> selectById(Integer id);

    List<SCEvent> selectAllByFilters(EventSearchFilter searchFilter);

    Long countAllByFilters(EventSearchFilter searchFilter);
}