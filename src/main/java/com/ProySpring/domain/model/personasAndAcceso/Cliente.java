package com.ProySpring.domain.model.personasAndAcceso;

import com.ProySpring.domain.model.reserva.Reserva;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "tb_cliente")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Cliente {
    @Id
    @GeneratedValue( strategy = GenerationType.IDENTITY)
    @Column(name = "cod_cliente")
    private Long idCliente;
    @OneToOne
    @JoinColumn(name = "cod_persona")
    private Persona persona;
    @OneToMany(mappedBy = "cliente",cascade = CascadeType.ALL,fetch = FetchType.LAZY)
    private List<Reserva>reservas;
}
