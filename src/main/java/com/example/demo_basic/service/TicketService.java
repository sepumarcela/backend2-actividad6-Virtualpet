package com.example.demo_basic.service;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.NoSuchElementException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.demo_basic.model.entity.Cajon;
import com.example.demo_basic.model.entity.Ticket;
import com.example.demo_basic.model.entity.Vehiculo;
import com.example.demo_basic.repository.TicketRepository;

@Service
public class TicketService {

    private static final double VALOR_POR_HORA = 1000.0;
    private static final long MINUTOS_GRACIA = 15;

    @Autowired
    private TicketRepository ticketRepository;

    @Autowired
    private VehiculoService vehiculoService;

    @Autowired
    private CajonService cajonService;

    public List<Ticket> findAll() {
        return ticketRepository.findAll();
    }

    public Ticket findById(Long id) {
        return findEntity(id);
    }

    public List<Ticket> findByVehiculo(Long vehiculoId) {
        return ticketRepository.findByVehiculoId(vehiculoId);
    }

    public List<Ticket> findByCajon(Long cajonId) {
        return ticketRepository.findByCajonId(cajonId);
    }

    // 1. Registrar entrada
    @Transactional
    public Ticket registrarEntrada(Ticket request) {
        Vehiculo vehiculo = vehiculoService.findEntity(request.getVehiculo().getId());
        Cajon cajon = cajonService.findEntity(request.getCajon().getId());

        validarTipoCoincide(vehiculo, cajon);
        validarCajonDisponible(cajon);

        request.setVehiculo(vehiculo);
        request.setCajon(cajon);
        request.setHoraEntrada(LocalDateTime.now());
        request.setHoraSalida(null);
        request.setValorPagado(null);

        cajon.setOcupado(true);
        cajonService.save(cajon);

        return ticketRepository.save(request);
    }

    // 2. Registrar salida
    @Transactional
    public Ticket registrarSalida(Long id) {
        Ticket ticket = findEntity(id);

        if (ticket.getHoraSalida() != null) {
            throw new IllegalArgumentException("Este ticket ya tiene registrada una salida.");
        }

        LocalDateTime horaSalida = LocalDateTime.now();
        ticket.setHoraSalida(horaSalida);

        long minutosEstadia = ChronoUnit.MINUTES.between(ticket.getHoraEntrada(), horaSalida);

        double valor;
        if (minutosEstadia < MINUTOS_GRACIA) {
            valor = 0.0;
        } else {
            long horas = (long) Math.ceil(minutosEstadia / 60.0);
            valor = horas * VALOR_POR_HORA;
        }

        ticket.setValorPagado(valor);
        return ticketRepository.save(ticket);
    }

    // 3. Confirmar pago
    @Transactional
    public Ticket confirmarPago(Long id) {
        Ticket ticket = findEntity(id);

        if (ticket.getHoraSalida() == null) {
            throw new IllegalArgumentException("Debe registrar la salida antes de confirmar el pago.");
        }

        if (ticket.getValorPagado() == null) {
            throw new IllegalArgumentException("El ticket no tiene un valor calculado.");
        }

        Cajon cajon = cajonService.findEntity(ticket.getCajon().getId());

        // 🔥 VALIDACIÓN DE DOBLE PAGO
        if (Boolean.FALSE.equals(cajon.getOcupado())) {
            throw new IllegalArgumentException("El cajón ya está liberado.");
        }

        cajon.setOcupado(false);
        cajonService.save(cajon);

        return ticket;
    }

    @Transactional
    public void delete(Long id) {
        findEntity(id);
        ticketRepository.deleteById(id);
    }

    private void validarTipoCoincide(Vehiculo vehiculo, Cajon cajon) {
        if (vehiculo.getTipo() != cajon.getTipo()) {
            throw new IllegalArgumentException(
                "El tipo del vehículo (" + vehiculo.getTipo() + 
                ") no coincide con el tipo del cajón (" + cajon.getTipo() + ")."
            );
        }
    }

    private void validarCajonDisponible(Cajon cajon) {
        if (Boolean.TRUE.equals(cajon.getOcupado())) {
            throw new IllegalArgumentException("El cajón número " + cajon.getNumero() + " ya está ocupado.");
        }
    }

    private Ticket findEntity(Long id) {
        return ticketRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Ticket no encontrado con id: " + id));
    }
}