package com.barbershop.trims.app.rest.service;

import org.junit.jupiter.api.extension.ExtendWith;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.barbershop.trims.app.core.dto.TrimsDTOUser;
import com.barbershop.trims.app.core.mapper.TrimsEntityMapperI;
import com.barbershop.trims.core.db.sql.persistence.domain.TrimsDBUser;
import com.barbershop.trims.core.db.sql.persistence.repository.TrimsRepositoryUser;

@ExtendWith(MockitoExtension.class)
public class TrimsServiceUserTest {
    
    private TrimsDBUser trimsDBUser;
    private TrimsDTOUser trimsDTOUser;
    
    @BeforeEach
    void setUp() {
        trimsDBUser = new TrimsDBUser();
        trimsDBUser.setId(1L);
        trimsDBUser.setName("John Doe");
        trimsDBUser.setEmail("john@example.com");
        
        trimsDTOUser = new TrimsDTOUser();
        trimsDTOUser.setId(1L);
        trimsDTOUser.setName("John Doe");
        trimsDTOUser.setEmail("john@example.com");
    }
    
    // without the @Mock annotation, Mockito wouldn't have a repository instance to inject and, since the service constructor requires both dependencies, 
    // Mockito would be unable to instantiate TrimsServiceUser and the test setup would fail.
    @Mock
    private TrimsRepositoryUser trimsRepositoryUser;
    
    @Mock
    private TrimsEntityMapperI<TrimsDTOUser, TrimsDBUser> trimsEntityMapperUser;
    
    @InjectMocks
    private TrimsServiceUser trimsServiceUser;
    
    @Test
    void shouldReturnAUser(){
        // Arrange
        when(trimsRepositoryUser.findById(1L)).thenReturn(Optional.of(trimsDBUser));
        when(trimsEntityMapperUser.toDto(trimsDBUser)).thenReturn(trimsDTOUser);
        
        // Act
        TrimsDTOUser result = trimsServiceUser.getTrimsUser(1L);
        
        // Assert
        assertEquals(trimsDTOUser, result);
    }
}
