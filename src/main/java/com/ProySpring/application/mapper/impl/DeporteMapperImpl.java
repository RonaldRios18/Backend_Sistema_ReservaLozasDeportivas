package com.ProySpring.application.mapper.impl;

import com.ProySpring.application.mapper.IDeporteMapper;
import com.ProySpring.domain.model.reserva.Deporte;
import com.ProySpring.web.dto.request.DeporteRequestDTO;
import com.ProySpring.web.dto.response.DeporteResponseDTO;
import org.springframework.stereotype.Component;

@Component
public class DeporteMapperImpl implements IDeporteMapper {

    @Override
    public Deporte toEntity(DeporteRequestDTO dto) {
        return Deporte.builder()
                .nombreDeporte(dto.getNombreDeporte())
                .build();
    }

    @Override
    public DeporteResponseDTO toDTO(Deporte entity) {
        return DeporteResponseDTO.builder()
                .idDeporte(entity.getIdDeporte())
                .nombreDeporte(entity.getNombreDeporte())
                .build();
    }
}
