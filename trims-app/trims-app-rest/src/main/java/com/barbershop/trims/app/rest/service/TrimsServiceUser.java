package com.barbershop.trims.app.rest.service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.barbershop.trims.app.core.dto.TrimsDTOUser;
import com.barbershop.trims.app.core.mapper.TrimsEntityMapperI;
import com.barbershop.trims.app.core.service.TrimsServiceUserI;
import com.barbershop.trims.core.db.sql.persistence.domain.TrimsDBUser;
import com.barbershop.trims.core.db.sql.persistence.repository.TrimsRepositoryUser;

import org.springframework.transaction.annotation.Transactional;

@Service
public class TrimsServiceUser implements TrimsServiceUserI {

    private final TrimsRepositoryUser trimsRepositoryUser;
    private final TrimsEntityMapperI<TrimsDTOUser, TrimsDBUser> trimsEntityMapperUser;

    public TrimsServiceUser(
            TrimsRepositoryUser trimsRepositoryUser,
            TrimsEntityMapperI<TrimsDTOUser, TrimsDBUser> trimsEntityMapperUser) {
        this.trimsRepositoryUser = trimsRepositoryUser;
        this.trimsEntityMapperUser = trimsEntityMapperUser;
    }

    @Override
    @Transactional(readOnly = true)
    public TrimsDTOUser getTrimsUser(Long id) {
        TrimsDBUser user = findUserById(id);
        return trimsEntityMapperUser.toDto(user);
    }

    @Override
    @Transactional(readOnly = true)
    public List<TrimsDTOUser> getAllTrimsUsers() {
        return trimsRepositoryUser.findAll()
                .stream()
                .map(trimsEntityMapperUser::toDto)
                .toList();
    }

    @Override
    @Transactional
    public TrimsDTOUser updateTrimsUser(Long id, TrimsDTOUser trimsUserDTO) {
        TrimsDBUser user = findUserById(id);
        String newEmail = trimsUserDTO.getEmail();

        // A null email means “leave the existing email unchanged” for this PATCH.
        if (newEmail != null && !newEmail.equals(user.getEmail())
                && trimsRepositoryUser.existsByEmailAndIdNot(newEmail, id)) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT, "Email is already in use");
        }

        trimsEntityMapperUser.patchEntity(user, trimsUserDTO);
        return trimsEntityMapperUser.toDto(trimsRepositoryUser.save(user));
    }

    @Override
    @Transactional
    public TrimsDTOUser saveTrimsUser(TrimsDTOUser trimsUserDTO) {
        String email = trimsUserDTO.getEmail();

        if (email == null || email.isBlank()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Email is required");
        }

        if (trimsRepositoryUser.existsByEmail(email)) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT, "Email is already in use");
        }

        TrimsDBUser user = trimsEntityMapperUser.toEntity(trimsUserDTO);
        return trimsEntityMapperUser.toDto(trimsRepositoryUser.save(user));
    }
    
    private TrimsDBUser findUserById(Long id) {
        return trimsRepositoryUser.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "User not found: " + id));
    }
}
