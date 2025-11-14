package com.ProySpring.web.dto.request.reserva;

import com.ProySpring.domain.model.estados.EstadoSede;
import jakarta.persistence.Column;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class SedeRequestDTO {

    private Long id;
    private String nombre;
    private String direccion;
    private String telefono;

}
