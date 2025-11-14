package com.ProySpring.application.service.impl;

import com.ProySpring.application.exception.ErrorNegocio;
import com.ProySpring.application.mapper.IReservaMapper;
import com.ProySpring.application.service.IReservaService;
import com.ProySpring.domain.model.estados.EstadoCampo;
import com.ProySpring.domain.model.estados.EstadoReserva;
import com.ProySpring.domain.model.estados.EstadoSede;
import com.ProySpring.domain.model.personasAndAcceso.Cliente;
import com.ProySpring.domain.model.reserva.Campo;
import com.ProySpring.domain.model.reserva.Reserva;
import com.ProySpring.domain.model.reserva.Sede;
import com.ProySpring.domain.repository.Acceso.IClienteRepository;
import com.ProySpring.domain.repository.reserva.IRepositoryCampo;
import com.ProySpring.domain.repository.reserva.IReservaRepository;
import com.ProySpring.web.dto.request.reserva.ReservaRequestDTO;
import com.ProySpring.web.dto.requestCreacionCliente.CrearMiResevaRequestDTO;
import com.ProySpring.web.dto.requestEstados.UpdateReservaDTO;
import com.ProySpring.web.dto.response.reserva.ReservaResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.temporal.ChronoUnit;
import java.util.List;

@RequiredArgsConstructor
@Service
public class ReservaServiceImpl implements IReservaService {
    private final IReservaMapper mapper;
    private final IReservaRepository repository;
    private final IRepositoryCampo repositoryCampo;
    private final IClienteRepository clienteRepository;


    @Override
    public ReservaResponseDTO create(ReservaRequestDTO requestDTO) {
        // Validar IDs
        if (requestDTO.getIdCampo() == null || requestDTO.getIdCliente() == null) {
            throw new ErrorNegocio("IDs no pueden ser nulos");
        }
        Campo campo = repositoryCampo.findById(requestDTO.getIdCampo())
                .orElseThrow(() -> new ErrorNegocio("Campo no encontrado"));

        Cliente cliente = clienteRepository.findById(requestDTO.getIdCliente())
                .orElseThrow(() -> new ErrorNegocio("Cliente no encontrado"));

        Sede sede = campo.getSede();

//cvalidar que se coloque la codigo de sede
        if (sede == null) {
            throw new ErrorNegocio("La sede no existe");
        }
//validar que la sede este activa
        if (!sede.getEstado().equals(EstadoSede.ACTIVA)) {
            throw new ErrorNegocio("La sede no está activa");
        }
        //validar que el campo este disponible
        if (!campo.getEstadoCampo().equals(EstadoCampo.DISPONIBLE)) {
            throw new ErrorNegocio("El campo no está disponible");
        }


        // Validar las fechas y horas antes de calcular costo
        validarFechasYHoras(requestDTO);

        Reserva reserva = mapper.toEntity(requestDTO, campo, cliente);
        // Calcular el costo
        BigDecimal precioTotal = calcularCostoReserva(reserva, campo);
        reserva.setPrecioReserva(precioTotal);
        // Guardar reserva
        Reserva reservaGuardada = repository.save(reserva);
        return mapper.toDTO(reservaGuardada);
    }

    @Override
    public List<ReservaResponseDTO> lista() {
        return repository.findAll().stream().map(mapper::toDTO).toList();
    }

    @Override
    public ReservaResponseDTO cambiarEstadpReserva(Long id, UpdateReservaDTO updateReservaDTO) {
        Reserva reserva = repository.findById(id).orElseThrow(() -> new ErrorNegocio("No se encontro el id"));
        if (reserva.getEstadoReserva().equals(updateReservaDTO.getEstadoReserva())) {
            throw new ErrorNegocio("El estado de la reserva es el mismo");
        }
        reserva.setEstadoReserva(updateReservaDTO.getEstadoReserva());
        repository.save(reserva);
        return mapper.toDTO(reserva);
    }

    //metodo de recepcionista
    @Override
    public List<ReservaResponseDTO> listaporSede(Long codSede) {
        return repository.findBySede_Id(codSede).stream().map(mapper::toDTO).toList();
    }


    //tarea Recepcionista

    @Override
    public List<ReservaResponseDTO> listaReservasHoy(Long codSede) {
        return repository.findByFechaReservaAndSedeId(LocalDate.now(),codSede).stream().map(mapper::toDTO).toList();
    }

