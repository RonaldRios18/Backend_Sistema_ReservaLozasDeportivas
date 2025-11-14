package com.ProySpring.web.controller;

import com.ProySpring.application.service.ICampoService;
import com.ProySpring.web.dto.request.reserva.CampoRequestDTO;
import com.ProySpring.web.dto.requestEstados.UpdateCampoDTO;
import com.ProySpring.web.dto.requestEstados.UpdateSedeDTO;
import com.ProySpring.web.dto.response.reserva.CampoResponseDTO;
import com.ProySpring.web.dto.response.reserva.SedeResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/campos")
@RequiredArgsConstructor
public class CampoController {
    private final ICampoService service;

    @PostMapping
    //@PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<CampoResponseDTO> crear(@RequestBody CampoRequestDTO requestDTO){
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(requestDTO));
    }

    @GetMapping
    //@PreAuthorize("hasAnyRole('ADMIN', 'CLIENTE', 'RECEPCIONISTA')")
    public ResponseEntity<List<CampoResponseDTO>> listar(){
        return ResponseEntity.ok(service.lista());
    }

    @PatchMapping("/{id}/estado")
   // @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<CampoResponseDTO> cambiarEstado(@PathVariable Long id, @RequestBody UpdateCampoDTO estadoDto){
        return ResponseEntity.ok(service.actualizarestadoCampo(id, estadoDto));
    }


    //  NUEVO: Campos por sede
    @GetMapping("/sede/{sedeId}")
   // @PreAuthorize("hasAnyRole('ADMIN', 'CLIENTE', 'RECEPCIONISTA')")
    public ResponseEntity<List<CampoResponseDTO>> listarPorSede(@PathVariable Long sedeId){
        return ResponseEntity.ok(service.listadoPorSede(sedeId));
    }
}
