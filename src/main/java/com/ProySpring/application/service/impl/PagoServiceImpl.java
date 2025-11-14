package com.ProySpring.application.service.impl;

import com.ProySpring.application.exception.ErrorNegocio;
import com.ProySpring.application.mapper.IPagoMapper;
import com.ProySpring.application.service.IPagoService;
import com.ProySpring.domain.model.estados.EstadoMetodoPago;
import com.ProySpring.domain.model.estados.EstadoPago;
import com.ProySpring.domain.model.estados.EstadoReserva;
import com.ProySpring.domain.model.personasAndAcceso.Cliente;
import com.ProySpring.domain.model.reserva.MetodoDePago;
import com.ProySpring.domain.model.reserva.Pago;
import com.ProySpring.domain.model.reserva.Reserva;
import com.ProySpring.domain.repository.Acceso.IClienteRepository;
import com.ProySpring.domain.repository.reserva.IMetododePagoRepository;
import com.ProySpring.domain.repository.reserva.IPagoRepository;
import com.ProySpring.domain.repository.reserva.IReservaRepository;
import com.ProySpring.web.dto.request.reserva.PagoRequestDTO;
import com.ProySpring.web.dto.requestCreacionCliente.PagarMiReservaRequestDTO;
import com.ProySpring.web.dto.requestEstados.UpdatePagoDTO;
import com.ProySpring.web.dto.response.reserva.PagoResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.temporal.ChronoUnit;
import java.util.List;

@RequiredArgsConstructor
@Service
public class PagoServiceImpl implements IPagoService {
    private final IPagoMapper mapper;
    private final IPagoRepository repository;
    private final IMetododePagoRepository metododePagoRepository;
    private final IReservaRepository reservaRepository;
private final IClienteRepository clienteRepository;
    @Override
    public PagoResponseDTO create(PagoRequestDTO requestDTO) {
        if (requestDTO.getIdMetodoPago() == null){
            throw new ErrorNegocio("Id no pueden ser nulos");
        }
        MetodoDePago metodoDePago = metododePagoRepository.findById(requestDTO.getIdMetodoPago())
                .orElseThrow(() -> new ErrorNegocio("Metodo de pago no encontrado"));
        Reserva reserva = reservaRepository.findById(requestDTO.getIdReserva())
                .orElseThrow(() -> new ErrorNegocio("Reserva no encontrada"));

        Pago pago = mapper.toEntity(requestDTO, metodoDePago, reserva);

        BigDecimal montoapagar = calcularMontodePago(pago, metodoDePago);
        pago.setMontoPago(montoapagar);
pago.setEstadoPago(EstadoPago.EN_ESPERA);
        Pago pagorealizado = repository.save(pago);
        return mapper.toDto(pagorealizado);
    }

    @Override
    public List<PagoResponseDTO> lista() {
        return repository.findAll().stream().map(mapper::toDto).toList();
    }

    @Override
    public PagoResponseDTO actualizarEstadoPago(Long id, UpdatePagoDTO updatePagoDTO) {
        Pago pago=repository.findById(id).orElseThrow(()-> new ErrorNegocio("no se encontro el pago"));
        if(pago.getEstadoPago().equals(updatePagoDTO.getEstadoPago())){
            throw  new ErrorNegocio("El estadpo de pago es el mismo");
        }
        pago.setEstadoPago(updatePagoDTO.getEstadoPago());
        repository.save(pago);
        return mapper.toDto(pago);
    }

    @Override
    public PagoResponseDTO obtenerPorId(Long id) {
        Pago pago=repository.findById(id).orElseThrow(()-> new ErrorNegocio("No se encontro el id "));

        return mapper.toDto(pago);
    }

    @Override
    public List<PagoResponseDTO> verMisPagosCli() {
        // Obtenemos el username del usuario autenticado (CORREGIDO)
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();

        //  Buscamos el cliente por su username
        Cliente cliente = clienteRepository.findByPersona_Usuario_UserName(username)
                .orElseThrow(() -> new ErrorNegocio("Cliente no encontrado"));

        // Buscamos los pagos del cliente
        return repository.findByReserva_Cliente_idCliente(cliente.getIdCliente())
                .stream()
                .map(mapper::toDto).toList();

    }

