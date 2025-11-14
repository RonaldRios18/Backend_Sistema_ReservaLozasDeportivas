package com.ProySpring.web.dto.requestCreacionCliente;

import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CuentaClienteRequestDTO {
    private String nombres;
    private String apellidos;
    private String tipoDocumento;
    private String numeroDocumento;
    private String telefono;
    private String email;
    private  String username;
    private String direccion;
    private LocalDate fechaNacimiento;
    private String password;
}
