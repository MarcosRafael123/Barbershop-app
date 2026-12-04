package com.barbershop.trims.core.db.sql.persistence.domain;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "trims_appointment")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TrimsDBAppointment {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private LocalDateTime appointmentDateTime;
    
    @ManyToOne(optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    private TrimsDBUser user;
    
    @ManyToOne(optional = false)
    @JoinColumn(name = "service_id", nullable = false)
    private TrimsDBService service;
    
    @Override
    public boolean equals(Object obj){
        if (this == obj){
            return true;
        }
        if (obj == null || this.getClass() != obj.getClass()){
            return false;
        }
        
        TrimsDBAppointment appointment = (TrimsDBAppointment) obj;
        return id != null && appointment.id != null && id.equals(appointment.id);
        
    }
    
    @Override
    public int hashCode(){
        return getClass().hashCode();
    }
    
}
