package com.ProySpring.application.mapper;

import com.ProySpring.domain.model.personasAndAcceso.Persona;
import com.ProySpring.domain.model.personasAndAcceso.Trabajador;
import com.ProySpring.domain.model.reserva.Sede;
import com.ProySpring.web.dto.request.TrabajadorRequestDTO;
import com.ProySpring.web.dto.response.TrabajadorResponseDTO;

public interface ITrabajadorMapper {
    Trabajador toEntity(TrabajadorRequestDTO requestDTO, Sede sede, Persona persona);
    TrabajadorResponseDTO toDTO(Trabajador trabajador);


}
