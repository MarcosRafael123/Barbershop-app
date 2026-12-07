package com.barbershop.trims.app.rest.mapper;

import org.springframework.stereotype.Component;

import com.barbershop.trims.app.core.dto.TrimsDTOUser;
import com.barbershop.trims.app.core.mapper.TrimsEntityMapperI;
import com.barbershop.trims.core.db.sql.persistence.domain.TrimsDBUser;

@Component
public class TrimsEntityMapperUser implements TrimsEntityMapperI<TrimsDTOUser, TrimsDBUser>{
    @Override
    public TrimsDBUser toEntity(TrimsDTOUser trimsUserDTO){
        TrimsDBUser trimsUser = new TrimsDBUser();
        String trimsUserDTOName = trimsUserDTO.getName();
        String trimsUserDTOEmail = trimsUserDTO.getEmail();
        
        if (trimsUserDTOName != null){
            trimsUser.setName(trimsUserDTOName);
        }
        
        if (trimsUserDTOEmail != null){
            trimsUser.setEmail(trimsUserDTOEmail);
        }
                
        return trimsUser;
    }

    @Override
    public TrimsDTOUser toDto(TrimsDBUser trimsUser) {
        TrimsDTOUser trimsUserDTO = new TrimsDTOUser();
        Long trimsUserId = trimsUser.getId();
        String trimsUserName = trimsUser.getName();
        String trimsUserEmail = trimsUser.getEmail();
        
        if (trimsUserId != null){
            trimsUserDTO.setId(trimsUserId);
        }
        
        if (trimsUserName != null){
            trimsUserDTO.setName(trimsUserName);
        }
        
        if (trimsUserEmail != null){
            trimsUserDTO.setEmail(trimsUserEmail);
        }
                
        return trimsUserDTO;
    }
    
    @Override
    public TrimsDBUser patchEntity(TrimsDBUser trimsUser, TrimsDTOUser trimsUserDTO){
        String trimsUserDTOName = trimsUserDTO.getName();
        String trimsUserDTOEmail = trimsUserDTO.getEmail();
        
        if (trimsUserDTOName != null){
            trimsUser.setName(trimsUserDTOName);
        }
        
        if (trimsUserDTOEmail != null){
            trimsUser.setEmail(trimsUserDTOEmail);
        }
        
        return trimsUser;
    }
}
