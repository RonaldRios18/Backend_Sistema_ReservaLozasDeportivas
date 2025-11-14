package com.ProySpring.web.dto.requestEstados;

import com.ProySpring.domain.model.estados.EstadoCampo;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UpdateCampoDTO {
    private EstadoCampo estadoCampo;
}
