package com.ProySpring.web.controller;

import com.ProySpring.application.service.ITrabajadorService;
import com.ProySpring.web.dto.request.TrabajadorRequestDTO;
import com.ProySpring.web.dto.request.reserva.SedeRequestDTO;
import com.ProySpring.web.dto.requestEstados.UpdateSedeDTO;
import com.ProySpring.web.dto.requestEstados.UpdateTrabajadorDTO;
import com.ProySpring.web.dto.response.TrabajadorResponseDTO;
import com.ProySpring.web.dto.response.reserva.SedeResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/trabajador")
@RequiredArgsConstructor
public class TrabajadorController {
private final ITrabajadorService service;
    @PostMapping
    public ResponseEntity<TrabajadorResponseDTO> createSede(@RequestBody TrabajadorRequestDTO request) {

        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(request));
    }

    @GetMapping
    public ResponseEntity<List<TrabajadorResponseDTO>> getAllSedes() {
        return ResponseEntity.ok(service.lista());
    }
    @PatchMapping("/{id}/estado")
    public ResponseEntity<TrabajadorResponseDTO> cambiarEstado(@PathVariable("id") Long id,
                                                         @RequestBody UpdateTrabajadorDTO estadoDto){
        return ResponseEntity.ok(service.cambiarEstadpSede(id, estadoDto));
    }


}
