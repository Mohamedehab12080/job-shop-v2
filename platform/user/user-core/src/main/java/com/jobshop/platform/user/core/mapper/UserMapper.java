package com.jobshop.platform.user.core.mapper;

import com.jobshop.platform.user.model.entity.Location;
import com.jobshop.platform.user.model.entity.User;
import com.jobshop.platform.user.model.generated.LocationVTO;
import com.jobshop.platform.user.model.generated.UserProfileVTO;
import org.mapstruct.InjectionStrategy;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

import java.util.List;

@Mapper(
        componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.IGNORE,
        injectionStrategy = InjectionStrategy.CONSTRUCTOR
)
public abstract class UserMapper {

    @Mapping(target = "role", expression = "java(user.getRole() != null ? user.getRole().name() : null)")
    @Mapping(target = "createdOn", expression = "java(user.getCreation() != null ? user.getCreation().getCreatedOn() : null)")
    public abstract UserProfileVTO toProfileVTO(User user);

    public abstract LocationVTO toLocationVTO(Location location);

    public abstract List<LocationVTO> toLocationVTOList(List<Location> locations);
}
