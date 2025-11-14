package com.ProySpring.security;

import com.ProySpring.security.filter.JwtAuthenticationFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import lombok.RequiredArgsConstructor;

@Configuration
@RequiredArgsConstructor
public class SecurityConfig {

    private final JwtAuthenticationFilter filter;
    private final CustomUserDetails userDetails;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        return http.csrf(AbstractHttpConfigurer::disable)
                .sessionManagement(session -> session
                        .sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(auth -> auth
                        //  Auth público
                        .requestMatchers("api/auth/**").permitAll()
                        //  Persona - registro público, admin gestiona
                        .requestMatchers(HttpMethod.POST, "api/persona").permitAll()
                        .requestMatchers("api/persona/**").hasRole("ADMIN")

                        //  Trabajador - solo admin
                        .requestMatchers("api/trabajador/**").hasRole("ADMIN")

                        //  Sede - admin gestiona, todos consultan
                        .requestMatchers(HttpMethod.GET, "api/sedes/**").hasAnyRole("ADMIN", "CLIENTE", "RECEPCIONISTA")
                        .requestMatchers("api/sedes/**").hasRole("ADMIN")

                        //  Campo - admin gestiona, todos consultan
                        .requestMatchers(HttpMethod.GET, "api/campos/**").hasAnyRole("ADMIN", "CLIENTE", "RECEPCIONISTA")
                        .requestMatchers("api/campos/**").hasRole("ADMIN")

                        //  Deporte - admin gestiona, todos consultan
                        .requestMatchers(HttpMethod.GET, "api/deportes/**").hasAnyRole("ADMIN", "CLIENTE", "RECEPCIONISTA")
                        .requestMatchers("api/deportes/**").hasRole("ADMIN")

                        //  Métodos Pago - admin gestiona, recepcionista y cliente pueden ver
                        .requestMatchers(HttpMethod.GET, "api/metodos-pago/**").hasAnyRole("ADMIN", "RECEPCIONISTA", "CLIENTE")
                        .requestMatchers("api/metodos-pago/**").hasRole("ADMIN")

                        //  Reserva - crear: todos, gestionar: admin y recepcionista, ver propias: cliente
                        .requestMatchers(HttpMethod.POST, "api/reservas").hasAnyRole("CLIENTE", "ADMIN", "RECEPCIONISTA")
                        .requestMatchers(HttpMethod.POST, "api/reservas/crearmireserva").hasRole("CLIENTE")
                        .requestMatchers(HttpMethod.GET, "api/reservas/mis-reservas").hasRole("CLIENTE")
                        .requestMatchers(HttpMethod.GET, "api/reservas/sede/**").hasAnyRole("ADMIN", "RECEPCIONISTA")
                        .requestMatchers(HttpMethod.GET, "api/reservas/**").hasAnyRole("ADMIN", "RECEPCIONISTA")
                        .requestMatchers("api/reservas/**").hasAnyRole("ADMIN", "RECEPCIONISTA")

                        //  Pago - crear: cliente y recepcionista, gestionar: admin
                        .requestMatchers(HttpMethod.POST, "api/pago").hasAnyRole("CLIENTE", "RECEPCIONISTA")
                        .requestMatchers(HttpMethod.POST, "api/pago/pagarmireserva").hasRole("CLIENTE")
                        .requestMatchers(HttpMethod.GET, "api/pago/mis-pagos").hasRole("CLIENTE")
                        .requestMatchers(HttpMethod.GET, "api/pago/sede/**").hasAnyRole("ADMIN", "RECEPCIONISTA")
                        .requestMatchers("api/pago/**").hasAnyRole("ADMIN", "RECEPCIONISTA")
                        .anyRequest().permitAll())
                .authenticationProvider(authenticationProvider())
                .addFilterBefore(filter, UsernamePasswordAuthenticationFilter.class)
                .build();

    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    public AuthenticationProvider authenticationProvider() {
        DaoAuthenticationProvider authenticationProvider = new DaoAuthenticationProvider();
        authenticationProvider.setPasswordEncoder(passwordEncoder());
        authenticationProvider.setUserDetailsService(userDetails);
        return authenticationProvider;
    }
@Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration configuration) throws Exception {
        return configuration.getAuthenticationManager();
    }
}