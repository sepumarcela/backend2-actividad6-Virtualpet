package com.example.demo_basic.repository;

import com.example.demo_basic.model.entity.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TicketRepository extends JpaRepository<Ticket, Long> {
    List<Ticket> findByVehiculoId(Long vehiculoId);
    List<Ticket> findByCajonId(Long cajonId);
}
