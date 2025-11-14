package com.ProySpring.application.service;

import com.ProySpring.web.dto.request.TrabajadorRequestDTO;
import com.ProySpring.web.dto.request.reserva.SedeRequestDTO;
import com.ProySpring.web.dto.requestEstados.UpdateSedeDTO;
import com.ProySpring.web.dto.requestEstados.UpdateTrabajadorDTO;
import com.ProySpring.web.dto.response.TrabajadorResponseDTO;
import com.ProySpring.web.dto.response.reserva.SedeResponseDTO;

import java.util.List;

public interface ITrabajadorService {
    TrabajadorResponseDTO create(TrabajadorRequestDTO requestDTO);
    List<TrabajadorResponseDTO> lista();
    TrabajadorResponseDTO cambiarEstadpSede(Long id, UpdateTrabajadorDTO updateTrabajadorDTO);
TrabajadorResponseDTO obtenerPorId(Long id);


}
