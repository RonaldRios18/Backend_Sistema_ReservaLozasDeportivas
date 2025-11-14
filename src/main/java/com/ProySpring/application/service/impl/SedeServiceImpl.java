package com.ProySpring.application.service.impl;

import com.ProySpring.application.exception.ErrorNegocio;
import com.ProySpring.application.mapper.ISedeMapper;
import com.ProySpring.application.service.ISedeService;
import com.ProySpring.domain.model.reserva.Sede;
import com.ProySpring.domain.repository.reserva.ISedeRepository;
import com.ProySpring.web.dto.request.reserva.SedeRequestDTO;
import com.ProySpring.web.dto.requestEstados.UpdateSedeDTO;
import com.ProySpring.web.dto.response.reserva.SedeResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
@RequiredArgsConstructor
public class SedeServiceImpl implements ISedeService {
    private final ISedeMapper mapper;
    private final ISedeRepository repository;

    @Override
    public SedeResponseDTO create(SedeRequestDTO requestDTO) {
        if (repository.existsByNombre(requestDTO.getNombre())) {
            throw new RuntimeException("Ya existe una sede con ese nombre");
        }

        Sede sede = mapper.toEntity(requestDTO);
        Sede sedeSaved = repository.save(sede);
        return mapper.toDTO(sedeSaved); // ← Sin campos, solo
    }

    @Override
    public List<SedeResponseDTO> lista() {
        return repository.findAll().stream().map(mapper::toDTO).toList();
    }

    @Override  //permiso del admin
    public SedeResponseDTO cambiarEstadpSede(Long id, UpdateSedeDTO updateSedeDTO) {
        Sede sede = repository.findById(id).orElseThrow(() -> new ErrorNegocio("No se encontro la sede"));
        if (sede.getEstado().equals(updateSedeDTO.getEstadoSede())) {
            throw new ErrorNegocio("El estado es el mismo");
        }
            sede.setEstado(updateSedeDTO.getEstadoSede());
        repository.save(sede);
        return mapper.toDTO(sede);
    }

    @Override
    public SedeResponseDTO obtenerPorId(Long id) {
        Sede sede=repository.findById(id).orElseThrow(()-> new ErrorNegocio("No se encontro una sede con ese id"));

        return mapper.toDTO(sede);
    }

}
