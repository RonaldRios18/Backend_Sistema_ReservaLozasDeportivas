package com.ProySpring.domain.model.personasAndAcceso;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "tb_rol")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class RolSystem {
    @Id
    @GeneratedValue( strategy = GenerationType.IDENTITY)
    @Column(name = "cod_rol")
    private Long idRol;
    private String nombreRol;

}
