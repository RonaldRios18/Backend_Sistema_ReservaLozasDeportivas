package com.ProySpring.domain.repository.reserva;

import com.ProySpring.domain.model.estados.EstadoSede;
import com.ProySpring.domain.model.reserva.Sede;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ISedeRepository extends JpaRepository<Sede,Long> {

    List<Sede> findByEstado(EstadoSede estado);
    Optional<Sede> findByNombre(String nombre);
    //Verificar si existe por nombre
    boolean existsByNombre(String nombre);
}
