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
}
