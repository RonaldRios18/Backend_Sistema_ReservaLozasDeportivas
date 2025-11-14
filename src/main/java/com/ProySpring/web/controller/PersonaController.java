package com.ProySpring.web.controller;

import com.ProySpring.application.service.IPersonaService;
import com.ProySpring.application.service.IReservaService;
import com.ProySpring.domain.model.personasAndAcceso.Persona;
import com.ProySpring.web.dto.request.PersonaRequestDTO;
import com.ProySpring.web.dto.response.PersonaResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/api/persona")
@RequiredArgsConstructor
public class PersonaController {

    private final IPersonaService service;

@PostMapping
    ResponseEntity<PersonaResponseDTO>crear(@RequestBody PersonaRequestDTO requestDTO){

    return ResponseEntity.status(HttpStatus.CREATED).body(service.create(requestDTO));
}
@GetMapping
ResponseEntity<List<PersonaResponseDTO>>listar(){
    return ResponseEntity.ok(service.lista());
}

}
