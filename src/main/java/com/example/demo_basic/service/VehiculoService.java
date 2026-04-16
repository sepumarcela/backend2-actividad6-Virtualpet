package com.example.demo_basic.service;

import com.example.demo_basic.model.entity.Vehiculo;
import com.example.demo_basic.repository.VehiculoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.NoSuchElementException;

@Service
public class VehiculoService {

    @Autowired
    private VehiculoRepository vehiculoRepository;

    public List<Vehiculo> findAll() {
        return vehiculoRepository.findAll();
    }

    public Vehiculo findById(Long id) {
        return findEntity(id);
    }

    @Transactional
    public Vehiculo save(Vehiculo request) {
        return vehiculoRepository.save(request);
    }

    @Transactional
    public Vehiculo update(Long id, Vehiculo request) {
        Vehiculo vehiculo = findEntity(id);
        vehiculo.setPlaca(request.getPlaca());
        vehiculo.setTipo(request.getTipo());
        return vehiculoRepository.save(vehiculo);
    }

    @Transactional
    public void delete(Long id) {
        findEntity(id);
        vehiculoRepository.deleteById(id);
    }

    public Vehiculo findEntity(Long id) {
        return vehiculoRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Vehículo no encontrado con id: " + id));
    }
}
