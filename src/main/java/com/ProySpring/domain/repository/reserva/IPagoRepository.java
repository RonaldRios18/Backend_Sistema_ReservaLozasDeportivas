package com.ProySpring.domain.repository.reserva;

import com.ProySpring.domain.model.reserva.Pago;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface IPagoRepository extends JpaRepository<Pago,Long> {
    List<Pago>findByReserva_Cliente_idCliente(Long idCliente);

}
