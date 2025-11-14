package com.ProySpring.application.mapper.impl;

import com.ProySpring.application.mapper.ICampoMapper;
import com.ProySpring.domain.model.estados.EstadoCampo;
import com.ProySpring.domain.model.reserva.Campo;
import com.ProySpring.domain.model.reserva.Deporte;
import com.ProySpring.web.dto.request.reserva.CampoRequestDTO;
import com.ProySpring.web.dto.response.reserva.CampoResponseDTO;
import org.springframework.stereotype.Component;

@Component
public class CampoMapperImpl implements ICampoMapper {

    @Override
    public Campo toEntity(CampoRequestDTO requestDTO, Deporte deporte) {
        return Campo.builder()
                .nombre(requestDTO.getNombre())
                .descripcion(requestDTO.getDescripcion())
                .estadoCampo(EstadoCampo.DISPONIBLE)
                .precioHora(requestDTO.getPrecioHora())
                .deporte(deporte)
                .build();

    }



    @Override
    public CampoResponseDTO toDTO(Campo campo) {
        return CampoResponseDTO.builder()
                .idCampo(campo.getIdCampo())
                .nombre(campo.getNombre())
                .descripcion(campo.getDescripcion())
                .estadoCampo(campo.getEstadoCampo())
                .precioHora(campo.getPrecioHora())
                .idDeporte(campo.getDeporte().getIdDeporte())
                .build();
    }
}
