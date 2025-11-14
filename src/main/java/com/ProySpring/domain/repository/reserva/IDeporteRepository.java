package com.ProySpring.domain.repository.reserva;

import com.ProySpring.domain.model.reserva.Deporte;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IDeporteRepository extends JpaRepository<Deporte,Long> {
}
