package com.ProySpring.application.mapper.impl;

import com.ProySpring.application.mapper.IMetodoDePagoMapper;
import com.ProySpring.domain.model.reserva.MetodoDePago;
import com.ProySpring.web.dto.request.reserva.MetodoDePagoRequestDTO;
import com.ProySpring.web.dto.response.reserva.MetodoDePagoResponseDTO;
import org.springframework.stereotype.Component;

@Component
public class MetodoDePagoMapperImpl implements IMetodoDePagoMapper {
    @Override
    public MetodoDePago toEntity(MetodoDePagoRequestDTO requestDTO) {
        return MetodoDePago.builder()
                .nombreMetodo(requestDTO.getNombreMetodo())
                .estadoMetodoPago(requestDTO.getEstadoMetodoPago())
                .build();
    }

    @Override
    public MetodoDePagoResponseDTO toDTO(MetodoDePago entity) {
        return MetodoDePagoResponseDTO.builder()
                .idMetodoPago(entity.getIdMetodoPago())
                .nombreMetodo(entity.getNombreMetodo())
                .estadoMetodoPago(entity.getEstadoMetodoPago())
                .build();
    }

    @Override
    public void updateEntity(MetodoDePago entity, MetodoDePagoRequestDTO requestDTO) {
        entity.setNombreMetodo(requestDTO.getNombreMetodo());
        entity.setEstadoMetodoPago(requestDTO.getEstadoMetodoPago());
    }
}
