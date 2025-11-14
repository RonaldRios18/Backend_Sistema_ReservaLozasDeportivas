package com.ProySpring.domain.repository.Acceso;

import com.ProySpring.domain.model.personasAndAcceso.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;


import java.util.Optional;

public interface IClienteRepository extends JpaRepository<Cliente,Long> {
    Optional<Cliente> findByPersonaIdPersona(Long codPersona);
    Optional<Cliente> findByPersonaUsuarioUserName(String username);
    Optional<Cliente> findByPersona_Usuario_UserName(String userName);


}
