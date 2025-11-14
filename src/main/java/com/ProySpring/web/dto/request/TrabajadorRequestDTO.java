package com.ProySpring.web.dto.request;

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
public class TrabajadorRequestDTO {
    private String cargo;
    private BigDecimal sueldoBase;
    private Long codPpersona;
    private Long codSede;

}
