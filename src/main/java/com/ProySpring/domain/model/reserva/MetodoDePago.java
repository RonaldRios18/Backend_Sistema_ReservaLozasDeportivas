package com.ProySpring.domain.model.reserva;

import com.ProySpring.domain.model.estados.EstadoMetodoPago;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "tb_metodoPago")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class MetodoDePago {
    @Id
    @GeneratedValue( strategy = GenerationType.IDENTITY)
    @Column(name = "cod_metodoPago")
    private Long idMetodoPago;
    @Column(name = "nombreMetodo")
    private String nombreMetodo;
    @Enumerated(EnumType.STRING)
    @Column(name = "estadoMetodo")
    private EstadoMetodoPago estadoMetodoPago;
}
