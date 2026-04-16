package com.example.demo_basic.repository;

import com.example.demo_basic.model.entity.Cajon;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CajonRepository extends JpaRepository<Cajon, Long> {
}
