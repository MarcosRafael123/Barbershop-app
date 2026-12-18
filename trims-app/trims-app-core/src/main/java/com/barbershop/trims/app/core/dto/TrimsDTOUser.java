package com.barbershop.trims.app.core.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TrimsDTOUser {
    
    private Long id;
    
    private String name;
    
    private String email;
    
    @Override
    public boolean equals(Object obj){
        if (this == obj){
            return true;
        }
        if (obj == null || this.getClass() != obj.getClass()){
            return false;
        }
        
        TrimsDTOUser user = (TrimsDTOUser) obj;
        return id != null && user.id != null && id.equals(user.id);
        
    }
    
    @Override
    public int hashCode(){
        return getClass().hashCode();
    }
}
