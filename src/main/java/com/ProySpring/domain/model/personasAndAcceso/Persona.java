package com.ProySpring.domain.model.personasAndAcceso;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "tb_persona")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Persona {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "cod_persona")
    private Long idPersona;
    @Column(name = "nombres", length = 100, nullable = false)
    private String nombres;
    @Column(name = "apellidos", length = 100, nullable = false)
    private String apellidos;
    @Column(name = "tipo_documento")
    private String tipoDocumento;
    @Column(name = "numero_documento", unique = true, nullable = false)
    private String numeroDocumento;

    @Column(name = "telefono", length = 20)
    private String telefono;

    @Column(name = "fecha_nacimiento")
    private LocalDate fechaNacimiento;

    @Column(name = "direccion", length = 200)
    private String direccion;

    @Column(name = "email", length = 100)
    private String email;


    @OneToOne
    @JoinColumn(name = "cod_usuario")  // Columna en tabla persona
    private UserSystem usuario;
}

