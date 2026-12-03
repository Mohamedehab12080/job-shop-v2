package com.jobshop.lib.common.api.service;

import java.util.List;
import java.util.function.Supplier;
import java.util.function.UnaryOperator;

public interface UtilityService {

    /**
     * Returns the local snapshot an order item should point at: the latest existing snapshot
     * when it still matches the current catalog record, otherwise a freshly inserted one.
     * The local entities compare on their business fields only (id and createdOn are excluded
     * from equals), so an unchanged record is reused instead of duplicated.
     */
    <T> T resolveLocalSnapshot(Supplier<List<T>> latestFinder, T mapped, UnaryOperator<T> inserter);
}
