package com.ProySpring.domain.repository.reserva;

import com.ProySpring.domain.model.reserva.Reserva;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

public interface IReservaRepository extends JpaRepository<Reserva,Long> {

    @Query("SELECT COUNT(r) > 0 FROM Reserva r WHERE " +
            "r.campo.id = :idCampo AND " +
            "r.fechaReserva = :fechaReserva AND " +
            "((:horaInicio < r.horaFin AND :horaFin > r.horaInicio))")
    boolean existonflictoDeReservacion(
            @Param("idCampo") Long idCampo,
            @Param("fechaReserva") LocalDate fechaReserva,
            @Param("horaInicio") LocalTime horaInicio,
            @Param("horaFin") LocalTime horaFin
    );


    Optional<Reserva> findByCliente_IdCliente(Long clienteId);

    Optional<Reserva> findBySede_Id(Long idSede);
    // Para recepcionista: reservas de HOY en su sede
    List<Reserva> findByFechaReservaAndSedeId(LocalDate fecha ,Long sedeId);
    List<Reserva> findByCliente_Persona_Usuario_UserName(String username);


}
