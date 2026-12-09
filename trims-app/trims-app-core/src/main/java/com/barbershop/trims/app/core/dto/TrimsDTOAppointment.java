package com.barbershop.trims.app.core.dto;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TrimsDTOAppointment {
    
    private Long id;
    
    private LocalDateTime appointmentDateTime;
    
    private TrimsDTOUser userDTO;
    private Long userId;
    
    private TrimsDTOService serviceDTO;
    private Long serviceId;
    
    @Override
    public boolean equals(Object obj){
        if (this == obj){
            return true;
        }
        if (obj == null || this.getClass() != obj.getClass()){
            return false;
        }
        
        TrimsDTOAppointment appointment = (TrimsDTOAppointment) obj;
        return id != null && appointment.id != null && id.equals(appointment.id);
        
    }
    
    @Override
    public int hashCode(){
        return getClass().hashCode();
    }
}
