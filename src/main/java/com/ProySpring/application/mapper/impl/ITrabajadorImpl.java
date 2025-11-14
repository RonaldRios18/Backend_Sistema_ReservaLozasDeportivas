package com.ProySpring.application.mapper.impl;

import com.ProySpring.application.mapper.ITrabajadorMapper;
import com.ProySpring.domain.model.estados.EstadoTrabajador;
import com.ProySpring.domain.model.personasAndAcceso.Persona;
import com.ProySpring.domain.model.personasAndAcceso.Trabajador;
import com.ProySpring.domain.model.reserva.Sede;
import com.ProySpring.web.dto.request.TrabajadorRequestDTO;
import com.ProySpring.web.dto.response.TrabajadorResponseDTO;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class ITrabajadorImpl implements ITrabajadorMapper {

    @Override
    public Trabajador toEntity(TrabajadorRequestDTO requestDTO, Sede sede, Persona persona) {
        return Trabajador.builder().cargo(requestDTO.getCargo()).fechaIngreso(LocalDate.now()).
                sueldoBase(requestDTO.getSueldoBase()).estadoTrabajador(EstadoTrabajador.ACTIVO).
                persona(persona).sedeT(sede).build();
    }

    @Override
    public TrabajadorResponseDTO toDTO(Trabajador trabajador) {
        return TrabajadorResponseDTO.builder().idTrabajador(trabajador.getIdTrabajador()).cargo(trabajador.getCargo()).fechaIngreso(trabajador.getFechaIngreso()).sueldoBase(trabajador.getSueldoBase()).estadoTrabajador(trabajador.getEstadoTrabajador()).
                codPersona(trabajador.getPersona().getIdPersona()).codSede(trabajador.
                getSedeT().getId()).nombreSede(trabajador.getSedeT().getNombre()).build();
    }
}
