package com.ProySpring.application.service;

import com.ProySpring.web.dto.request.reserva.PagoRequestDTO;
import com.ProySpring.web.dto.requestCreacionCliente.PagarMiReservaRequestDTO;
import com.ProySpring.web.dto.requestEstados.UpdatePagoDTO;
import com.ProySpring.web.dto.response.reserva.PagoResponseDTO;

import java.util.List;

public interface IPagoService {
    PagoResponseDTO create(PagoRequestDTO requestDTO);
    List<PagoResponseDTO>lista();
    PagoResponseDTO actualizarEstadoPago(Long id, UpdatePagoDTO updatePagoDTO);
    PagoResponseDTO obtenerPorId(Long id);
    List<PagoResponseDTO>verMisPagosCli();
PagoResponseDTO createMiPago(PagarMiReservaRequestDTO requestDTO);

}
