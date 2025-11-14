package com.ProySpring.application.mapper;

import com.ProySpring.domain.model.personasAndAcceso.Cliente;
import com.ProySpring.domain.model.personasAndAcceso.Persona;
import com.ProySpring.domain.model.personasAndAcceso.RolSystem;
import com.ProySpring.domain.model.personasAndAcceso.UserSystem;
import com.ProySpring.web.dto.requestCreacionCliente.CuentaClienteRequestDTO;
import com.ProySpring.web.dto.requestCreacionCliente.CuentaClienteResponseDTO;

public interface IRegistraClienteMapper {
    UserSystem toUsuarioEntity(CuentaClienteRequestDTO requestDTO, RolSystem rol);
    Persona toPersonaEntity(CuentaClienteRequestDTO requestDTO, UserSystem usuario);
    Cliente toClienteEntity(Persona persona);

}
