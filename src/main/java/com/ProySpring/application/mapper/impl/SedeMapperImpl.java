package com.ProySpring.application.mapper.impl;

import com.ProySpring.application.mapper.ISedeMapper;
import com.ProySpring.domain.model.estados.EstadoSede;
import com.ProySpring.domain.model.reserva.Sede;
import com.ProySpring.web.dto.request.reserva.SedeRequestDTO;
import com.ProySpring.web.dto.response.reserva.SedeResponseDTO;
import org.springframework.stereotype.Component;

@Component
public class SedeMapperImpl implements ISedeMapper {
    @Override
    public Sede toEntity(SedeRequestDTO requestDTO) {
        return Sede.builder().nombre(requestDTO.getNombre()).telefono(requestDTO.getTelefono()).
                direccion(requestDTO.getDireccion()).estado(EstadoSede.ACTIVA).build();
    }

    @Override
    public SedeResponseDTO toDTO(Sede sede) {
        return SedeResponseDTO.builder().id(sede.getId()).nombre(sede.getNombre()).direccion(sede.getDireccion())
                .estado(sede.getEstado()).telefono(sede.getTelefono()).build();
    }
}
