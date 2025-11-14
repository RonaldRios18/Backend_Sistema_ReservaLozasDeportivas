package com.ProySpring.web.dto.response.reserva;

import com.ProySpring.domain.model.estados.EstadoMetodoPago;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class MetodoDePagoResponseDTO {
    private Long idMetodoPago;
    private String nombreMetodo;
    private EstadoMetodoPago estadoMetodoPago;
}
