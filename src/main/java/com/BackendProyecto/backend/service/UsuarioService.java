package com.BackendProyecto.backend.service;

import com.BackendProyecto.backend.model.Usuario;
import com.BackendProyecto.backend.repository.UsuarioRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import com.BackendProyecto.backend.repository.ReservaRepository;
import com.BackendProyecto.backend.repository.MensajeRepository;
import com.BackendProyecto.backend.repository.IntercambioRepository;
import com.BackendProyecto.backend.repository.ViviendaRepository;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;
    private final ReservaRepository reservaRepository;
    private final MensajeRepository mensajeRepository;
    private final IntercambioRepository intercambioRepository;
    private final ViviendaRepository viviendaRepository;

    public UsuarioService(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder,
        ReservaRepository reservaRepository, MensajeRepository mensajeRepository,
        IntercambioRepository intercambioRepository, ViviendaRepository viviendaRepository) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
        this.reservaRepository = reservaRepository;
        this.mensajeRepository = mensajeRepository;
        this.intercambioRepository = intercambioRepository;
        this.viviendaRepository = viviendaRepository;
    }

    public Usuario registrar(Usuario usuario) {
        usuario.setPassword(passwordEncoder.encode(usuario.getPassword()));
        return usuarioRepository.save(usuario);
    }

    public List<Usuario> obtenerTodos() {
        return usuarioRepository.findAll();
    }

    public Usuario obtenerPorId(Long id) {
        return usuarioRepository.findById(id).orElse(null);
    }

    public Usuario obtenerPorEmail(String email) {
        return usuarioRepository.findByEmail(email);
    }

    @Transactional
    public Usuario actualizar(Usuario usuario) {
        Usuario existente = usuarioRepository.findById(usuario.getId())
            .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        existente.setNombre(usuario.getNombre());
        existente.setApellidos(usuario.getApellidos());
        existente.setEmail(usuario.getEmail());
        existente.setTelefono(usuario.getTelefono());
        existente.setFotoPerfil(usuario.getFotoPerfil());
        existente.setVerificado(usuario.getVerificado());
        existente.setRol(usuario.getRol());

        return usuarioRepository.save(existente);
    }

        @Transactional
    public void eliminar(Long id) {
        reservaRepository.findByUsuarioId(id).forEach(reserva -> {
            intercambioRepository.findByReservaOrigen(reserva).forEach(intercambioRepository::delete);
            intercambioRepository.findByReservaDestino(reserva).forEach(intercambioRepository::delete);
            reservaRepository.delete(reserva);
        });

        mensajeRepository.findByEmisorId(id).forEach(mensajeRepository::delete);
        mensajeRepository.findByReceptorId(id).forEach(mensajeRepository::delete);

        viviendaRepository.findByUsuarioId(id).forEach(vivienda -> {
            mensajeRepository.findByViviendaId(vivienda.getId()).forEach(mensajeRepository::delete);
            vivienda.getReservas().forEach(reserva -> {
                intercambioRepository.findByReservaOrigen(reserva).forEach(intercambioRepository::delete);
                intercambioRepository.findByReservaDestino(reserva).forEach(intercambioRepository::delete);
                reservaRepository.delete(reserva);
            });
            viviendaRepository.delete(vivienda);
        });

        usuarioRepository.deleteById(id);
    }


    public boolean cambiarPassword(Long id, String passwordActual, String passwordNueva) {
        Usuario usuario = usuarioRepository.findById(id).orElse(null);
        if (usuario == null) return false;
        if (!passwordEncoder.matches(passwordActual, usuario.getPassword())) return false;
        usuario.setPassword(passwordEncoder.encode(passwordNueva));
        usuarioRepository.save(usuario);
        return true;
    }
}