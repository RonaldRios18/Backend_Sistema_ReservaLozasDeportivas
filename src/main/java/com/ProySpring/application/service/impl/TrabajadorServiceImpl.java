package com.ProySpring.application.service.impl;

import com.ProySpring.application.exception.ErrorNegocio;
import com.ProySpring.application.mapper.ITrabajadorMapper;
import com.ProySpring.application.service.ITrabajadorService;
import com.ProySpring.domain.model.personasAndAcceso.Persona;
import com.ProySpring.domain.model.personasAndAcceso.Trabajador;
import com.ProySpring.domain.model.reserva.Sede;
import com.ProySpring.domain.repository.Acceso.IPersonaRepository;
import com.ProySpring.domain.repository.Acceso.ITrabajadorRepository;
import com.ProySpring.domain.repository.reserva.ISedeRepository;
import com.ProySpring.web.dto.request.TrabajadorRequestDTO;
import com.ProySpring.web.dto.requestEstados.UpdateTrabajadorDTO;
import com.ProySpring.web.dto.response.TrabajadorResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
@RequiredArgsConstructor
public class TrabajadorServiceImpl implements ITrabajadorService {
    private final ITrabajadorMapper mapper;
    private  final ITrabajadorRepository repository;
    private final ISedeRepository sedeRepository;
    private final IPersonaRepository personaRepository;


    //ntemente permisoso de admin

    @Override
    public TrabajadorResponseDTO create(TrabajadorRequestDTO requestDTO) {
        Sede sede= sedeRepository.findById(requestDTO.getCodSede()).orElseThrow(()-> new ErrorNegocio("El codigo de sede no existe"));
        Persona persona=personaRepository.findById(requestDTO.getCodPpersona()).orElseThrow(()-> new ErrorNegocio("No se encontro el codigo de persona"));
       Trabajador trabajador= mapper.toEntity(requestDTO,sede,persona);
        return mapper.toDTO(repository.save(trabajador));
    }

    @Override
    public List<TrabajadorResponseDTO> lista() {
        return repository.findAll().stream().map(mapper::toDTO).toList();
    }

    @Override
    public TrabajadorResponseDTO cambiarEstadpSede(Long id, UpdateTrabajadorDTO updateTrabajadorDTO) {
        Trabajador trabajador=repository.findById(id).orElseThrow(()-> new ErrorNegocio("El codigo de trabajador no existe"));
        if(trabajador.getEstadoTrabajador().equals(updateTrabajadorDTO.getEstadoTrabajador())){
            throw  new ErrorNegocio("El estado que se puso es el mismo");
        }
trabajador.setEstadoTrabajador(updateTrabajadorDTO.getEstadoTrabajador());
        repository.save(trabajador);
        return mapper.toDTO(trabajador);
    }

    @Override
    public TrabajadorResponseDTO obtenerPorId(Long id) {
        Trabajador trabajador=repository.findById(id).orElseThrow(()-> new ErrorNegocio("No se encontro el ide del trabajador"));
        return mapper.toDTO(trabajador);
    }
}
