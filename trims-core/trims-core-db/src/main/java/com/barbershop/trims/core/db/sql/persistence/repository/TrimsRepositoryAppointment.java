package com.barbershop.trims.core.db.sql.persistence.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.barbershop.trims.core.db.sql.persistence.domain.TrimsDBAppointment;

@Repository
public interface TrimsRepositoryAppointment extends JpaRepository<TrimsDBAppointment, Long> {
    
}
