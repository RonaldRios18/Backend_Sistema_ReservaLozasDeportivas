package com.ProySpring.web.controller;

import com.ProySpring.application.service.AuthService;
import com.ProySpring.application.service.ICrearClienteService;
import com.ProySpring.domain.model.personasAndAcceso.UserSystem;
import com.ProySpring.web.dto.request.LoginRequestDTO;
import com.ProySpring.web.dto.requestCreacionCliente.CuentaClienteRequestDTO;
import com.ProySpring.web.dto.response.LoginResponseDTO;
import com.ProySpring.web.dto.response.PersonaResponseDTO;
import jdk.jshell.Snippet;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {
private final AuthService authService;
private  final ICrearClienteService crearClienteService;
@PostMapping("/login")
public ResponseEntity<LoginResponseDTO>login(@RequestBody LoginRequestDTO requestDTO){

    return ResponseEntity.status(HttpStatus.CREATED).body(authService.login(requestDTO));

}
    @PostMapping("/registrar/cliente")
    public ResponseEntity<?> registerCliente(
             @RequestBody CuentaClienteRequestDTO requestDTO) {

        PersonaResponseDTO response = crearClienteService.crearCuentaCliente(requestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);

    }

}
