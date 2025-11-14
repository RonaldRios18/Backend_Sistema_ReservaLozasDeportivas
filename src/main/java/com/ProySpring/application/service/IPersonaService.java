package com.ProySpring.application.service;

import com.ProySpring.web.dto.request.PersonaRequestDTO;
import com.ProySpring.web.dto.response.PersonaResponseDTO;

import java.util.List;

public interface IPersonaService {
    PersonaResponseDTO create(PersonaRequestDTO requestDTO);
    List<PersonaResponseDTO>lista();

}
