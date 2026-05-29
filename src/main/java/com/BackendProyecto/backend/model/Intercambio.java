package com.BackendProyecto.backend.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "intercambios")
public class Intercambio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "origen_id", nullable = false)
    private Reserva reservaOrigen;

    @OneToOne
    @JoinColumn(name = "destino_id", nullable = false)
    private Reserva reservaDestino;

    @Column(nullable = false)
    private String estado = "Pendiente";

    @Column(nullable = false, updatable = false)
    private LocalDateTime creadoEn = LocalDateTime.now();
}