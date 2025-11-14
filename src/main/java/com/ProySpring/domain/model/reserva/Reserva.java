package com.ProySpring.domain.model.reserva;

import com.ProySpring.domain.model.personasAndAcceso.Cliente;
import com.ProySpring.domain.model.estados.EstadoReserva;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Entity
@Table(name = "tb_reserva")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Reserva {
    @Id
    @GeneratedValue( strategy = GenerationType.IDENTITY)
    @Column(name = "cod_reserva")
    private Long idReserva;
    @Column(name = "fecha_emitida")
    private LocalDate fechaEmitida;
    @Column(name = "fecha_reserva")
    private LocalDate fechaReserva;
    private LocalTime horaInicio;
    private LocalTime horaFin;
    private BigDecimal precioReserva;
    @Enumerated(EnumType.STRING)
    @Column(name = "estado_reserva")
    private EstadoReserva estadoReserva;
@ManyToOne
@JoinColumn(name = "cod_cliente")
    private Cliente cliente;
    @ManyToOne
    @JoinColumn(name = "cod_campo")
private Campo campo;
    @OneToMany(mappedBy = "reserva",cascade = CascadeType.ALL,fetch = FetchType.LAZY)
private List<Pago>pagos;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cod_sede")
    private Sede sede;

}
