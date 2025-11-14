package com.ProySpring.web.dto.requestCreacionCliente;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PagarMiReservaRequestDTO {
    private Long idReserva;
    private Long idMetodoPago;
    private String codigoTransaccion;

}
