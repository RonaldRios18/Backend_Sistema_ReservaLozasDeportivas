package com.ProySpring.domain.model.personasAndAcceso;

import com.ProySpring.domain.model.estados.EstadoTrabajador;
import com.ProySpring.domain.model.reserva.Sede;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "tb_trabajador")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Trabajador {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "cod_trabajador")
    private Long idTrabajador;

    @Column(name = "cargo", length = 50)
    private String cargo;

    @Column(name = "fecha_ingreso")
    private LocalDate fechaIngreso;

    @Column(name = "sueldo_base", precision = 10, scale = 2)
    private BigDecimal sueldoBase;
@Enumerated(EnumType.STRING)
    @Column(name = "estado", length = 20)
    private EstadoTrabajador estadoTrabajador;
    @OneToOne
    @JoinColumn(name = "cod_persona",nullable = false)
    private Persona persona;
    @ManyToOne
    @JoinColumn(name = "cod_sede")
    private Sede sedeT;

}
