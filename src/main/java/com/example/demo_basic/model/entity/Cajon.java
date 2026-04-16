package com.example.demo_basic.model.entity;

import com.example.demo_basic.model.enums.TipoVehiculo;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "cajones")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Cajon extends BaseEntity {

    @Column(name = "numero", nullable = false, unique = true)
    private Integer numero;

    @Enumerated(EnumType.STRING)
    @Column(name = "tipo", nullable = false, length = 10)
    private TipoVehiculo tipo;

    @Column(name = "ocupado", nullable = false)
    private Boolean ocupado = false;
}
