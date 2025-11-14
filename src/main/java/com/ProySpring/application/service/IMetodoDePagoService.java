package com.ProySpring.application.service;

import com.ProySpring.web.dto.request.reserva.MetodoDePagoRequestDTO;
import com.ProySpring.web.dto.requestEstados.UpdateMetodoPagoDTO;
import com.ProySpring.web.dto.response.reserva.MetodoDePagoResponseDTO;
import java.util.List;

public interface IMetodoDePagoService {
    MetodoDePagoResponseDTO create(MetodoDePagoRequestDTO requestDTO);
    MetodoDePagoResponseDTO update(Long id, MetodoDePagoRequestDTO requestDTO);
    MetodoDePagoResponseDTO getById(Long id);
    List<MetodoDePagoResponseDTO> list();
    void delete(Long id);
    MetodoDePagoResponseDTO actualizarMetodoPago(Long id, UpdateMetodoPagoDTO metodoPagoDTO);


}
