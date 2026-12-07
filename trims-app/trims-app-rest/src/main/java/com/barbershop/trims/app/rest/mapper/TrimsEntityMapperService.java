package com.barbershop.trims.app.rest.mapper;

import java.math.BigDecimal;

import org.springframework.stereotype.Component;

import com.barbershop.trims.app.core.dto.TrimsDTOService;
import com.barbershop.trims.app.core.mapper.TrimsEntityMapperI;
import com.barbershop.trims.core.db.sql.persistence.domain.TrimsDBService;

@Component
public class TrimsEntityMapperService implements TrimsEntityMapperI<TrimsDTOService, TrimsDBService>{
    @Override
    public TrimsDBService toEntity(TrimsDTOService trimsServiceDTO){
        TrimsDBService trimsService = new TrimsDBService();
        String trimsServiceDTOName = trimsServiceDTO.getName();
        String trimsServiceDTODescription = trimsServiceDTO.getDescription();
        BigDecimal trimsServiceDTOPrice = trimsServiceDTO.getPrice();
        
        if (trimsServiceDTOName != null){
            trimsService.setName(trimsServiceDTOName);
        }
        
        if (trimsServiceDTODescription != null){
            trimsService.setDescription(trimsServiceDTODescription);
        }
        
        if (trimsServiceDTOPrice != null){
            trimsService.setPrice(trimsServiceDTOPrice);
        }
                
        return trimsService;
    }

    @Override
    public TrimsDTOService toDto(TrimsDBService trimsService) {
        TrimsDTOService trimsServiceDTO = new TrimsDTOService();
        Long trimsServiceId = trimsService.getId();
        String trimsServiceName = trimsService.getName();
        String trimsServiceDescription = trimsService.getDescription();
        BigDecimal trimsServicePrice = trimsService.getPrice();
        
        if (trimsServiceId != null){
            trimsServiceDTO.setId(trimsServiceId);
        }
        
        if (trimsServiceName != null){
            trimsServiceDTO.setName(trimsServiceName);
        }
        
        if (trimsServiceDescription != null){
            trimsServiceDTO.setDescription(trimsServiceDescription);
        }
        
        if (trimsServicePrice != null){
            trimsServiceDTO.setPrice(trimsServicePrice);
        }
                
        return trimsServiceDTO;
    }
    
    @Override
    public TrimsDBService patchEntity(TrimsDBService trimsService, TrimsDTOService trimsServiceDTO){
        String trimsServiceDTOName = trimsServiceDTO.getName();
        String trimsServiceDTODescription = trimsServiceDTO.getDescription();
        BigDecimal trimsServiceDTOPrice = trimsServiceDTO.getPrice();
        
        if (trimsServiceDTOName != null){
            trimsService.setName(trimsServiceDTOName);
        }
        
        if (trimsServiceDTODescription != null){
            trimsService.setDescription(trimsServiceDTODescription);;
        }
        
        if (trimsServiceDTOPrice != null){
            trimsService.setPrice(trimsServiceDTOPrice);
        }
        
        return trimsService;
    }
}
