package com.ProySpring.application.mapper;

import com.ProySpring.domain.model.personasAndAcceso.Cliente;
import com.ProySpring.domain.model.reserva.Campo;
import com.ProySpring.domain.model.reserva.Reserva;
import com.ProySpring.web.dto.request.reserva.ReservaRequestDTO;
import com.ProySpring.web.dto.requestCreacionCliente.CrearMiResevaRequestDTO;
import com.ProySpring.web.dto.response.reserva.ReservaResponseDTO;

public interface IReservaMapper {
    Reserva toEntity(ReservaRequestDTO requestDTO, Campo campo, Cliente cliente);
    ReservaResponseDTO toDTO(Reserva reserva);
  Reserva toEntityMyR(CrearMiResevaRequestDTO requestDTO, Campo campo, Cliente cliente);
}
