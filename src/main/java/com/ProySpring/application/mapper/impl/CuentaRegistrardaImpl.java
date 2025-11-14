package com.ProySpring.application.mapper.impl;

import com.ProySpring.application.mapper.IRegistraClienteMapper;
import com.ProySpring.domain.model.personasAndAcceso.Cliente;
import com.ProySpring.domain.model.personasAndAcceso.Persona;
import com.ProySpring.domain.model.personasAndAcceso.RolSystem;
import com.ProySpring.domain.model.personasAndAcceso.UserSystem;
import com.ProySpring.web.dto.requestCreacionCliente.CuentaClienteRequestDTO;
import com.ProySpring.web.dto.requestCreacionCliente.CuentaClienteResponseDTO;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.Set;
@Component
public class CuentaRegistrardaImpl implements IRegistraClienteMapper {
    @Override
    public UserSystem toUsuarioEntity(CuentaClienteRequestDTO requestDTO, RolSystem rol) {
        return UserSystem.builder().userName(requestDTO.getUsername()).
                password(requestDTO.getPassword()).fechaCreacion(LocalDate.now()).roles(Set.of(rol)).build();
    }
    @Override
    public Persona toPersonaEntity(CuentaClienteRequestDTO requestDTO, UserSystem usuario) {
        return Persona.builder().nombres(requestDTO.getNombres()).apellidos(requestDTO.getApellidos()).
                telefono(requestDTO.getTelefono()).tipoDocumento(requestDTO.getTipoDocumento()).
                numeroDocumento(requestDTO.getNumeroDocumento()).email(requestDTO.getEmail()).
                fechaNacimiento(requestDTO.getFechaNacimiento()).direccion(requestDTO.getDireccion()).usuario(usuario).build();
    }

    @Override
    public Cliente toClienteEntity(Persona persona) {
        return Cliente.builder().persona(persona).build();
    }




}
