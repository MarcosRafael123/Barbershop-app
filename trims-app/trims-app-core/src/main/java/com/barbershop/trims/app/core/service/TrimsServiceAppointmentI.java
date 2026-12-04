package com.barbershop.trims.app.core.service;

import java.util.List;

import com.barbershop.trims.app.core.dto.TrimsDTOAppointment;

public interface TrimsServiceAppointmentI {
    TrimsDTOAppointment getTrimsAppointment(Long id);
    List<TrimsDTOAppointment> getAllTrimsAppointments();
    TrimsDTOAppointment updateTrimsAppointment(Long id, TrimsDTOAppointment appointmentDTO);
    TrimsDTOAppointment saveTrimsAppointment(TrimsDTOAppointment appointmentDTO);
}
