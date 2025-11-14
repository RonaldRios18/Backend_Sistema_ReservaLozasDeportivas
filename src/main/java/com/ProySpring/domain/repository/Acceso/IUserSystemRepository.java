package com.ProySpring.domain.repository.Acceso;

import com.ProySpring.domain.model.personasAndAcceso.UserSystem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface IUserSystemRepository extends JpaRepository<UserSystem,Long> {
    boolean existsByUserName(String username);
    Optional<UserSystem> findByUserName(String userName);



}
