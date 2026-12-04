package com.barbershop.trims.core.db.sql.persistence.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "trims_user")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TrimsDBUser {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private String name;
    
    @Column(nullable = false, unique = true)
    private String email;
    
    
    @Override
    public boolean equals(Object obj){
        if (this == obj){
            return true;
        }
        if (obj == null || this.getClass() != obj.getClass()){
            return false;
        }
        
        TrimsDBUser user = (TrimsDBUser) obj;
        return id != null && user.id != null && id.equals(user.id);
        
    }
    
    @Override
    public int hashCode(){
        return getClass().hashCode();
    }
    
}
