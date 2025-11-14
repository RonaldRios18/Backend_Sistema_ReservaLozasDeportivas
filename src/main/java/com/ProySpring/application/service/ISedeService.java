package com.ProySpring.application.service;

import com.ProySpring.domain.model.reserva.Sede;
import com.ProySpring.web.dto.request.reserva.SedeRequestDTO;
import com.ProySpring.web.dto.requestEstados.UpdateReservaDTO;
import com.ProySpring.web.dto.requestEstados.UpdateSedeDTO;
import com.ProySpring.web.dto.response.reserva.ReservaResponseDTO;
import com.ProySpring.web.dto.response.reserva.SedeResponseDTO;

import java.util.List;

public interface ISedeService {
    SedeResponseDTO create(SedeRequestDTO requestDTO);
    List<SedeResponseDTO>lista();
    SedeResponseDTO cambiarEstadpSede(Long id, UpdateSedeDTO updateSedeDTO);
    SedeResponseDTO obtenerPorId(Long id);
}
