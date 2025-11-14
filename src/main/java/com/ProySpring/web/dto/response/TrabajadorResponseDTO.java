package com.ProySpring.web.dto.response;

import com.ProySpring.domain.model.estados.EstadoTrabajador;
import com.ProySpring.domain.model.personasAndAcceso.Persona;
import com.ProySpring.domain.model.reserva.Sede;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TrabajadorResponseDTO {
    private Long idTrabajador;
    private String cargo;
    private LocalDate fechaIngreso;
    private BigDecimal sueldoBase;
    private EstadoTrabajador estadoTrabajador;
    private Long codPersona;
    private Long codSede;
    private String nombreSede;
}
