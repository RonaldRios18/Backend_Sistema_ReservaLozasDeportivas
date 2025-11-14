package com.ProySpring.domain.repository.Acceso;

import com.ProySpring.domain.model.personasAndAcceso.RolSystem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface IRoleSystemRepository extends JpaRepository<RolSystem,Long> {

}