    @Override
    public PagoResponseDTO createMiPago(PagarMiReservaRequestDTO requestDTO) {
        // Obtenemos el cliente autenticado
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();

        //  Buscar el cliente por username
        Cliente cliente = clienteRepository.findByPersona_Usuario_UserName(username)
                .orElseThrow(() -> new ErrorNegocio("Cliente no encontrado"));

        //  Validaamos que la reserva exista
        Reserva reserva = reservaRepository.findById(requestDTO.getIdReserva())
                .orElseThrow(() -> new ErrorNegocio("Reserva no encontrada"));

        //  Verificamos que la reserva pertenece al cliente autenticado
        if (!reserva.getCliente().getIdCliente().equals(cliente.getIdCliente())) {
            throw new ErrorNegocio("No puedes pagar reservas de otros clientes");
        }

        //  Validamos que la reserva esté pendiente de pago
        if (!reserva.getEstadoReserva().equals(EstadoReserva.PENDIENTE)) {
            throw new ErrorNegocio("La reserva no está pendiente de pago");
        }

        //  Validamos método de pago
        MetodoDePago metodoPago = metododePagoRepository.findById(requestDTO.getIdMetodoPago())
                .orElseThrow(() -> new ErrorNegocio("Método de pago no encontrado"));

        //Validamos que el metodo de pago este activo
        if (!metodoPago.getEstadoMetodoPago().equals(EstadoMetodoPago.ACTIVO)) {
            throw new ErrorNegocio("Método de pago no disponible");
        }

        Pago pago = mapper.toEntityMiPago(requestDTO, metodoPago, reserva);
//actualizamos y colocamos valores a los atributos
        BigDecimal montoapagar = calcularMontodePago(pago, metodoPago);
        pago.setMontoPago(montoapagar);
        pago.setEstadoPago(EstadoPago.EN_ESPERA);
        reserva.setEstadoReserva(EstadoReserva.EN_ESPERA);

        Pago pagorealizado = repository.save(pago);
        return mapper.toDto(pagorealizado);
    }


    //METODOS DE CALCULO

    public BigDecimal calcularMontodePago(Pago pago, MetodoDePago metodoDePago) {
        Reserva reserva = pago.getReserva();

        // 1. Validar que el método de pago esté activo
        if (metodoDePago.getEstadoMetodoPago() != EstadoMetodoPago.ACTIVO) {
            throw new ErrorNegocio("El método de pago está inactivo: " + metodoDePago.getNombreMetodo());
        }

        // 2. Calcular monto base
        Long totalMinutos = ChronoUnit.MINUTES.between(reserva.getHoraInicio(), reserva.getHoraFin());
        if (totalMinutos <= 0) {
            throw new ErrorNegocio("La duración debe ser mayor a 0 minutos");
        }
        double horasDecimales = totalMinutos / 60.0;
        BigDecimal montoBase = reserva.getCampo().getPrecioHora().multiply(BigDecimal.valueOf(horasDecimales));

        // 3. Ajustar según método de pago
        BigDecimal montoFinal;
        switch (metodoDePago.getNombreMetodo()) {
            case "Efectivo":
                montoFinal = montoBase.multiply(BigDecimal.valueOf(0.95)); // 5% descuento
                break;
            case "Tarjeta de Crédito":
                montoFinal = montoBase.multiply(BigDecimal.valueOf(1.03)); // 3% recargo
                break;
            case "Transferencia Bancaria":
                montoFinal = montoBase.multiply(BigDecimal.valueOf(0.98)); // 2% descuento
                break;
            case "PayPal":
                montoFinal = montoBase.multiply(BigDecimal.valueOf(1.05)); // 5% recargo
                break;
            default:
                throw new ErrorNegocio("Método de pago no válido: " + metodoDePago.getNombreMetodo());
        }
        return montoFinal;
    }
}
