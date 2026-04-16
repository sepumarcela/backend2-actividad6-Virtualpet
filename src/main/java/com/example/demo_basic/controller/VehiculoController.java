package com.example.demo_basic.controller;

import com.example.demo_basic.model.entity.Vehiculo;
import com.example.demo_basic.service.VehiculoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/vehiculos")
@Tag(name = "Vehículos", description = "Gestión de vehículos")
public class VehiculoController {

    @Autowired
    private VehiculoService vehiculoService;

    @Operation(summary = "Obtener todos los vehículos")
    @GetMapping
    public List<Vehiculo> getAll() {
        return vehiculoService.findAll();
    }

    @Operation(summary = "Obtener un vehículo por ID")
    @GetMapping("/{id}")
    public Vehiculo getById(@PathVariable Long id) {
        return vehiculoService.findById(id);
    }

    @Operation(summary = "Crear un vehículo")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Vehiculo create(@RequestBody Vehiculo request) {
        return vehiculoService.save(request);
    }

    @Operation(summary = "Actualizar un vehículo")
    @PutMapping("/{id}")
    public Vehiculo update(@PathVariable Long id, @RequestBody Vehiculo request) {
        return vehiculoService.update(id, request);
    }

    @Operation(summary = "Eliminar un vehículo")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        vehiculoService.delete(id);
    }
}
