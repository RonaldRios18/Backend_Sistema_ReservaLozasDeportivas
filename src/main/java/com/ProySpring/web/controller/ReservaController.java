package com.ProySpring.web.controller;

import com.ProySpring.application.service.IReservaService;
import com.ProySpring.web.dto.request.reserva.ReservaRequestDTO;
import com.ProySpring.web.dto.requestCreacionCliente.CrearMiResevaRequestDTO;
import com.ProySpring.web.dto.requestEstados.UpdateReservaDTO;
import com.ProySpring.web.dto.response.reserva.ReservaResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/reservas")
@RequiredArgsConstructor
public class ReservaController {
    private final IReservaService reservaService;
    @PostMapping
  //  @PreAuthorize("hasAnyRole('CLIENTE', 'ADMIN', 'RECEPCIONISTA')")
    public ResponseEntity<ReservaResponseDTO> crear(@RequestBody ReservaRequestDTO requestDTO){
        return ResponseEntity.status(HttpStatus.CREATED).body(reservaService.create(requestDTO));
    }
    @PostMapping("/crearmireserva")
    //  @PreAuthorize("hasAnyRole('CLIENTE', 'ADMIN', 'RECEPCIONISTA')")
    public ResponseEntity<ReservaResponseDTO> crearMyReserva(@RequestBody CrearMiResevaRequestDTO requestDTO){
        return ResponseEntity.status(HttpStatus.CREATED).body(reservaService.crearMiReserva(requestDTO));
    }

    @GetMapping
   // @PreAuthorize("hasAnyRole('ADMIN', 'RECEPCIONISTA')")
    public ResponseEntity<List<ReservaResponseDTO>> listar(){
        return ResponseEntity.ok(reservaService.lista());
    }

    @GetMapping("/{id}")
    //@PreAuthorize("hasAnyRole('ADMIN', 'RECEPCIONISTA')")
    public ResponseEntity<ReservaResponseDTO> obtenerPorId(@PathVariable Long id){
        return ResponseEntity.ok(reservaService.findById(id));
    }

    @PatchMapping("/{id}/estado")
    //@PreAuthorize("hasAnyRole('ADMIN', 'RECEPCIONISTA')")
    public ResponseEntity<ReservaResponseDTO> cambiarEstado(@PathVariable Long id, @RequestBody UpdateReservaDTO estadoDto){
        return ResponseEntity.ok(reservaService.cambiarEstadpReserva(id, estadoDto));
    }

    //  NUEVOS MÉTODOS CRÍTICOS
    @GetMapping("/mis-reservas")
    //@PreAuthorize("hasRole('CLIENTE')")
    public ResponseEntity<List<ReservaResponseDTO>> misReservas(){
        return ResponseEntity.ok(reservaService.verMisReservas());
    }

    @GetMapping("/sede/{sedeId}")
    //@PreAuthorize("hasAnyRole('ADMIN', 'RECEPCIONISTA')")
    public ResponseEntity<List<ReservaResponseDTO>> listarPorSede(@PathVariable Long sedeId){
        return ResponseEntity.ok(reservaService.listaporSede(sedeId));
    }

    @GetMapping("/hoy/{sedeId}")
    //@PreAuthorize("hasAnyRole('ADMIN', 'RECEPCIONISTA')")
    public ResponseEntity<List<ReservaResponseDTO>> reservasHoy(@PathVariable Long sedeId){
        return ResponseEntity.ok(reservaService.listaReservasHoy(sedeId));
    }

    @GetMapping("/cliente/{clienteId}")
    //@PreAuthorize("hasAnyRole('ADMIN', 'RECEPCIONISTA')")
    public ResponseEntity<List<ReservaResponseDTO>> listarPorCliente(@PathVariable Long clienteId){
        return ResponseEntity.ok(reservaService.listaporCliente(clienteId));
    }

    @DeleteMapping("/admin/{id}")
    //@PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> eliminarAdmin(@PathVariable Long id){
        reservaService.deleteByAdmin(id);
        return ResponseEntity.noContent().build();
    }

   /* @DeleteMapping("/cliente/{id}")
    //@PreAuthorize("hasRole('CLIENTE')")
    public ResponseEntity<Void> eliminarCliente(@PathVariable Long id){
        reservaService.deleteByCliente(id);
        return ResponseEntity.noContent().build();
    }*/
}
