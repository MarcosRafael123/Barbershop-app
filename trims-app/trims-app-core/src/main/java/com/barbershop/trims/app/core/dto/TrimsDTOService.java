package com.barbershop.trims.app.core.dto;

import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TrimsDTOService {
    
    private Long id;
    
    private String name;
    
    private String description;
    
    private BigDecimal price;
    
    @Override
    public boolean equals(Object obj){
        if (this == obj){
            return true;
        }
        if (obj == null || this.getClass() != obj.getClass()){
            return false;
        }
        
        TrimsDTOService service = (TrimsDTOService) obj;
        return id != null && service.id != null && id.equals(service.id);
        
    }
    
    @Override
    public int hashCode(){
        return getClass().hashCode();
    }
}
