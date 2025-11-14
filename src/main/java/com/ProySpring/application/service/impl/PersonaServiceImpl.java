package com.ProySpring.application.service.impl;

import com.ProySpring.application.mapper.IPersonaMapper;
import com.ProySpring.application.service.IPersonaService;
import com.ProySpring.domain.model.personasAndAcceso.Persona;
import com.ProySpring.domain.model.personasAndAcceso.UserSystem;
import com.ProySpring.domain.repository.Acceso.IPersonaRepository;
import com.ProySpring.domain.repository.Acceso.IUserSystemRepository;
import com.ProySpring.web.dto.request.PersonaRequestDTO;
import com.ProySpring.web.dto.response.PersonaResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PersonaServiceImpl implements IPersonaService {
    private final IPersonaMapper mapper;
    private final IPersonaRepository repository;
    private final IUserSystemRepository userSystemRepository;

    @Override
    public PersonaResponseDTO create(PersonaRequestDTO requestDTO) {
        UserSystem user=userSystemRepository.findById(requestDTO.getCodUsuario()).orElseThrow();
Persona persona=mapper.toEntity(requestDTO,user);

        return mapper.toDTO(repository.save(persona));
    }

    @Override
    public List<PersonaResponseDTO> lista() {
        return repository.findAll().stream().map(mapper::toDTO).toList();
    }
}
