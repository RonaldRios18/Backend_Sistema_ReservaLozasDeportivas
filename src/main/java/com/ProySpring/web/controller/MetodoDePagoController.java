package com.ProySpring.web.controller;

import com.ProySpring.application.service.IMetodoDePagoService;
import com.ProySpring.web.dto.request.reserva.MetodoDePagoRequestDTO;
import com.ProySpring.web.dto.requestEstados.UpdateMetodoPagoDTO;
import com.ProySpring.web.dto.requestEstados.UpdateSedeDTO;
import com.ProySpring.web.dto.response.reserva.MetodoDePagoResponseDTO;
import com.ProySpring.web.dto.response.reserva.SedeResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("api/metodos-pago")
@RequiredArgsConstructor
public class MetodoDePagoController {
    private final IMetodoDePagoService service;

    @PostMapping
    public ResponseEntity<MetodoDePagoResponseDTO> crear(@RequestBody MetodoDePagoRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(dto));
    }

    @PatchMapping("/{id}/estado")
    public ResponseEntity<MetodoDePagoResponseDTO> cambiarEstado(@PathVariable("id") Long id,
                                                         @RequestBody UpdateMetodoPagoDTO estadoDto){
        return ResponseEntity.ok(service.actualizarMetodoPago(id, estadoDto));
    }


    @PutMapping("{id}")
    public ResponseEntity<MetodoDePagoResponseDTO> actualizar(@PathVariable Long id, @RequestBody MetodoDePagoRequestDTO dto) {
        return ResponseEntity.ok(service.update(id, dto));
    }

    @GetMapping
    public ResponseEntity<List<MetodoDePagoResponseDTO>> listar() {
        return ResponseEntity.ok(service.list());
    }

    @GetMapping("{id}")
    public ResponseEntity<MetodoDePagoResponseDTO> obtener(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
