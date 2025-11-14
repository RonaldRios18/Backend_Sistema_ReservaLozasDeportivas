package com.ProySpring.application.service;

import com.ProySpring.web.dto.request.DeporteRequestDTO;
import com.ProySpring.web.dto.response.DeporteResponseDTO;

import java.util.List;

public interface IDeporteService {
    DeporteResponseDTO registrar(DeporteRequestDTO dto);
    DeporteResponseDTO actualizar(Long id, DeporteRequestDTO dto);
    void eliminar(Long id);
    DeporteResponseDTO obtenerPorId(Long id);
    List<DeporteResponseDTO> listarTodos();
}
