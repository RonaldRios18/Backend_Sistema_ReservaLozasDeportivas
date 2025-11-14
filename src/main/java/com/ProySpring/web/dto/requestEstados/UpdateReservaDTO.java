package com.ProySpring.web.dto.requestEstados;

import com.ProySpring.domain.model.estados.EstadoReserva;
import com.ProySpring.domain.model.estados.EstadoTrabajador;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UpdateReservaDTO {
    private EstadoReserva estadoReserva;


}