    @Override
    public ReservaResponseDTO crearMiReserva(CrearMiResevaRequestDTO requestDTO) {
        //Obtenemos el cliente autenticado
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();

        Cliente cliente = clienteRepository.findByPersona_Usuario_UserName(username)
                .orElseThrow(() -> new ErrorNegocio("Cliente no encontrado"));

        // Validamos
        Campo campo = repositoryCampo.findById(requestDTO.getIdCampo())
                .orElseThrow(() -> new ErrorNegocio("Campo no encontrado"));

        // 3. Validar que el campo esté disponible
        if (!campo.getEstadoCampo().equals(EstadoCampo.DISPONIBLE)) {
            throw new ErrorNegocio("El campo no está disponible");
        }

        Sede sede = campo.getSede();

//cvalidar que se coloque la codigo de sede
        if (sede == null) {
            throw new ErrorNegocio("La sede no existe");
        }
//validar que la sede este activa
        if (!sede.getEstado().equals(EstadoSede.ACTIVA)) {
            throw new ErrorNegocio("La sede no está activa");
        }
        //validar que el campo este disponible
        if (!campo.getEstadoCampo().equals(EstadoCampo.DISPONIBLE)) {
            throw new ErrorNegocio("El campo no está disponible");
        }

        if (requestDTO.getHoraInicio() == null || requestDTO.getHoraFin() == null) {
            throw new ErrorNegocio("La hora de inicio y fin son obligatorias.");
        }

        // Validar que la fecha no sea en el pasado
        if (requestDTO.getFechaReserva().isBefore(LocalDate.now())) {
            throw new ErrorNegocio("No se pueden hacer reservas en fechas pasadas");
        }


        // Validar que la hora de inicio sea antes de la hora fin
        if (!requestDTO.getHoraInicio().isBefore(requestDTO.getHoraFin())) {
            throw new ErrorNegocio("La hora de inicio debe ser antes de la hora fin");
        }

        // Validar duración mínima ( 1 hora)
        Duration duracion = Duration.between(requestDTO.getHoraInicio(), requestDTO.getHoraFin());
        if (duracion.toHours() < 1) {
            throw new ErrorNegocio("La reserva debe durar al menos 1 hora");
        }

        // Validar horario de la sede ( 8:00 AM - 10:00 PM)
        if (requestDTO.getHoraInicio().isBefore(LocalTime.of(8, 0)) ||
                requestDTO.getHoraFin().isAfter(LocalTime.of(22, 0))) {
            throw new ErrorNegocio("El horario de reserva debe ser entre 8:00 AM y 10:00 PM");
        }


        if (repository.existonflictoDeReservacion(
                requestDTO.getIdCampo(),
                requestDTO.getFechaReserva(),
                requestDTO.getHoraInicio(),
                requestDTO.getHoraFin())) {
            throw new ErrorNegocio("hay una reserva dentro de ese rango de hora en ese campo");
        }

            Reserva reserva = mapper.toEntityMyR(requestDTO, campo, cliente);
            // Calcular el costo
            BigDecimal precioTotal = calcularCostoReserva(reserva, campo);
            reserva.setPrecioReserva(precioTotal);
            // Guardar reserva
            Reserva reservaGuardada = repository.save(reserva);
            return mapper.toDTO(reservaGuardada);
        }



    //metodo para cliente
    @Override
    public List<ReservaResponseDTO> listaporCliente(Long codClie) {
        return repository.findByCliente_IdCliente(codClie).stream().map(mapper::toDTO).toList();
    }

    // nuevos metodos
    @Override
    public ReservaResponseDTO findById(Long idReserva) {
        Reserva reserva = repository.findById(idReserva)
                .orElseThrow(() -> new ErrorNegocio("Reserva no encontrada"));
        return mapper.toDTO(reserva);

    }

