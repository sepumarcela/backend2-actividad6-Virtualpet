package com.example.demo_basic.controller;

import com.example.demo_basic.model.entity.Ticket;
import com.example.demo_basic.service.TicketService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/tickets")
@Tag(name = "Tickets", description = "Gestión de tickets del parqueadero")
public class TicketController {

    @Autowired
    private TicketService ticketService;

    @Operation(summary = "Obtener todos los tickets")
    @GetMapping
    public List<Ticket> getAll() {
        return ticketService.findAll();
    }

    @Operation(summary = "Obtener un ticket por ID")
    @GetMapping("/{id}")
    public Ticket getById(@PathVariable Long id) {
        return ticketService.findById(id);
    }

    @Operation(summary = "Obtener tickets por vehículo")
    @GetMapping("/vehiculo/{vehiculoId}")
    public List<Ticket> getByVehiculo(@PathVariable Long vehiculoId) {
        return ticketService.findByVehiculo(vehiculoId);
    }

    @Operation(summary = "Obtener tickets por cajón")
    @GetMapping("/cajon/{cajonId}")
    public List<Ticket> getByCajon(@PathVariable Long cajonId) {
        return ticketService.findByCajon(cajonId);
    }

    @Operation(summary = "Registrar entrada de un vehículo", description = "Solo requiere vehiculo.id y cajon.id en el body")
    @PostMapping("/entrada")
    @ResponseStatus(HttpStatus.CREATED)
    public Ticket registrarEntrada(@RequestBody Ticket request) {
        return ticketService.registrarEntrada(request);
    }

    @Operation(summary = "Registrar salida y calcular valor a pagar")
    @PatchMapping("/{id}/salida")
    public Ticket registrarSalida(@PathVariable Long id) {
        return ticketService.registrarSalida(id);
    }

    @Operation(summary = "Confirmar pago y liberar cajón")
    @PatchMapping("/{id}/pago")
    public Ticket confirmarPago(@PathVariable Long id) {
        return ticketService.confirmarPago(id);
    }

    @Operation(summary = "Eliminar un ticket")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        ticketService.delete(id);
    }
}
