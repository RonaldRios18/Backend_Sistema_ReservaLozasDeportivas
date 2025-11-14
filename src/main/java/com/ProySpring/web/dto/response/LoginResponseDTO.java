package com.ProySpring.web.dto.response;

import lombok.*;

import java.util.List;
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class LoginResponseDTO {

    private String token;
    private  String username;
    private List<String>roles;
    private Long expiracion;

}
