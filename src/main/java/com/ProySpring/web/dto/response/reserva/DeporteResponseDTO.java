package com.ProySpring.web.dto.response;

import lombok.*;

@Getter @Setter
@AllArgsConstructor @NoArgsConstructor
@Builder
public class DeporteResponseDTO {
    private Long idDeporte;
    private String nombreDeporte;
}
