package com.ProySpring.web.dto.requestEstados;

import com.ProySpring.domain.model.estados.EstadoMetodoPago;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UpdateMetodoPagoDTO {
    private EstadoMetodoPago estadoMetodoPago;
}
