package com.duoc.spring_batch.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@Entity
@Table(name = "transacciones")
public class Transaccion {
    @Id
    private Long id;

    private LocalDate fecha;
    private Double monto;
    private String tipo;
}