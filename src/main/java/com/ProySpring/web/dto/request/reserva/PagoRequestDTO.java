package com.ProySpring.web.dto.request.reserva;

import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PagoRequestDTO {
    private BigDecimal montoPago;
    private String codigoTransaccion;
    private LocalDate fechaPago;
    private Long idMetodoPago;
    private Long idReserva;
}
