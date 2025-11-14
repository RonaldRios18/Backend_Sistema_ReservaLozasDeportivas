package com.ProySpring.application.service;

import com.ProySpring.domain.model.personasAndAcceso.UserSystem;
import com.ProySpring.web.dto.request.LoginRequestDTO;
import com.ProySpring.web.dto.response.LoginResponseDTO;

public interface AuthService {
    LoginResponseDTO login(LoginRequestDTO requestDTO);


}
