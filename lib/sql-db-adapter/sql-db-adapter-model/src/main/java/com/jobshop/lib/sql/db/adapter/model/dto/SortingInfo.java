package com.jobshop.lib.sql.db.adapter.model.dto;

import lombok.Getter;
import lombok.extern.slf4j.Slf4j;
import com.jobshop.lib.common.model.exception.BusinessException;
import com.jobshop.lib.sql.db.adapter.model.enums.SQLDatabaseAdapterErrors;
import com.jobshop.lib.sql.db.adapter.model.generated.OrderDirections;
import com.jobshop.lib.sql.db.adapter.model.interfaces.OrderAttributes;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

@Slf4j
@Getter
public class SortingInfo<SORTING_ATTR extends Enum<SORTING_ATTR> & OrderAttributes> {
    private final Boolean isApplied;
    private String by;
    private OrderDirections dir;

    public SortingInfo(String by, OrderDirections dir) {
        this.isApplied = (by != null && !by.isEmpty() && dir != null);

        if (!isApplied) {
            if ((by != null || dir != null))
                throw new BusinessException(SQLDatabaseAdapterErrors.INVALID_SORTING_PROVIDED);
            log.warn("Sorting is not applied, due to missing 'orderBy' or 'orderDir' values.");
        } else {
            this.by = by;
            this.dir = dir;
        }
    }

    public SortingInfo(SORTING_ATTR by, OrderDirections dir) {
        this(by.name(), dir);
    }

    @SuppressWarnings("unchecked")
    public OrderAttributes getOrderAttribute(Class<? extends SearchFilter<? extends OrderAttributes>> filterClass) {
        Class<?> current = filterClass;
        while (current != null && SearchFilter.class.isAssignableFrom(current)) {
            Type superClass = current.getGenericSuperclass();
            if (superClass instanceof ParameterizedType parameterizedType) {
                for (Type arg : parameterizedType.getActualTypeArguments()) {
                    if (arg instanceof Class<?> argClass
                            && argClass.isEnum()
                            && OrderAttributes.class.isAssignableFrom(argClass)) {
                        return (OrderAttributes) Enum.valueOf((Class) argClass, this.by);
                    }
                }
            }
            current = current.getSuperclass();
        }
        throw new IllegalStateException("Invalid SearchFilter Class: " + filterClass.getCanonicalName());
    }
}
