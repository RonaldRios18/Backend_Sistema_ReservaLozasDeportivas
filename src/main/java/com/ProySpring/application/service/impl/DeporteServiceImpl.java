package com.ProySpring.application.service.impl;

import com.ProySpring.application.mapper.IDeporteMapper;
import com.ProySpring.application.service.IDeporteService;
import com.ProySpring.domain.model.reserva.Deporte;
import com.ProySpring.domain.repository.reserva.IDeporteRepository;
import com.ProySpring.web.dto.request.DeporteRequestDTO;
import com.ProySpring.web.dto.response.DeporteResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DeporteServiceImpl implements IDeporteService {

    private final IDeporteRepository deporteRepository;
    private final IDeporteMapper deporteMapper;

    @Override
    public DeporteResponseDTO registrar(DeporteRequestDTO dto) {
        Deporte deporte = deporteMapper.toEntity(dto);
        return deporteMapper.toDTO(deporteRepository.save(deporte));
    }

    @Override
    public DeporteResponseDTO actualizar(Long id, DeporteRequestDTO dto) {
        Deporte deporte = deporteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Deporte no encontrado"));
        deporte.setNombreDeporte(dto.getNombreDeporte());
        return deporteMapper.toDTO(deporteRepository.save(deporte));
    }

    @Override
    public void eliminar(Long id) {
        deporteRepository.deleteById(id);
    }

    @Override
    public DeporteResponseDTO obtenerPorId(Long id) {
        Deporte deporte = deporteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Deporte no encontrado"));
        return deporteMapper.toDTO(deporte);
    }

    @Override
    public List<DeporteResponseDTO> listarTodos() {
        return deporteRepository.findAll()
                .stream()
                .map(deporteMapper::toDTO)
                .collect(Collectors.toList());
    }
}
