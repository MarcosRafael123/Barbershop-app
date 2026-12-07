package com.barbershop.trims.app.core.service;

import java.util.List;

import com.barbershop.trims.app.core.dto.TrimsDTOService;

public interface TrimsServiceServiceI {
    TrimsDTOService getTrimsService(Long id);
    List<TrimsDTOService> getAllTrimsServices();
    TrimsDTOService updateTrimsService(Long id, TrimsDTOService trimsServiceDTO);
    TrimsDTOService saveTrimsService(TrimsDTOService trimsServiceDTO);
}
