package com.barbershop.trims.app.rest.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.barbershop.trims.app.core.dto.TrimsDTOAppointment;
import com.barbershop.trims.app.core.service.TrimsServiceAppointmentI;

@RestController
@RequestMapping("/trims-appointment")
public class TrimsControllerAppointment {
    
    private final TrimsServiceAppointmentI trimsServiceAppointment;
    
    public TrimsControllerAppointment(TrimsServiceAppointmentI trimsServiceAppointment) {
        this.trimsServiceAppointment = trimsServiceAppointment;
    }
    
    @GetMapping("/{id}")
    public TrimsDTOAppointment getTrimsAppointment(@PathVariable Long id) {
        return trimsServiceAppointment.getTrimsAppointment(id);
    }
    
    @GetMapping("/all")
    public List<TrimsDTOAppointment> getAllTrimsAppointments() {
        
        return trimsServiceAppointment.getAllTrimsAppointments();
    }
    
    @PatchMapping("/{id}")
    public TrimsDTOAppointment updateTrimsAppointment(@PathVariable Long id, @RequestBody TrimsDTOAppointment trimsAppointmentDTO) {
        return trimsServiceAppointment.updateTrimsAppointment(id, trimsAppointmentDTO);
    }
    
    @PostMapping
    public TrimsDTOAppointment saveTrimsAppointment(@RequestBody TrimsDTOAppointment trimsAppointmentDTO) {
        return trimsServiceAppointment.saveTrimsAppointment(trimsAppointmentDTO);
    }
    
}
