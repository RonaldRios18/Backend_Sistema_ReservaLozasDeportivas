package com.ProySpring.web.dto.response.reserva;

import com.ProySpring.domain.model.estados.EstadoSede;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class SedeResponseDTO {
    private Long id;
    private String nombre;
    private String direccion;
    private String telefono;
    private EstadoSede estado;

}
