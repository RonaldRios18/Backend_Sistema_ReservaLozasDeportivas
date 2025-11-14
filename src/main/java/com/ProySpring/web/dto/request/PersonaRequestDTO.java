package com.ProySpring.web.dto.request;

import com.ProySpring.domain.model.personasAndAcceso.UserSystem;
import jakarta.persistence.Column;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PersonaRequestDTO {
    private String nombres;
    private String apellidos;
    private String tipoDocumento;
    private String numeroDocumento;
    private String telefono;
    private String email;
    private LocalDate fechaNacimiento;
    private String direccion;
    private Long codUsuario;
}
