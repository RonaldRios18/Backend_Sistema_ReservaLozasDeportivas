package com.ProySpring.application.service;

import com.ProySpring.web.dto.request.reserva.ReservaRequestDTO;
import com.ProySpring.web.dto.requestCreacionCliente.CrearMiResevaRequestDTO;
import com.ProySpring.web.dto.requestEstados.UpdateReservaDTO;
import com.ProySpring.web.dto.response.reserva.ReservaResponseDTO;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;

import java.util.List;


public interface IReservaService {
ReservaResponseDTO create(ReservaRequestDTO requestDTO);
List<ReservaResponseDTO>lista();


    ReservaResponseDTO findById(Long idReserva);
    ReservaResponseDTO update(Long idReserva, ReservaRequestDTO requestDTO);
    void deleteByCliente(Long idReserva, String username);  // Elimina solo si es suya
    void deleteByAdmin(Long idReserva);  // Admin puede eliminar cualquier reserva
    List<ReservaResponseDTO> verMisReservas();

ReservaResponseDTO cambiarEstadpReserva(Long id, UpdateReservaDTO updateReservaDTO);


//metodos para recepcionista

List<ReservaResponseDTO>listaporCliente(Long codClie);


//tareas para recepcionista
List<ReservaResponseDTO>listaporSede(Long codSede);
List<ReservaResponseDTO>listaReservasHoy(Long codSede);


ReservaResponseDTO crearMiReserva(CrearMiResevaRequestDTO requestDTO);



}
