package com.ProySpring.web.controller;

import com.ProySpring.application.service.IPagoService;

import com.ProySpring.web.dto.request.reserva.PagoRequestDTO;
import com.ProySpring.web.dto.requestCreacionCliente.PagarMiReservaRequestDTO;
import com.ProySpring.web.dto.requestEstados.UpdatePagoDTO;
import com.ProySpring.web.dto.requestEstados.UpdateSedeDTO;
import com.ProySpring.web.dto.response.reserva.PagoResponseDTO;
import com.ProySpring.web.dto.response.reserva.SedeResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;



@RestController
@RequestMapping("api/pago")
@RequiredArgsConstructor
public class PagoController {
    private final IPagoService service;
    @PostMapping
   // @PreAuthorize("hasAnyRole('CLIENTE', 'RECEPCIONISTA')")
    public ResponseEntity<PagoResponseDTO> crear(@RequestBody PagoRequestDTO requestDTO){
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(requestDTO));
    }
    @PostMapping("/pagarmireserva")
    // @PreAuthorize("hasRole('CLIENTE')
    public ResponseEntity<PagoResponseDTO> crearMiPago(@RequestBody PagarMiReservaRequestDTO requestDTO){
        return ResponseEntity.status(HttpStatus.CREATED).body(service.createMiPago(requestDTO));
    }
    @GetMapping
  //  @PreAuthorize("hasAnyRole('ADMIN', 'RECEPCIONISTA')")
    public ResponseEntity<List<PagoResponseDTO>> listar(){
        return ResponseEntity.ok(service.lista());
    }

    @GetMapping("/{id}")
   // @PreAuthorize("hasAnyRole('ADMIN', 'RECEPCIONISTA')")
    public ResponseEntity<PagoResponseDTO> obtenerPorId(@PathVariable Long id){
        return ResponseEntity.ok(service.obtenerPorId(id));
    }

    @PatchMapping("/{id}/estado")
  //  @PreAuthorize("hasAnyRole('ADMIN', 'RECEPCIONISTA')")
    public ResponseEntity<PagoResponseDTO> cambiarEstado(@PathVariable Long id, @RequestBody UpdatePagoDTO estadoDto){
        return ResponseEntity.ok(service.actualizarEstadoPago(id, estadoDto));
    }

    @GetMapping("/mis-pagos")
   // @PreAuthorize("hasRole('CLIENTE')")
    public ResponseEntity<List<PagoResponseDTO>> misPagos(){
        return ResponseEntity.ok(service.verMisPagosCli());
    }
}
