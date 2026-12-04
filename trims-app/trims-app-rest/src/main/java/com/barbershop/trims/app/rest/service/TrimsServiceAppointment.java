package com.barbershop.trims.app.rest.service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.barbershop.trims.app.core.dto.TrimsDTOAppointment;
import com.barbershop.trims.app.core.mapper.TrimsEntityMapperI;
import com.barbershop.trims.app.core.service.TrimsServiceAppointmentI;
import com.barbershop.trims.core.db.sql.persistence.domain.TrimsDBAppointment;
import com.barbershop.trims.core.db.sql.persistence.domain.TrimsDBService;
import com.barbershop.trims.core.db.sql.persistence.domain.TrimsDBUser;
import com.barbershop.trims.core.db.sql.persistence.repository.TrimsRepositoryAppointment;
import com.barbershop.trims.core.db.sql.persistence.repository.TrimsRepositoryService;
import com.barbershop.trims.core.db.sql.persistence.repository.TrimsRepositoryUser;

@Service
public class TrimsServiceAppointment implements TrimsServiceAppointmentI {

    private final TrimsRepositoryAppointment trimsRepositoryAppointment;
    private final TrimsRepositoryUser trimsRepositoryUser;
    private final TrimsRepositoryService trimsRepositoryService;
    private final TrimsEntityMapperI<TrimsDTOAppointment, TrimsDBAppointment> trimsEntityMapperAppointment;

    public TrimsServiceAppointment(
            TrimsRepositoryAppointment trimsRepositoryAppointment,
            TrimsRepositoryUser trimsRepositoryUser,
            TrimsRepositoryService trimsRepositoryService,
            TrimsEntityMapperI<TrimsDTOAppointment, TrimsDBAppointment> trimsEntityMapperAppointment) {
        this.trimsRepositoryAppointment = trimsRepositoryAppointment;
        this.trimsRepositoryUser = trimsRepositoryUser;
        this.trimsRepositoryService = trimsRepositoryService;
        this.trimsEntityMapperAppointment = trimsEntityMapperAppointment;
    }

    @Override
    @Transactional(readOnly = true)
    public TrimsDTOAppointment getTrimsAppointment(Long id) {
        return trimsEntityMapperAppointment.toDto(findAppointmentById(id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<TrimsDTOAppointment> getAllTrimsAppointments() {
        return trimsRepositoryAppointment.findAll()
                .stream()
                .map(trimsEntityMapperAppointment::toDto)
                .toList();
    }
    
    @Override
    @Transactional
    public TrimsDTOAppointment updateTrimsAppointment(
            Long id, TrimsDTOAppointment appointmentDTO) {

        TrimsDBAppointment appointment = findAppointmentById(id);

        // Null values are treated as unchanged for PATCH.
        trimsEntityMapperAppointment.patchEntity(appointment, appointmentDTO);

        Long userId = getUserId(appointmentDTO);
        if (userId != null) {
            appointment.setUser(findUserById(userId));
        }

        Long serviceId = getServiceId(appointmentDTO);
        if (serviceId != null) {
            appointment.setService(findServiceById(serviceId));
        }

        return trimsEntityMapperAppointment.toDto(trimsRepositoryAppointment.save(appointment));
    }

    @Override
    @Transactional
    public TrimsDTOAppointment saveTrimsAppointment(
            TrimsDTOAppointment appointmentDTO) {

        if (appointmentDTO.getAppointmentDateTime() == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Appointment date and time are required");
        }

        Long userId = getUserId(appointmentDTO);
        Long serviceId = getServiceId(appointmentDTO);

        if (userId == null || serviceId == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Both userId and serviceId are required");
        }

        TrimsDBAppointment appointment = trimsEntityMapperAppointment.toEntity(appointmentDTO);
        appointment.setUser(findUserById(userId));
        appointment.setService(findServiceById(serviceId));

        return trimsEntityMapperAppointment.toDto(trimsRepositoryAppointment.save(appointment));
    }

    private TrimsDBAppointment findAppointmentById(Long id) {
        return trimsRepositoryAppointment.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Appointment not found: " + id));
    }

    private TrimsDBUser findUserById(Long id) {
        return trimsRepositoryUser.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "User not found: " + id));
    }

    private TrimsDBService findServiceById(Long id) {
        return trimsRepositoryService.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Service not found: " + id));
    }

    private Long getUserId(TrimsDTOAppointment appointmentDTO) {
        if (appointmentDTO.getUserId() != null) {
            return appointmentDTO.getUserId();
        }
        return appointmentDTO.getUserDTO() == null
                ? null
                : appointmentDTO.getUserDTO().getId();
    }

    private Long getServiceId(TrimsDTOAppointment appointmentDTO) {
        if (appointmentDTO.getServiceId() != null) {
            return appointmentDTO.getServiceId();
        }
        return appointmentDTO.getServiceDTO() == null
                ? null
                : appointmentDTO.getServiceDTO().getId();
    }
}
