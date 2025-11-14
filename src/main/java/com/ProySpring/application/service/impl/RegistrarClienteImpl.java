package com.ProySpring.application.service.impl;

import com.ProySpring.application.exception.ErrorNegocio;
import com.ProySpring.application.mapper.IPersonaMapper;
import com.ProySpring.application.mapper.IRegistraClienteMapper;
import com.ProySpring.application.service.ICrearClienteService;
import com.ProySpring.domain.model.personasAndAcceso.Cliente;
import com.ProySpring.domain.model.personasAndAcceso.Persona;
import com.ProySpring.domain.model.personasAndAcceso.RolSystem;
import com.ProySpring.domain.model.personasAndAcceso.UserSystem;
import com.ProySpring.domain.repository.Acceso.IClienteRepository;
import com.ProySpring.domain.repository.Acceso.IPersonaRepository;
import com.ProySpring.domain.repository.Acceso.IRoleSystemRepository;
import com.ProySpring.domain.repository.Acceso.IUserSystemRepository;
import com.ProySpring.web.dto.requestCreacionCliente.CuentaClienteRequestDTO;
import com.ProySpring.web.dto.response.PersonaResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.autoconfigure.liquibase.LiquibaseProperties;
import org.springframework.security.core.userdetails.User;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RegistrarClienteImpl implements ICrearClienteService {
    private final IPersonaRepository personaRepository;
    private final IUserSystemRepository userSystemRepository;
    private final IRoleSystemRepository rolSystemRepository;
    private final IClienteRepository clienteRepository;
    private final IRegistraClienteMapper mapper;
    private  final IPersonaMapper personaMapper;
    @Override
    public PersonaResponseDTO crearCuentaCliente(CuentaClienteRequestDTO requestDTO) {

        // Verificar si el username YA EXISTE (debería fallar si existe)
        if (userSystemRepository.existsByUserName(requestDTO.getUsername())) {
            throw new ErrorNegocio("El nombre de usuario ya está registrado");
        }

        // Verificar si el número de documento o email YA EXISTEN
        if (personaRepository.existsByNumeroDocumento(requestDTO.getNumeroDocumento())) {
            throw new ErrorNegocio("El número de documento ya está registrado");
        }

        if (personaRepository.existsByEmail(requestDTO.getEmail())) {
            throw new ErrorNegocio("El email ya está registrado");
        }

        // Se obtiene el rol CLIENTE
RolSystem rolSystem=rolSystemRepository.findById(2L).orElseThrow();
        // Creamos usuario
        UserSystem usuario = mapper.toUsuarioEntity(requestDTO,rolSystem);
        UserSystem usuarioGuardado = userSystemRepository.save(usuario);

        // Creamos persona
        Persona persona1 = mapper.toPersonaEntity(requestDTO, usuarioGuardado);
        Persona personaGuardada = personaRepository.save(persona1);

        // Creamos cliente
        Cliente cliente = mapper.toClienteEntity(personaGuardada);
        clienteRepository.save(cliente);

        return personaMapper.toDTO(personaGuardada);
    }





}
