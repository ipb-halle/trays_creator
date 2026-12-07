package com.location.creator.persistence.repos;

import com.location.creator.persistence.entities.LocationTypeEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LocationTypeRepository extends JpaRepository<LocationTypeEntity, Long> {
}
