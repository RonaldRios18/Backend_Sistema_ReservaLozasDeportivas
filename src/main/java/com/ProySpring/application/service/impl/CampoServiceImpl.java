package com.ProySpring.application.service.impl;

import com.ProySpring.application.exception.ErrorNegocio;
import com.ProySpring.application.mapper.ICampoMapper;
import com.ProySpring.application.service.ICampoService;
import com.ProySpring.domain.model.reserva.Campo;
import com.ProySpring.domain.model.reserva.Deporte;
import com.ProySpring.domain.model.reserva.Sede;
import com.ProySpring.domain.repository.reserva.IDeporteRepository;
import com.ProySpring.domain.repository.reserva.IRepositoryCampo;
import com.ProySpring.web.dto.request.reserva.CampoRequestDTO;
import com.ProySpring.web.dto.requestEstados.UpdateCampoDTO;
import com.ProySpring.web.dto.response.reserva.CampoResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@RequiredArgsConstructor
@Service
public class CampoServiceImpl implements ICampoService {

    private final ICampoMapper mapper;
    private final IRepositoryCampo repository;
    private final IDeporteRepository deporteRepository;


    @Override
    public CampoResponseDTO create(CampoRequestDTO requestDTO) {

        // Validar que el precio no sea nulo
        if (requestDTO.getPrecioHora() == null) {
            throw new ErrorNegocio("El precio por hora es obligatorio.");
        }

        // Validar que el precio sea mayor o igual a 50
        if (requestDTO.getPrecioHora().compareTo(BigDecimal.valueOf(50)) < 0) {
            throw new ErrorNegocio("El precio por hora no puede ser menor a 50.");
        }

        // Validar ID de deporte
        if (requestDTO.getIdDeporte() == null) {
            throw new ErrorNegocio("El ID de deporte es obligatorio.");
        }

        Deporte deporte = deporteRepository.findById(requestDTO.getIdDeporte())
                .orElseThrow(() -> new ErrorNegocio("El deporte no existe."));

        Campo campo = mapper.toEntity(requestDTO, deporte);
        Campo campoGuardado = repository.save(campo);
        return mapper.toDTO(campoGuardado);
    }

    @Override
    public List<CampoResponseDTO> lista() {
        return repository.findAll().stream().map(mapper::toDTO).toList();
    }

    @Override
    public CampoResponseDTO actualizarestadoCampo(Long id, UpdateCampoDTO updateCampoDTO) {
        Campo campo = repository.findById(id).orElseThrow(() -> new ErrorNegocio("No se encontro el campo"));
        if (campo.getEstadoCampo().equals(updateCampoDTO.getEstadoCampo())) {
            throw new ErrorNegocio("El estado es el mismo");
        }
        campo.setEstadoCampo(updateCampoDTO.getEstadoCampo());
        repository.save(campo);
        return mapper.toDTO(campo);
    }

    @Override
    public List<CampoResponseDTO> listadoPorSede(Long id) {
        return repository.findBySedeId(id).stream().map(mapper::toDTO).toList();
    }
}
