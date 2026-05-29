package com.BackendProyecto.backend.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Data;
import java.time.LocalDate;
import java.time.LocalDateTime;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@Data
@Entity
@Table(name = "reservas")
public class Reserva {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @JsonIgnoreProperties({"reservas", "viviendas"})
    @ManyToOne
    @JoinColumn(name = "vivienda_id", nullable = false)
    private Vivienda vivienda;
    
    @JsonIgnoreProperties({"reservas", "viviendas"})
    @ManyToOne
    @JoinColumn(name = "usuario_id", nullable = false)
    private Usuario usuario;

    @NotNull(message = "La fecha de inicio es obligatoria")
    @Column(nullable = false)
    private LocalDate fechaInicio;

    @NotNull(message = "La fecha de fin es obligatoria")
    @Column(nullable = false)
    private LocalDate fechaFin;

    @Column(nullable = false)
    private String estado = "PENDIENTE";

    private Double precioTotal;
    
    @Column(nullable = false)
    private Boolean valorado = false;

    @NotBlank(message = "El tipo es obligatorio")
    @Pattern(regexp = "ALQUILER|INTERCAMBIO", message = "El tipo debe ser Alquiler o Intercambio")
    @Column(nullable = false)
    private String tipo;

    @Column(nullable = false, updatable = false)
    private LocalDateTime creadoEn = LocalDateTime.now();
    
    @Column(nullable = false)
    private Boolean visto = false;
}