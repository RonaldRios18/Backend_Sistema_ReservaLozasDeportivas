package com.ProySpring.web.dto.response.reserva;

import com.ProySpring.domain.model.estados.EstadoCampo;
import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CampoResponseDTO {
    private Long idCampo;
    private String nombre;
    private String descripcion;
    private EstadoCampo estadoCampo;
    private BigDecimal precioHora;
    private Long idDeporte;

}
