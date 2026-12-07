package com.barbershop.trims.core.db.sql.persistence.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.barbershop.trims.core.db.sql.persistence.domain.TrimsDBUser;

@Repository
public interface TrimsRepositoryUser extends JpaRepository<TrimsDBUser, Long> {
    boolean existsByEmail(String email);
    boolean existsByEmailAndIdNot(String email, Long id);
}
