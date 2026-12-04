package com.barbershop.trims.app.rest.mapper;

import java.time.LocalDateTime;

import org.springframework.stereotype.Component;

import com.barbershop.trims.app.core.dto.TrimsDTOAppointment;
import com.barbershop.trims.app.core.dto.TrimsDTOService;
import com.barbershop.trims.app.core.dto.TrimsDTOUser;
import com.barbershop.trims.app.core.mapper.TrimsEntityMapperI;
import com.barbershop.trims.core.db.sql.persistence.domain.TrimsDBAppointment;
import com.barbershop.trims.core.db.sql.persistence.domain.TrimsDBService;
import com.barbershop.trims.core.db.sql.persistence.domain.TrimsDBUser;

@Component
public class TrimsEntityMapperAppointment implements TrimsEntityMapperI<TrimsDTOAppointment, TrimsDBAppointment>{
    
    private final TrimsEntityMapperI<TrimsDTOUser, TrimsDBUser> trimsEntityMapperUser;
    private final TrimsEntityMapperI<TrimsDTOService, TrimsDBService> trimsEntityMapperService;
    
    public TrimsEntityMapperAppointment(TrimsEntityMapperI<TrimsDTOUser, TrimsDBUser> trimsEntityMapperUser, TrimsEntityMapperI<TrimsDTOService, TrimsDBService> trimsEntityMapperService){
        this.trimsEntityMapperUser = trimsEntityMapperUser;
        this.trimsEntityMapperService = trimsEntityMapperService;
    }
    
    @Override
    public TrimsDBAppointment toEntity(TrimsDTOAppointment trimsAppointmentDTO){
        TrimsDBAppointment trimsAppointment = new TrimsDBAppointment();
        LocalDateTime trimsAppointmentDTOAppointmentDateTime = trimsAppointmentDTO.getAppointmentDateTime();
        
        if (trimsAppointmentDTOAppointmentDateTime != null){
            trimsAppointment.setAppointmentDateTime(trimsAppointmentDTOAppointmentDateTime);
        }
                
        return trimsAppointment;
    }
    
    @Override
    public TrimsDTOAppointment toDto(TrimsDBAppointment trimsAppointment) {
        TrimsDTOAppointment trimsAppointmentDTO = new TrimsDTOAppointment();
        Long trimsAppointmentId = trimsAppointment.getId();
        LocalDateTime trimsAppointmentAppointmentDateTime = trimsAppointment.getAppointmentDateTime();
        TrimsDBUser trimsAppointmentUser = trimsAppointment.getUser();
        TrimsDBService trimsAppointmentService = trimsAppointment.getService();
        
        if (trimsAppointmentId != null){
            trimsAppointmentDTO.setId(trimsAppointmentId);
        }
        
        if (trimsAppointmentAppointmentDateTime != null){
            trimsAppointmentDTO.setAppointmentDateTime(trimsAppointmentAppointmentDateTime);
        }
        
        TrimsDTOUser trimsUserDTO = null;
        if (trimsAppointmentUser != null){
            trimsUserDTO = trimsEntityMapperUser.toDto(trimsAppointmentUser);
        }
        trimsAppointmentDTO.setUserDTO(trimsUserDTO);
        
        TrimsDTOService trimsServiceDTO = null;
        if (trimsAppointmentService != null){
            trimsServiceDTO = trimsEntityMapperService.toDto(trimsAppointmentService);
        }
        trimsAppointmentDTO.setServiceDTO(trimsServiceDTO);
                
        return trimsAppointmentDTO;
    }
    
    @Override
    public TrimsDBAppointment patchEntity(TrimsDBAppointment trimsAppointment, TrimsDTOAppointment trimsAppointmentDTO){
        LocalDateTime trimsAppointmentDTOAppointmentDateTime = trimsAppointmentDTO.getAppointmentDateTime();
        
        if (trimsAppointmentDTOAppointmentDateTime != null){
            trimsAppointment.setAppointmentDateTime(trimsAppointmentDTOAppointmentDateTime);
        }
        
        return trimsAppointment;
    }
    
}
