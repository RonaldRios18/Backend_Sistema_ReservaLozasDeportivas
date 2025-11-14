package com.ProySpring.application.mapper.impl;

import com.ProySpring.application.mapper.IReservaMapper;
import com.ProySpring.domain.model.estados.EstadoReserva;
import com.ProySpring.domain.model.personasAndAcceso.Cliente;
import com.ProySpring.domain.model.reserva.Campo;
import com.ProySpring.domain.model.reserva.Reserva;
import com.ProySpring.web.dto.request.reserva.ReservaRequestDTO;
import com.ProySpring.web.dto.requestCreacionCliente.CrearMiResevaRequestDTO;
import com.ProySpring.web.dto.response.reserva.ReservaResponseDTO;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class ReservaMapperImpl implements IReservaMapper {


    @Override
    public Reserva toEntity(ReservaRequestDTO requestDTO, Campo campo, Cliente cliente) {
        return Reserva.builder().estadoReserva(EstadoReserva.PENDIENTE).fechaEmitida(LocalDate.now()).
                fechaReserva(requestDTO.getFechaReserva()).horaInicio(requestDTO.getHoraInicio()).
                horaFin(requestDTO.getHoraFin()).sede(campo.getSede()).cliente(cliente).campo(campo).build();
    }

    @Override
    public ReservaResponseDTO toDTO(Reserva reserva) {
        return ReservaResponseDTO.builder().idReserva(reserva.getIdReserva()).fechaEmitida(reserva.getFechaEmitida())
                .fechaReserva(reserva.getFechaReserva()).horaInicio(reserva.getHoraInicio()).horaFin(reserva.getHoraFin())
                .estadoReserva(reserva.getEstadoReserva()).precioReserva(reserva.getPrecioReserva()).idCampo(reserva.getCampo().
                        getIdCampo()).idCliente(reserva.getCliente().getIdCliente()).precioReserva(reserva.getPrecioReserva()).
                idSede(reserva.getCampo().getSede().getId()).numeroDocumentoC(reserva.getCliente().getPersona().getNumeroDocumento()).
                nombreCliente(reserva.getCliente().getPersona().getNombres()).nombreSede(reserva.getSede().getNombre()).build();
    }

    @Override
    public Reserva toEntityMyR(CrearMiResevaRequestDTO requestDTO, Campo campo, Cliente cliente) {
       return Reserva.builder().estadoReserva(EstadoReserva.PENDIENTE).fechaEmitida(LocalDate.now()).
                fechaReserva(requestDTO.getFechaReserva()).horaInicio(requestDTO.getHoraInicio()).
                horaFin(requestDTO.getHoraFin()).sede(campo.getSede()).cliente(cliente).campo(campo).build();
    }
}
