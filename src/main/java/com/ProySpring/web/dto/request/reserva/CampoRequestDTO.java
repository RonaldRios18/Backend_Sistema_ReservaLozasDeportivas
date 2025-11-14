package com.ProySpring.web.dto.request.reserva;

import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CampoRequestDTO {

    private String nombre;
    private String descripcion;
    private BigDecimal precioHora;
    private Long idDeporte;




}
