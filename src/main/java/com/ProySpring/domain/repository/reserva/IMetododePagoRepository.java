package com.ProySpring.domain.repository.reserva;

import com.ProySpring.domain.model.reserva.MetodoDePago;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IMetododePagoRepository extends JpaRepository<MetodoDePago,Long> {
}
