package com.ProySpring.web.dto.requestEstados;

import com.ProySpring.domain.model.estados.EstadoSede;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UpdateSedeDTO {
    private EstadoSede estadoSede;
}
