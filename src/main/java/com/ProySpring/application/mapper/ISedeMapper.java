package com.ProySpring.application.mapper;

import com.ProySpring.domain.model.reserva.Sede;
import com.ProySpring.web.dto.request.reserva.SedeRequestDTO;
import com.ProySpring.web.dto.response.reserva.SedeResponseDTO;

public interface ISedeMapper {
    Sede toEntity(SedeRequestDTO requestDTO);
    SedeResponseDTO toDTO(Sede sede);
}
