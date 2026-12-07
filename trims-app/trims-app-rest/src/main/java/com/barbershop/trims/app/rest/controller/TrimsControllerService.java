package com.barbershop.trims.app.rest.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.barbershop.trims.app.core.dto.TrimsDTOService;
import com.barbershop.trims.app.core.service.TrimsServiceServiceI;

@RestController
@RequestMapping("/trims-service")
public class TrimsControllerService {
    
    private final TrimsServiceServiceI trimsServiceService;
    
    public TrimsControllerService(TrimsServiceServiceI trimsServiceService) {
        this.trimsServiceService = trimsServiceService;
    }
    
    @GetMapping("/{id}")
    public TrimsDTOService getTrimsService(@PathVariable Long id) {
        return trimsServiceService.getTrimsService(id);
    }
    
    @GetMapping("/all")
    public List<TrimsDTOService> getAllTrimsServices() {
        
        return trimsServiceService.getAllTrimsServices();
    }
    
    @PatchMapping("/{id}")
    public TrimsDTOService updateTrimsService(@PathVariable Long id, @RequestBody TrimsDTOService trimsServiceDTO) {
        return trimsServiceService.updateTrimsService(id, trimsServiceDTO);
    }
    
    @PostMapping
    public TrimsDTOService saveTrimsService(@RequestBody TrimsDTOService trimsServiceDTO) {
        return trimsServiceService.saveTrimsService(trimsServiceDTO);
    }
}
