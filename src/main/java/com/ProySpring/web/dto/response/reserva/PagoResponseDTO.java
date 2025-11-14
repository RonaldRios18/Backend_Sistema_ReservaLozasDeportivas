package com.ProySpring.web.dto.response.reserva;

import com.ProySpring.domain.model.estados.EstadoPago;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PagoResponseDTO {
    private Long idPago;
    private BigDecimal montoPago;
    private EstadoPago estadoPago;
    private String codigoTransaccion;
    private LocalDate fechaPago;
    private Long idMetodoPago;
    private Long idReserva;
}
