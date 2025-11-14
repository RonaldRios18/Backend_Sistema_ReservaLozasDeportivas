package com.ProySpring.application.mapper.impl;

import com.ProySpring.application.mapper.IPersonaMapper;
import com.ProySpring.domain.model.personasAndAcceso.Persona;
import com.ProySpring.domain.model.personasAndAcceso.UserSystem;
import com.ProySpring.web.dto.request.PersonaRequestDTO;
import com.ProySpring.web.dto.response.PersonaResponseDTO;
import org.springframework.stereotype.Component;

@Component
public class PersonaMapperImpl implements IPersonaMapper {


    @Override
    public Persona toEntity(PersonaRequestDTO requestDTO, UserSystem user) {
        return Persona.builder().nombres(requestDTO.getNombres()).apellidos(requestDTO.getApellidos()).
                telefono(requestDTO.getTelefono()).tipoDocumento(requestDTO.getTipoDocumento()).
                numeroDocumento(requestDTO.getNumeroDocumento()).email(requestDTO.getEmail()).
                fechaNacimiento(requestDTO.getFechaNacimiento()).direccion(requestDTO.getDireccion()).usuario(user).build();
    }

    @Override
    public PersonaResponseDTO toDTO(Persona persona) {
        return PersonaResponseDTO.builder().idPersona(persona.getIdPersona()).nombres(persona.getNombres())
                .apellidos(persona.getApellidos()).telefono(persona.getTelefono()).tipoDocumento(persona.getTipoDocumento())
                .numeroDocumento(persona.getNumeroDocumento()).email(persona.getEmail()).codUsuario(persona.getUsuario().getIdUsuario()).build();
    }
}
