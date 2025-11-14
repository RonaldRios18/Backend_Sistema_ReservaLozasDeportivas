package com.ProySpring.application.service.impl;

import com.ProySpring.application.exception.ErrorNegocio;
import com.ProySpring.application.mapper.IMetodoDePagoMapper;
import com.ProySpring.application.service.IMetodoDePagoService;
import com.ProySpring.domain.model.reserva.MetodoDePago;
import com.ProySpring.domain.model.reserva.Pago;
import com.ProySpring.domain.repository.reserva.IMetododePagoRepository;
import com.ProySpring.web.dto.request.reserva.MetodoDePagoRequestDTO;
import com.ProySpring.web.dto.requestEstados.UpdateMetodoPagoDTO;
import com.ProySpring.web.dto.response.reserva.MetodoDePagoResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@RequiredArgsConstructor
@Service
public class MetodoDePagoServiceImpl implements IMetodoDePagoService {
    private final IMetododePagoRepository repository;
    private final IMetodoDePagoMapper mapper;

    @Override
    public MetodoDePagoResponseDTO create(MetodoDePagoRequestDTO requestDTO) {
        if (requestDTO.getNombreMetodo() == null || requestDTO.getNombreMetodo().isBlank()) {
            throw new ErrorNegocio("El nombre del método es obligatorio.");
        }
        if (requestDTO.getEstadoMetodoPago() == null) {
            throw new ErrorNegocio("El estado del método de pago es obligatorio.");
        }
        MetodoDePago entity = mapper.toEntity(requestDTO);
        MetodoDePago saved = repository.save(entity);
        return mapper.toDTO(saved);
    }

    @Override
    public MetodoDePagoResponseDTO update(Long id, MetodoDePagoRequestDTO requestDTO) {
        MetodoDePago entity = repository.findById(id).orElseThrow(() -> new ErrorNegocio("Método de pago no encontrado."));
        if (requestDTO.getNombreMetodo() == null || requestDTO.getNombreMetodo().isBlank()) {
            throw new ErrorNegocio("El nombre del método es obligatorio.");
        }
        if (requestDTO.getEstadoMetodoPago() == null) {
            throw new ErrorNegocio("El estado del método de pago es obligatorio.");
        }
        mapper.updateEntity(entity, requestDTO);
        MetodoDePago saved = repository.save(entity);
        return mapper.toDTO(saved);
    }

    @Override
    public MetodoDePagoResponseDTO getById(Long id) {
        MetodoDePago entity = repository.findById(id).orElseThrow(() -> new ErrorNegocio("Método de pago no encontrado."));
        return mapper.toDTO(entity);
    }

    @Override
    public List<MetodoDePagoResponseDTO> list() {
        return repository.findAll().stream().map(mapper::toDTO).toList();
    }

    @Override
    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new ErrorNegocio("Método de pago no encontrado.");
        }
        repository.deleteById(id);
    }

    @Override
    public MetodoDePagoResponseDTO actualizarMetodoPago(Long id, UpdateMetodoPagoDTO metodoPagoDTO) {
        MetodoDePago metodoDePago=repository.findById(id).orElseThrow(()-> new
                ErrorNegocio("no se encontro el metodo de Pago"));
        if(metodoDePago.getEstadoMetodoPago().equals(metodoPagoDTO.getEstadoMetodoPago())){
            throw  new ErrorNegocio("El metodo de pago es el mismo");
        }
        metodoPagoDTO.setEstadoMetodoPago(metodoPagoDTO.getEstadoMetodoPago());
        repository.save(metodoDePago);
        return mapper.toDTO(metodoDePago);
    }
}
