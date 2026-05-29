package com.BackendProyecto.backend.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Data;
import java.time.LocalDateTime;
import java.util.List;
import java.util.ArrayList;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@Data
@Entity
@Table(name = "viviendas")
public class Vivienda {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne
    @JoinColumn(name = "usuario_id", nullable = false)
    @JsonIgnoreProperties("viviendas")
    private Usuario usuario;

    @NotBlank(message = "El título es obligatorio")
    @Size(max = 100, message = "El título no puede superar los 100 caracteres")
    @Column(nullable = false)
    private String titulo;

    @NotBlank(message = "La descripción es obligatoria")
    @Size(max = 1000, message = "La descripción no puede superar los 1000 caracteres")
    @Column(nullable = false, length = 1000)
    private String descripcion;

    @NotBlank(message = "La dirección es obligatoria")
    @Column(nullable = false)
    private String direccion;

    @NotBlank(message = "La ciudad es obligatoria")
    @Column(nullable = false)
    private String ciudad;

    @NotBlank(message = "El país es obligatorio")
    @Column(nullable = false)
    private String pais;

    private Double latitud;

    private Double longitud;

    @NotNull(message = "La capacidad es obligatoria")
    @Min(value = 1, message = "La capacidad mínima es 1 persona")
    @Max(value = 20, message = "La capacidad máxima es 20 personas")
    @Column(nullable = false)
    private Integer capacidad;
    
    @DecimalMin(value = "0.0", message = "El precio no puede ser negativo")
    private Double precioNoche;

    @NotBlank(message = "El tipo es obligatorio")
    @Pattern(regexp = "ALQUILER|INTERCAMBIO", message = "El tipo debe ser ALQUILER o INTERCAMBIO")
    @Column(nullable = false)
    private String tipo;
    
    @DecimalMin(value = "0.0", message = "La puntuación no puede ser negativa")
    @DecimalMax(value = "5.0", message = "La puntuación máxima es 5")
    private Double puntuacionMedia;

    @Column(nullable = false)
    private Boolean activa = true;
    
    @Column(nullable = false)
    private Integer numValoraciones = 0;

    @Column(nullable = false, updatable = false)
    private LocalDateTime creadoEn = LocalDateTime.now();
    @JsonIgnore
@OneToMany(mappedBy = "vivienda")
private List<Reserva> reservas = new ArrayList<>();
}