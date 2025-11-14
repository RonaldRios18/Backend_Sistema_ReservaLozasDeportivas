package com.ProySpring.web.dto.requestCreacionCliente;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CuentaClienteResponseDTO {
    private String codPersona;
    private String nombres;
    private String apellidos;
    private String tipoDocumento;
    private String numeroDocumento;
    private String telefono;
    private String email;
    private Long codUsuario;
    private  String username;
    private String password;
}
