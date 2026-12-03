package com.jobshop.lib.common.core.service;

import org.springframework.stereotype.Service;
import com.jobshop.lib.common.api.service.UtilityService;

import java.util.List;
import java.util.function.Supplier;
import java.util.function.UnaryOperator;

@Service
public class UtilityServiceImpl implements UtilityService {

    @Override
    public <T> T resolveLocalSnapshot(Supplier<List<T>> latestFinder, T mapped, UnaryOperator<T> inserter) {
        T existing = latestFinder.get().stream().findFirst().orElse(null);

        if (existing != null && existing.equals(mapped))
            return existing;

        return inserter.apply(mapped);
    }
}
