package com.ProySpring.application.service;

import com.ProySpring.web.dto.request.reserva.CampoRequestDTO;
import com.ProySpring.web.dto.requestEstados.UpdateCampoDTO;
import com.ProySpring.web.dto.response.reserva.CampoResponseDTO;

import java.util.List;

public interface ICampoService {
    CampoResponseDTO create(CampoRequestDTO requestDTO);
    List<CampoResponseDTO>lista();
    CampoResponseDTO actualizarestadoCampo(Long id, UpdateCampoDTO updateCampoDTO);
List<CampoResponseDTO>listadoPorSede(Long id);
}
