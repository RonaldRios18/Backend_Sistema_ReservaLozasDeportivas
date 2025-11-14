package com.ProySpring.application.mapper;

import com.ProySpring.domain.model.reserva.MetodoDePago;
import com.ProySpring.domain.model.reserva.Pago;
import com.ProySpring.domain.model.reserva.Reserva;
import com.ProySpring.web.dto.request.reserva.PagoRequestDTO;
import com.ProySpring.web.dto.requestCreacionCliente.PagarMiReservaRequestDTO;
import com.ProySpring.web.dto.response.reserva.PagoResponseDTO;

public interface IPagoMapper {
    Pago toEntity(PagoRequestDTO requestDTO, MetodoDePago metodoDePago, Reserva reserva);
    PagoResponseDTO toDto(Pago pago);
    Pago toEntityMiPago(PagarMiReservaRequestDTO requestDTO,MetodoDePago metodoDePago,Reserva reserva);
}
