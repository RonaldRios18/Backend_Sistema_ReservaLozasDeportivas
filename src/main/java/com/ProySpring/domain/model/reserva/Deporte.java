package com.ProySpring.domain.model.reserva;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "tb_deporte")
@Getter @Setter
@AllArgsConstructor @NoArgsConstructor
@Builder
public class Deporte {
    @Id
    @GeneratedValue( strategy = GenerationType.IDENTITY)
    @Column(name = "cod_deporte")
    private Long idDeporte;
    @Column(name = "nombre_deporte")
    private String nombreDeporte;
@OneToMany(mappedBy = "deporte",cascade = CascadeType.ALL,fetch = FetchType.LAZY)
    private List<Campo>campos;


}