    @Override
    public ReservaResponseDTO update(Long idReserva, ReservaRequestDTO requestDTO) {
        Reserva reserva = repository.findById(idReserva)
                .orElseThrow(() -> new ErrorNegocio("Reserva no encontrada"));

        Campo campo = repositoryCampo.findById(requestDTO.getIdCampo())
                .orElseThrow(() -> new ErrorNegocio("Campo no encontrado"));
        Cliente cliente = clienteRepository.findById(requestDTO.getIdCliente())
                .orElseThrow(() -> new ErrorNegocio("Cliente no encontrado"));
        // Validar las fechas y horas antes de calcular costo
        validarFechasYHoras(requestDTO);

        reserva.setCampo(campo);
        reserva.setCliente(cliente);
        reserva.setFechaReserva(requestDTO.getFechaReserva());
        reserva.setHoraInicio(requestDTO.getHoraInicio());
        reserva.setHoraFin(requestDTO.getHoraFin());

        BigDecimal precioTotal = calcularCostoReserva(reserva, campo);
        reserva.setPrecioReserva(precioTotal);

        Reserva reservaActualizada = repository.save(reserva);
        return mapper.toDTO(reservaActualizada);

    }

    @Override
    public void deleteByCliente(Long idReserva, String username) {
        Reserva reserva = repository.findById(idReserva)
                .orElseThrow(() -> new ErrorNegocio("Reserva no encontrada"));

        Cliente cliente = clienteRepository.findByPersona_Usuario_UserName(username)
                .orElseThrow(() -> new ErrorNegocio("No se encontró cliente"));

        if (!reserva.getCliente().getIdCliente().equals(cliente.getIdCliente())) {
            throw new ErrorNegocio("No puedes cancelar reservas que no te pertenecen");
        }

        reserva.setEstadoReserva(EstadoReserva.CANCELADA);
        repository.save(reserva);
    }

    @Override
    public void deleteByAdmin(Long idReserva) {
        Reserva reserva = repository.findById(idReserva)
                .orElseThrow(() -> new ErrorNegocio("Reserva no encontrada"));

        reserva.setEstadoReserva(EstadoReserva.CANCELADA);
        repository.save(reserva);
    }

    @Override
    public List<ReservaResponseDTO> verMisReservas() {

        // 1. Obtener el username del usuario autenticado
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();

        // 2. Buscar las reservas del cliente por su username
        return repository.findByCliente_Persona_Usuario_UserName(username)
                .stream()
                .map(mapper::toDTO)
                .toList();
    }



//validaciones para registro
private void validarFechasYHoras(ReservaRequestDTO requestDTO) {
    if (requestDTO.getHoraInicio() == null || requestDTO.getHoraFin() == null) {
        throw new ErrorNegocio("La hora de inicio y fin son obligatorias.");
    }

    // Validar que la fecha no sea en el pasado
    if (requestDTO.getFechaReserva().isBefore(LocalDate.now())) {
        throw new ErrorNegocio("No se pueden hacer reservas en fechas pasadas");
    }


    // Validar que la hora de inicio sea antes de la hora fin
    if (!requestDTO.getHoraInicio().isBefore(requestDTO.getHoraFin())) {
        throw new ErrorNegocio("La hora de inicio debe ser antes de la hora fin");
    }

    // Validar duración mínima ( 1 hora)
    Duration duracion = Duration.between(requestDTO.getHoraInicio(), requestDTO.getHoraFin());
    if (duracion.toHours() < 1) {
        throw new ErrorNegocio("La reserva debe durar al menos 1 hora");
    }

    // Validar horario de la sede ( 8:00 AM - 10:00 PM)
    if (requestDTO.getHoraInicio().isBefore(LocalTime.of(8, 0)) ||
            requestDTO.getHoraFin().isAfter(LocalTime.of(22, 0))) {
        throw new ErrorNegocio("El horario de reserva debe ser entre 8:00 AM y 10:00 PM");
    }



    if (repository.existonflictoDeReservacion(
            requestDTO.getIdCampo(),
            requestDTO.getFechaReserva(),
            requestDTO.getHoraInicio(),
            requestDTO.getHoraFin())) {
        throw new ErrorNegocio("hay una reserva dentro de ese rango de hora en ese campo");
    }






}

    public BigDecimal calcularCostoReserva(Reserva reserva, Campo campo) {
        Long totalMinutos = ChronoUnit.MINUTES.between(reserva.getHoraInicio(), reserva.getHoraFin());

        if (totalMinutos <= 0) {
            throw new ErrorNegocio("La duración debe ser mayor a 0 minutos");
        }
        BigDecimal horasDecimales = BigDecimal.valueOf(totalMinutos / 60.0);
        return campo.getPrecioHora().multiply(horasDecimales);
    }




}
