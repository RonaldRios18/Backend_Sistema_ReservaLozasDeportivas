package com.ProySpring.web.controller;

import com.ProySpring.application.service.IDeporteService;
import com.ProySpring.web.dto.request.DeporteRequestDTO;
import com.ProySpring.web.dto.response.DeporteResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/deportes")
@RequiredArgsConstructor
public class DeporteController {

    private final IDeporteService deporteService;

    @PostMapping
    public ResponseEntity<DeporteResponseDTO> registrar(@RequestBody DeporteRequestDTO dto) {
        return ResponseEntity.ok(deporteService.registrar(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<DeporteResponseDTO> actualizar(
            @PathVariable Long id,
            @RequestBody DeporteRequestDTO dto) {
        return ResponseEntity.ok(deporteService.actualizar(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        deporteService.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<DeporteResponseDTO> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(deporteService.obtenerPorId(id));
    }

    @GetMapping
    public ResponseEntity<List<DeporteResponseDTO>> listarTodos() {
        return ResponseEntity.ok(deporteService.listarTodos());
    }
}
