package com.example.demo_basic.controller;

import com.example.demo_basic.model.entity.Cajon;
import com.example.demo_basic.service.CajonService;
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
@RequestMapping("/api/cajones")
@Tag(name = "Cajones", description = "Gestión de cajones del parqueadero")
public class CajonController {

    @Autowired
    private CajonService cajonService;

    @Operation(summary = "Obtener todos los cajones")
    @GetMapping
    public List<Cajon> getAll() {
        return cajonService.findAll();
    }

    @Operation(summary = "Obtener un cajón por ID")
    @GetMapping("/{id}")
    public Cajon getById(@PathVariable Long id) {
        return cajonService.findById(id);
    }

    @Operation(summary = "Crear un cajón")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Cajon create(@RequestBody Cajon request) {
        return cajonService.save(request);
    }

    @Operation(summary = "Actualizar un cajón")
    @PutMapping("/{id}")
    public Cajon update(@PathVariable Long id, @RequestBody Cajon request) {
        return cajonService.update(id, request);
    }

    @Operation(summary = "Eliminar un cajón")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        cajonService.delete(id);
    }
}
