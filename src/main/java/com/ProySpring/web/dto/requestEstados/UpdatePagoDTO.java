package com.ProySpring.web.dto.requestEstados;

import com.ProySpring.domain.model.estados.EstadoPago;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UpdatePagoDTO {
    private EstadoPago estadoPago;
}
