package com.BackendProyecto.backend.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Data;
import java.time.LocalDateTime;
import java.util.List;
import java.util.ArrayList;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.BackendProyecto.backend.model.Mensaje;

@Data
@Entity
@Table(name = "usuarios")
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El nombre es obligatorio")
    @Column(nullable = false)
    private String nombre;

    @NotBlank(message = "Los apellidos son obligatorios")
    @Column(nullable = false)
    private String apellidos;

    @NotBlank(message = "El email es obligatorio")
    @Email(message = "El email no tiene un formato válido")
    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String password;

    @Pattern(regexp = "^[0-9]{9}$", message = "El teléfono debe tener 9 dígitos")
    private String telefono;

    private String fotoPerfil;

    @Column(nullable = false)
    private Boolean verificado = false;

    @Column(nullable = false)
    private String rol = "Usuario";

    @Column(nullable = false, updatable = false)
    private LocalDateTime creadoEn = LocalDateTime.now();
    
    @JsonIgnoreProperties("usuario")
    @OneToMany(mappedBy = "usuario", cascade = CascadeType.ALL,orphanRemoval = true)
    private List<Vivienda> viviendas = new ArrayList<>();
    
    @JsonIgnore
    @OneToMany(mappedBy = "usuario", cascade = CascadeType.ALL,orphanRemoval = true)
    private List<Reserva> reservas = new ArrayList<>();
    
    @JsonIgnore
@OneToMany(mappedBy = "emisor", cascade = CascadeType.ALL, orphanRemoval = true)
private List<Mensaje> mensajesEnviados = new ArrayList<>();

@JsonIgnore
@OneToMany(mappedBy = "receptor", cascade = CascadeType.ALL, orphanRemoval = true)
private List<Mensaje> mensajesRecibidos = new ArrayList<>();
}