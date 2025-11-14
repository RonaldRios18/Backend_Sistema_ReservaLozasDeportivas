package com.ProySpring.application.mapper;

import com.ProySpring.domain.model.personasAndAcceso.Persona;
import com.ProySpring.domain.model.personasAndAcceso.UserSystem;
import com.ProySpring.web.dto.request.PersonaRequestDTO;
import com.ProySpring.web.dto.response.PersonaResponseDTO;

public interface IPersonaMapper {
    Persona toEntity(PersonaRequestDTO requestDTO, UserSystem user);
    PersonaResponseDTO toDTO(Persona persona);

}
