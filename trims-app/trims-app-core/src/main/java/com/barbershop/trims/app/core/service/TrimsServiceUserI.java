package com.barbershop.trims.app.core.service;

import java.util.List;

import com.barbershop.trims.app.core.dto.TrimsDTOUser;

public interface TrimsServiceUserI {
    TrimsDTOUser getTrimsUser(Long id);
    List<TrimsDTOUser> getAllTrimsUsers();
    TrimsDTOUser updateTrimsUser(Long id, TrimsDTOUser trimsUserDTO);
    TrimsDTOUser saveTrimsUser(TrimsDTOUser trimsUserDTO);
}
