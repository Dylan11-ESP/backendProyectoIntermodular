package com.BackendProyecto.backend.service;

import com.BackendProyecto.backend.model.Mensaje;
import com.BackendProyecto.backend.repository.MensajeRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class MensajeService {

    private final MensajeRepository mensajeRepository;

    public MensajeService(MensajeRepository mensajeRepository) {
        this.mensajeRepository = mensajeRepository;
    }

    public Mensaje guardar(Mensaje mensaje) {
        return mensajeRepository.save(mensaje);
    }

    public List<Mensaje> obtenerTodos() {
        return mensajeRepository.findAll();
    }

    public Mensaje obtenerPorId(Long id) {
        return mensajeRepository.findById(id).orElse(null);
    }

    public List<Mensaje> obtenerPorReceptor(Long receptorId) {
        return mensajeRepository.findByReceptorId(receptorId);
    }

    public void eliminar(Long id) {
        mensajeRepository.deleteById(id);
    }
    
    public Mensaje actualizar(Mensaje mensaje) {
        return mensajeRepository.save(mensaje);
    }
    
    public List<Mensaje> obtenerPorEmisor(Long emisorId) {
        return mensajeRepository.findByEmisorId(emisorId);
    }
    
}