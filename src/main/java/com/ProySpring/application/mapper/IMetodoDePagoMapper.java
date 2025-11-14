package com.ProySpring.application.mapper;

import com.ProySpring.domain.model.reserva.MetodoDePago;
import com.ProySpring.web.dto.request.reserva.MetodoDePagoRequestDTO;
import com.ProySpring.web.dto.response.reserva.MetodoDePagoResponseDTO;

public interface IMetodoDePagoMapper {
    MetodoDePago toEntity(MetodoDePagoRequestDTO requestDTO);
    MetodoDePagoResponseDTO toDTO(MetodoDePago entity);
    void updateEntity(MetodoDePago entity, MetodoDePagoRequestDTO requestDTO);
}
