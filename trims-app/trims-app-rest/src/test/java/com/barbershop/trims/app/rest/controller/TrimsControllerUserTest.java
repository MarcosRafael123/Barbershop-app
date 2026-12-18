package com.barbershop.trims.app.rest.controller;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import com.barbershop.trims.app.core.dto.TrimsDTOUser;
import com.barbershop.trims.app.core.service.TrimsServiceUserI;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;

// NOTE: Spring's dependency injection mechanism injects the service automatically into the controller.

// @WebMvcTest -> creates a restricted context containing the MVC infrastructure and the controller we're testing. Creates a controller bean
@WebMvcTest(TrimsControllerUser.class)
public class TrimsControllerUserTest {
    
    private TrimsDTOUser trimsDTOUser;
    
    @BeforeEach 
    void setup() {
        trimsDTOUser = new TrimsDTOUser();
        trimsDTOUser.setId(1L);
        trimsDTOUser.setName("John Doe");
        trimsDTOUser.setEmail("john@example.com");
    }
    
    // @Autowired MockMvc → gives us the tool to simulate HTTP requests without starting a real HTTP server. 
    // It performs the request through Spring's MVC infrastructure inside the test process.
    @Autowired
    MockMvc mockMvc;
    
    @MockitoBean // @MockitoBean → provides the mocked service as a Spring bean. we don't use the actual service because we've already tested it in unit tests.
    private TrimsServiceUserI trimsServiceUser;
    
    @Test
    void shouldReturnUser() throws Exception{
        when(trimsServiceUser.getTrimsUser(1L)).thenReturn(trimsDTOUser);
        
        // Spring MVC is responsible for mapping the URL to the respective controller method based on the URL path and the HTTP method (GET, POST, etc.)
        mockMvc.perform(get("/trims-user/1"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.id").value(1L))
            .andExpect(jsonPath("$.name").value("John Doe"))
            .andExpect(jsonPath("$.email").value("john@example.com"));        
            
        verify(trimsServiceUser).getTrimsUser(1L);
    }
}
