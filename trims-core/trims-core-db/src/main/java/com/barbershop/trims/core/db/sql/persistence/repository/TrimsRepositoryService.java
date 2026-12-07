package com.barbershop.trims.core.db.sql.persistence.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.barbershop.trims.core.db.sql.persistence.domain.TrimsDBService;

@Repository
public interface TrimsRepositoryService extends JpaRepository<TrimsDBService, Long> {
    boolean existsByName(String name);
    boolean existsByNameAndIdNot(String name, Long id);

}
