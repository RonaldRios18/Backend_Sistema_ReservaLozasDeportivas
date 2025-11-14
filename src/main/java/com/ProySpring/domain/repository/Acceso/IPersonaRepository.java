package com.ProySpring.domain.repository.Acceso;

import com.ProySpring.domain.model.personasAndAcceso.Persona;
import org.aspectj.weaver.patterns.PerObject;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface IPersonaRepository extends JpaRepository<Persona,Long> {
    boolean existsByNumeroDocumento(String numeroDocumento); // ✅ Devuelve boolean
    boolean existsByEmail(String email);
}
