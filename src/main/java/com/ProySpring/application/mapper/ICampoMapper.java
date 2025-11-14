package com.ProySpring.application.mapper;

import com.ProySpring.domain.model.reserva.Campo;
import com.ProySpring.domain.model.reserva.Deporte;
import com.ProySpring.web.dto.request.reserva.CampoRequestDTO;
import com.ProySpring.web.dto.response.reserva.CampoResponseDTO;

public interface ICampoMapper {
    Campo toEntity(CampoRequestDTO requestDTO, Deporte deporte);
    CampoResponseDTO toDTO (Campo campo);
}
