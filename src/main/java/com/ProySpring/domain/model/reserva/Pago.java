package com.ProySpring.domain.model.reserva;

import com.ProySpring.domain.model.estados.EstadoPago;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "tb_Pago")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Pago {
    @Id
    @GeneratedValue( strategy = GenerationType.IDENTITY)
    @Column(name = "cod_pago")
    private Long idPago;
private BigDecimal montoPago;
@Enumerated(EnumType.STRING)
@Column(name = "EstadoPago")
private EstadoPago estadoPago;
private String codigoTransaccion;
private LocalDate fechaPago;
@ManyToOne
@JoinColumn(name = "cod_metodoPago")
private MetodoDePago metodoDePago;
@ManyToOne
@JoinColumn(name = "cod_reserva")
private Reserva reserva;
}
