package com.ProySpring.web.controller;

import com.ProySpring.application.service.ISedeService;
import com.ProySpring.web.dto.request.reserva.SedeRequestDTO;
import com.ProySpring.web.dto.requestEstados.UpdateSedeDTO;
import com.ProySpring.web.dto.response.reserva.SedeResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/sedes")
@RequiredArgsConstructor
public class SedeController {

private final ISedeService service ;


    @PostMapping
   // @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<SedeResponseDTO> crear(@RequestBody SedeRequestDTO requestDTO){
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(requestDTO));
    }

    @GetMapping
   // @PreAuthorize("hasAnyRole('ADMIN', 'CLIENTE', 'RECEPCIONISTA')")
    public ResponseEntity<List<SedeResponseDTO>> listar(){
        return ResponseEntity.ok(service.lista());
    }

    @GetMapping("/{id}")
  //  @PreAuthorize("hasAnyRole('ADMIN', 'CLIENTE', 'RECEPCIONISTA')")
    public ResponseEntity<SedeResponseDTO> obtenerPorId(@PathVariable Long id){
        return ResponseEntity.ok(service.obtenerPorId(id));
    }

    @PatchMapping("/{id}/estado")
  //  @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<SedeResponseDTO> cambiarEstado(@PathVariable Long id, @RequestBody UpdateSedeDTO estadoDto){
        return ResponseEntity.ok(service.cambiarEstadpSede(id, estadoDto));
    }

}