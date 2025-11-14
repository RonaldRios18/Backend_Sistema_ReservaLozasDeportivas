package com.ProySpring.security;

import com.ProySpring.domain.model.personasAndAcceso.UserSystem;
import com.ProySpring.domain.repository.Acceso.IUserSystemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CustomUserDetails implements UserDetailsService {
    private final IUserSystemRepository repository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        UserSystem userSystem = repository.findByUserName(username).
                orElseThrow(() -> new UsernameNotFoundException("User not found"));

        return User.builder()
                .username(userSystem.getUserName())
                .password(userSystem.getPassword())
                .authorities(userSystem.getRoles()
                        .stream()
                        .map(role -> new SimpleGrantedAuthority("ROLE_" + role.getNombreRol()))
                        .toList()
                )
                .build();
    }
}
