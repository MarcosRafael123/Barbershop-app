package com.barbershop.trims.app.rest.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.barbershop.trims.app.core.dto.TrimsDTOUser;
import com.barbershop.trims.app.core.service.TrimsServiceUserI;

@RestController
@RequestMapping("/trims-user")
public class TrimsControllerUser {
    
    private final TrimsServiceUserI trimsServiceUser;
    
    public TrimsControllerUser(TrimsServiceUserI trimsServiceUser) {
        this.trimsServiceUser = trimsServiceUser;
    }
    
    @GetMapping("/{id}")
    public TrimsDTOUser getTrimsUser(@PathVariable Long id) {
        return trimsServiceUser.getTrimsUser(id);
    }
    
    @GetMapping("/all")
    public List<TrimsDTOUser> getAllTrimsUsers() {
        
        return trimsServiceUser.getAllTrimsUsers();
    }
    
    @PatchMapping("/{id}")
    public TrimsDTOUser updateTrimsUser(@PathVariable Long id, @RequestBody TrimsDTOUser trimsUserDTO) {
        return trimsServiceUser.updateTrimsUser(id, trimsUserDTO);
    }
    
    @PostMapping
    public TrimsDTOUser saveTrimsUser(@RequestBody TrimsDTOUser trimsUserDTO) {
        return trimsServiceUser.saveTrimsUser(trimsUserDTO);
    }
}
