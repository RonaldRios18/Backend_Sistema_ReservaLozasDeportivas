package com.ProySpring.domain.model.reserva;

import com.ProySpring.domain.model.estados.EstadoCampo;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.util.List;

@Entity
@Table(name = "tb_campo")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Campo {
    @Id
    @GeneratedValue( strategy = GenerationType.IDENTITY)
    @Column(name = "cod_campo")
    private Long idCampo;
    @Column(name = "nombre_campo")
    private String nombre;
    @Column(name = "descripcion_campo")
    private String descripcion;
    @Enumerated(EnumType.STRING)
    @Column(name = "estado_campo")
    private EstadoCampo estadoCampo;
    @Column(name = "precioHora_campo")
    private BigDecimal precioHora;
    @ManyToOne
    @JoinColumn(name = "cod_deporte")
    private  Deporte deporte;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cod_sede")
    private Sede sede;
}
