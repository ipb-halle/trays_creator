package com.location.creator.persistence.repos;

import com.location.creator.domain.trays.TraySize;
import com.location.creator.persistence.entities.TrayEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TrayRepository extends JpaRepository<TrayEntity, Long> {

    List<TrayEntity> findByTraySize(TraySize traySize);
}
