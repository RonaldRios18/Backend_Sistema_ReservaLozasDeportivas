package com.ProySpring.application.service.impl;

import com.ProySpring.application.service.AuthService;
import com.ProySpring.security.util.JwtUtil;
import com.ProySpring.web.dto.request.LoginRequestDTO;
import com.ProySpring.web.dto.response.LoginResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {
    private final AuthenticationManager authenticationManager;
    private final JwtUtil util;
    private final UserDetailsService detailsService;


    @Override
    public LoginResponseDTO login(LoginRequestDTO requestDTO) {
       authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(requestDTO.getUsername(),
               requestDTO.getPassword()));

        UserDetails userDetails=detailsService.loadUserByUsername(requestDTO.getUsername());
        String token= util.generarToken(userDetails);
        Long expiration= util.extractExpiration(token).getTime();
        return LoginResponseDTO.builder().token(token).expiracion(expiration).username(util.extractUsername(token)).
                roles(userDetails.getAuthorities().stream().map(GrantedAuthority::getAuthority).toList()).build();

    }
}
