package com.jobshop.lib.sql.db.adapter.core.interceptor;

import com.jobshop.lib.sql.db.adapter.api.service.InterceptorService;
import lombok.RequiredArgsConstructor;
import org.hibernate.Interceptor;
import org.hibernate.type.Type;
import org.springframework.stereotype.Component;
import com.jobshop.lib.logger.annotation.LogClass;

@LogClass
@Component
@RequiredArgsConstructor
public class HibernateJpaInterceptor implements Interceptor {
    private final InterceptorService interceptorService;

    @Override
    public boolean onPersist(Object entity, Object id, Object[] fieldValues,
                             String[] fieldNames, Type[] types) {

        this.interceptorService.onInsert(entity, id, fieldValues, fieldNames, types);
        return false;
    }

    @Override
    public boolean onFlushDirty(Object entity, Object id, Object[] newValues,
                                Object[] oldValues, String[] fieldNames,
                                Type[] types) {
        this.interceptorService.onUpdate(entity, id, newValues, oldValues, fieldNames, types);
        return false;
    }

}