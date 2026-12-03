package com.jobshop.platform.user.repository.jpa;

import com.jobshop.platform.user.model.entity.Location;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface LocationJPARepository extends JpaRepository<Location, Long> {
    Optional<Location> findByLocationValueIgnoreCase(String locationValue);
}
