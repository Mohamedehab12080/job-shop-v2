package com.jobshop.lib.sql.db.adapter.annotation.imports;

import com.jobshop.lib.sql.db.adapter.core.listener.AuditEventListener;
import com.jobshop.lib.sql.db.adapter.core.service.AuditServiceImpl;
import jakarta.persistence.EntityManagerFactory;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.hibernate.engine.spi.SessionFactoryImplementor;
import org.hibernate.event.service.spi.EventListenerRegistry;
import org.hibernate.event.spi.EventType;
import org.hibernate.event.spi.PreInsertEventListener;
import org.hibernate.event.spi.PreUpdateEventListener;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.beans.factory.SmartInitializingSingleton;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;

import java.util.List;

@Slf4j
@Configuration
@AllArgsConstructor
@Import({AuditServiceImpl.class, AuditEventListener.class})
public class HibernateAuditImport {
    private final ObjectProvider<EntityManagerFactory> entityManagerFactories;
    private final ObjectProvider<PreInsertEventListener> preInsertListeners;
    private final ObjectProvider<PreUpdateEventListener> preUpdateListeners;

    @Bean
    public SmartInitializingSingleton smartInitializingSingleton() {
        return () -> {
            List<PreInsertEventListener> insertListeners = preInsertListeners.orderedStream().toList();
            List<PreUpdateEventListener> updateListeners = preUpdateListeners.orderedStream().toList();

            entityManagerFactories.orderedStream().forEach(entityManagerFactory -> {
                SessionFactoryImplementor sessionFactory = entityManagerFactory.unwrap(SessionFactoryImplementor.class);
                EventListenerRegistry registry = sessionFactory.getServiceRegistry().getService(EventListenerRegistry.class);
                insertListeners.forEach(listener -> registry.appendListeners(EventType.PRE_INSERT, listener));
                updateListeners.forEach(listener -> registry.appendListeners(EventType.PRE_UPDATE, listener));
                log.info("Audit listeners registered on {}: {} pre-insert, {} pre-update",
                        sessionFactory.getName(), insertListeners.size(), updateListeners.size());
            });
        };
    }
}
