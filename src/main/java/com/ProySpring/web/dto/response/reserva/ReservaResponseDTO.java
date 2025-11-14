package com.ProySpring.web.dto.response.reserva;

import com.ProySpring.domain.model.estados.EstadoReserva;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ReservaResponseDTO {
    private Long idReserva;
    private LocalDate fechaEmitida;
    private LocalDate fechaReserva;
    private LocalTime horaInicio;
    private LocalTime horaFin;
    private BigDecimal precioReserva;
    private EstadoReserva estadoReserva;
    private Long idCliente;
    private String nombreCliente;
    private String numeroDocumentoC;
    private Long idCampo;
    private Long idSede;
    private String nombreSede;
}
