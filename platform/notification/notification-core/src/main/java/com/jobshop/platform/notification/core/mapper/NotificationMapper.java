package com.jobshop.platform.notification.core.mapper;

import com.jobshop.platform.notification.model.entity.Notification;
import com.jobshop.platform.notification.model.generated.NotificationVTO;
import org.mapstruct.InjectionStrategy;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

import java.util.List;

@Mapper(
        componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.IGNORE,
        injectionStrategy = InjectionStrategy.CONSTRUCTOR
)
public abstract class NotificationMapper {

    public abstract NotificationVTO toVTO(Notification notification);

    public abstract List<NotificationVTO> toVTOList(List<Notification> notifications);
}
