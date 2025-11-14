package com.ProySpring.application.mapper;

import com.ProySpring.domain.model.reserva.Deporte;
import com.ProySpring.web.dto.request.DeporteRequestDTO;
import com.ProySpring.web.dto.response.DeporteResponseDTO;

public interface IDeporteMapper {
    Deporte toEntity(DeporteRequestDTO dto);
    DeporteResponseDTO toDTO(Deporte entity);
}
