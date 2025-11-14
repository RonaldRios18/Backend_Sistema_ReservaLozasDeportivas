package com.ProySpring.domain.model.reserva;

import com.ProySpring.domain.model.estados.EstadoSede;
import com.ProySpring.domain.model.personasAndAcceso.Trabajador;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "tb_sede")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Sede {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "cod_sede")
    private Long id;

    @Column(nullable = false, length = 100)
    private String nombre;

    @Column(length = 200)
    private String direccion;
    @Column(name = "telefono_sede")
private String telefono;
    @Enumerated(EnumType.STRING)
    @Column(name = "estado_sede")
    private EstadoSede estado;

    @OneToMany(mappedBy = "sede", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Campo> campos;
    @OneToMany(mappedBy = "sedeT", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Trabajador> trabajadores;




}