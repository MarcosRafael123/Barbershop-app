package com.barbershop.trims.core.db.sql.persistence.domain;

import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@DiscriminatorValue("CUSTOMER")
@Getter
@Setter
/* @NoArgsConstructor
@AllArgsConstructor */
public class TrimsDBCustomer extends TrimsDBUser {
    
}