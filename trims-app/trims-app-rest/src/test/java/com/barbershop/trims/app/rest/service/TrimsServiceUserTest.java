package com.barbershop.trims.app.rest.service;

import org.junit.jupiter.api.extension.ExtendWith;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import com.barbershop.trims.app.core.dto.TrimsDTOUser;
import com.barbershop.trims.app.core.mapper.TrimsEntityMapperI;
import com.barbershop.trims.core.db.sql.persistence.domain.TrimsDBUser;
import com.barbershop.trims.core.db.sql.persistence.repository.TrimsRepositoryUser;

@ExtendWith(MockitoExtension.class)
public class TrimsServiceUserTest {
    
    private TrimsDBUser trimsDBUser;
    private TrimsDBUser trimsDBUser2;
    private TrimsDTOUser trimsDTOUser;
    private TrimsDTOUser trimsDTOUser2;
    
    @BeforeEach
    void setUp() {
        trimsDBUser = new TrimsDBUser();
        trimsDBUser.setId(1L);
        trimsDBUser.setName("John Doe");
        trimsDBUser.setEmail("john@example.com");
        
        trimsDBUser2 = new TrimsDBUser();
        trimsDBUser2.setId(2L);
        trimsDBUser2.setName("Jane Doe");
        trimsDBUser2.setEmail("jane@example.com");
        
        trimsDTOUser = new TrimsDTOUser();
        trimsDTOUser.setId(1L);
        trimsDTOUser.setName("John Doe");
        trimsDTOUser.setEmail("john@example.com");
        
        trimsDTOUser2 = new TrimsDTOUser();
        trimsDTOUser2.setId(2L);
        trimsDTOUser2.setName("Jane Doe");
        trimsDTOUser2.setEmail("jane@example.com");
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
        TrimsDTOUser user = trimsServiceUser.getTrimsUser(1L);
        
        // Assert
        assertEquals(trimsDTOUser, user);
        
        verify(trimsRepositoryUser).findById(1L);
    }
    
    @Test
    void shouldThrowNotFoundWhenUserDoesNotExist(){
        // Arrange
        when(trimsRepositoryUser.findById(1L)).thenReturn(Optional.empty());
        
        // Assert
        ResponseStatusException e = assertThrows(ResponseStatusException.class, () -> {
            // Act
           trimsServiceUser.getTrimsUser(1L);
        });
        
        // Assert
        assertEquals(HttpStatus.NOT_FOUND, e.getStatusCode());
        
        verify(trimsEntityMapperUser, never()).toDto(any(TrimsDBUser.class));
    }
    
    // THIS WOULD BE THE TEST:
    /* @Test
    void shouldReturnAllUsers(){
        // Arrange
        when(trimsRepositoryUser.findAll()).thenReturn(List.of(trimsDBUser, trimsDBUser2));
        when(trimsEntityMapperUser.toDto(List.of(trimsDBUser, trimsDBUser2))).thenReturn(List.of(trimsDTOUser, trimsDTOUser2));
    
        // Act
        List<TrimsDTOUser> users = trimsServiceUser.getAllTrimsUsers();
        
        // Assert
        assertEquals(List.of(trimsDTOUser, trimsDTOUser2), users);
        
    } */
   
    // IF THE SERVICE METHOD WAS:
    /* @Override
    @Transactional(readOnly = true)
    public List<TrimsDTOUser> getAllTrimsUsers() {
        return trimsEntityMapperUser.toDto(trimsRepositoryUser.findAll());
    } */
    
    @Test
    void shouldReturnAllUsers(){
        // Arrange
        when(trimsRepositoryUser.findAll()).thenReturn(List.of(trimsDBUser, trimsDBUser2));
        when(trimsEntityMapperUser.toDto(trimsDBUser)).thenReturn(trimsDTOUser);
        when(trimsEntityMapperUser.toDto(trimsDBUser2)).thenReturn(trimsDTOUser2);
    
        // Act
        List<TrimsDTOUser> users = trimsServiceUser.getAllTrimsUsers();
        
        // Assert
        assertEquals(List.of(trimsDTOUser, trimsDTOUser2), users);
        
        verify(trimsRepositoryUser).findAll();
        
    }
    
    @Test
    void shouldSaveUser(){
        // Arrange
        when(trimsRepositoryUser.existsByEmail("john@example.com")).thenReturn(false);
        when(trimsEntityMapperUser.toEntity(trimsDTOUser)).thenReturn(trimsDBUser);
        when(trimsRepositoryUser.save(trimsDBUser)).thenReturn(trimsDBUser);
        when(trimsEntityMapperUser.toDto(trimsDBUser)).thenReturn(trimsDTOUser);
        
        // Act
        TrimsDTOUser user = trimsServiceUser.saveTrimsUser(trimsDTOUser);
        
        // Assert
        assertEquals(trimsDTOUser, user);
        
        verify(trimsRepositoryUser).existsByEmail("john@example.com");
        verify(trimsEntityMapperUser).toDto(trimsDBUser);
        verify(trimsRepositoryUser).save(trimsDBUser);
        verify(trimsEntityMapperUser).toEntity(trimsDTOUser);
    }
    
    @Test
    void shouldThrowBadRequestWhenEmailIsMissing(){
        // Arrange
        trimsDTOUser.setEmail(null);
        
        // Assert
        ResponseStatusException e = assertThrows(ResponseStatusException.class, () -> {
            // Act
           trimsServiceUser.saveTrimsUser(trimsDTOUser);
        });
        
        // Assert
        assertEquals(HttpStatus.BAD_REQUEST, e.getStatusCode());
        
        verify(trimsRepositoryUser, never()).existsByEmail(any(String.class));
        verify(trimsEntityMapperUser, never()).toEntity(any(TrimsDTOUser.class));
        verify(trimsRepositoryUser, never()).save(any(TrimsDBUser.class));
        verify(trimsEntityMapperUser, never()).toDto(any(TrimsDBUser.class));
        
    }
    
    @Test
    void shouldThrowBadRequestWhenEmailIsBlank(){
        // Arrange
        trimsDTOUser.setEmail("   ");
        
        // Assert
        ResponseStatusException e = assertThrows(ResponseStatusException.class, () -> {
            // Act
           trimsServiceUser.saveTrimsUser(trimsDTOUser);
        });
        
        // Assert
        assertEquals(HttpStatus.BAD_REQUEST, e.getStatusCode());
        
        verify(trimsRepositoryUser, never()).existsByEmail(any(String.class));
        verify(trimsEntityMapperUser, never()).toEntity(any(TrimsDTOUser.class));
        verify(trimsRepositoryUser, never()).save(any(TrimsDBUser.class));
        verify(trimsEntityMapperUser, never()).toDto(any(TrimsDBUser.class));
        
    }
    
    @Test
    void shouldThrowConflictWhenEmailAlreadyExists(){
        // Arrange
        when(trimsRepositoryUser.existsByEmail("john@example.com")).thenReturn(true);
        
        // Assert
        ResponseStatusException e = assertThrows(ResponseStatusException.class, () -> {
           // Act
           trimsServiceUser.saveTrimsUser(trimsDTOUser); 
        });
        
        assertEquals(HttpStatus.CONFLICT, e.getStatusCode());
        
        verify(trimsRepositoryUser).existsByEmail("john@example.com");
        verify(trimsEntityMapperUser, never()).toEntity(any(TrimsDTOUser.class));
        verify(trimsRepositoryUser, never()).save(any(TrimsDBUser.class));
        verify(trimsEntityMapperUser, never()).toDto(any(TrimsDBUser.class));
    }
}
