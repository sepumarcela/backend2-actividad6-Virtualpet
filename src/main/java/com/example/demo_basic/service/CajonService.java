package com.example.demo_basic.service;

import com.example.demo_basic.model.entity.Cajon;
import com.example.demo_basic.repository.CajonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.NoSuchElementException;

@Service
public class CajonService {

    @Autowired
    private CajonRepository cajonRepository;

    public List<Cajon> findAll() {
        return cajonRepository.findAll();
    }

    public Cajon findById(Long id) {
        return findEntity(id);
    }

    @Transactional
    public Cajon save(Cajon request) {
        return cajonRepository.save(request);
    }

    @Transactional
    public Cajon update(Long id, Cajon request) {
        Cajon cajon = findEntity(id);
        cajon.setNumero(request.getNumero());
        cajon.setTipo(request.getTipo());
        cajon.setOcupado(request.getOcupado());
        return cajonRepository.save(cajon);
    }

    @Transactional
    public void delete(Long id) {
        findEntity(id);
        cajonRepository.deleteById(id);
    }

    public Cajon findEntity(Long id) {
        return cajonRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Cajón no encontrado con id: " + id));
    }
}
