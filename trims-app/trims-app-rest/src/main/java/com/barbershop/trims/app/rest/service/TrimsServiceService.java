package com.barbershop.trims.app.rest.service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.barbershop.trims.app.core.dto.TrimsDTOService;
import com.barbershop.trims.app.core.mapper.TrimsEntityMapperI;
import com.barbershop.trims.app.core.service.TrimsServiceServiceI;
import com.barbershop.trims.core.db.sql.persistence.domain.TrimsDBService;
import com.barbershop.trims.core.db.sql.persistence.repository.TrimsRepositoryService;

@Service
public class TrimsServiceService implements TrimsServiceServiceI {

    private final TrimsRepositoryService trimsRepositoryService;
    private final TrimsEntityMapperI<TrimsDTOService, TrimsDBService> trimsEntityMapperService;

    public TrimsServiceService(
            TrimsRepositoryService trimsRepositoryService,
            TrimsEntityMapperI<TrimsDTOService, TrimsDBService> trimsEntityMapperService) {
        this.trimsRepositoryService = trimsRepositoryService;
        this.trimsEntityMapperService = trimsEntityMapperService;
    }

    @Override
    @Transactional(readOnly = true)
    public TrimsDTOService getTrimsService(Long id) {
        return trimsEntityMapperService.toDto(findServiceById(id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<TrimsDTOService> getAllTrimsServices() {
        return trimsRepositoryService.findAll()
                .stream()
                .map(trimsEntityMapperService::toDto)
                .toList();
    }

    @Override
    @Transactional
    public TrimsDTOService updateTrimsService(
            Long id, TrimsDTOService trimsServiceDTO) {

        TrimsDBService service = findServiceById(id);
        String newName = trimsServiceDTO.getName();

        // A null name means “leave the existing name unchanged” for this PATCH.
        if (newName != null
                && !newName.equals(service.getName())
                && trimsRepositoryService.existsByNameAndIdNot(newName, id)) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT, "A service with that name already exists");
        }

        trimsEntityMapperService.patchEntity(service, trimsServiceDTO);
        return trimsEntityMapperService.toDto(
                trimsRepositoryService.save(service));
    }

    @Override
    @Transactional
    public TrimsDTOService saveTrimsService(TrimsDTOService trimsServiceDTO) {
        String name = trimsServiceDTO.getName();

        if (name == null || name.isBlank()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Service name is required");
        }

        if (trimsRepositoryService.existsByName(name)) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT, "A service with that name already exists");
        }

        TrimsDBService service = trimsEntityMapperService.toEntity(trimsServiceDTO);
        return trimsEntityMapperService.toDto(
                trimsRepositoryService.save(service));
    }

    private TrimsDBService findServiceById(Long id) {
        return trimsRepositoryService.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Service not found: " + id));
    }
}
