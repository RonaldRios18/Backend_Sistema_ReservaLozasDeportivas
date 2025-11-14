package com.ProySpring.application.mapper.impl;

import com.ProySpring.application.mapper.IPagoMapper;
import com.ProySpring.domain.model.estados.EstadoPago;
import com.ProySpring.domain.model.reserva.MetodoDePago;
import com.ProySpring.domain.model.reserva.Pago;
import com.ProySpring.domain.model.reserva.Reserva;
import com.ProySpring.web.dto.request.reserva.PagoRequestDTO;
import com.ProySpring.web.dto.requestCreacionCliente.PagarMiReservaRequestDTO;
import com.ProySpring.web.dto.response.reserva.PagoResponseDTO;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class PagoMapperImpl implements IPagoMapper {
    @Override
    public Pago toEntity(PagoRequestDTO requestDTO, MetodoDePago metodoDePago, Reserva reserva) {
        return Pago.builder()
                .estadoPago(EstadoPago.PENDIENTE)
                .codigoTransaccion(requestDTO.getCodigoTransaccion())
                .fechaPago(LocalDate.now())
                .metodoDePago(metodoDePago)
                .reserva(reserva)
                .build();
    }

    @Override
    public PagoResponseDTO toDto(Pago pago) {
        return PagoResponseDTO.builder()
                .idPago(pago.getIdPago())
                .montoPago(pago.getMontoPago())
                .estadoPago(pago.getEstadoPago())
                .codigoTransaccion(pago.getCodigoTransaccion())
                .fechaPago(pago.getFechaPago())
                .idMetodoPago(pago.getMetodoDePago().getIdMetodoPago())
                .idReserva(pago.getReserva().getIdReserva())
                .build();
    }

    @Override
    public Pago toEntityMiPago(PagarMiReservaRequestDTO requestDTO, MetodoDePago metodoDePago, Reserva reserva) {
       return Pago.builder()
                .estadoPago(EstadoPago.PENDIENTE)
                .codigoTransaccion(requestDTO.getCodigoTransaccion())
                .fechaPago(LocalDate.now())
                .metodoDePago(metodoDePago)
                .reserva(reserva)
                .build();
    }

}