package com.ProySpring.application.service;

import com.ProySpring.web.dto.requestCreacionCliente.CuentaClienteRequestDTO;
import com.ProySpring.web.dto.response.PersonaResponseDTO;

public interface ICrearClienteService {
    public PersonaResponseDTO crearCuentaCliente(CuentaClienteRequestDTO requestDTO);

}
