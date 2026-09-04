package com.barbershop.trims.core.db.sql.persistence.domain;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@DiscriminatorValue("BARBER")
@Getter
@Setter
/* @NoArgsConstructor
@AllArgsConstructor */
public class TrimsDBBarber extends TrimsDBUser {
    
}
