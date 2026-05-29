package com.BackendProyecto.backend.service;

import com.BackendProyecto.backend.model.Intercambio;
import com.BackendProyecto.backend.repository.IntercambioRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import com.BackendProyecto.backend.repository.ReservaRepository;
import jakarta.transaction.Transactional;

@Service
public class IntercambioService {

    private final IntercambioRepository intercambioRepository;
    private final ReservaRepository reservaRepository;

    public IntercambioService(IntercambioRepository intercambioRepository, ReservaRepository reservaRepository) {
        this.intercambioRepository = intercambioRepository;
        this.reservaRepository = reservaRepository;
    }

    @Transactional
    public Intercambio guardar(Intercambio intercambio) {
        if (intercambio.getReservaOrigen() != null && intercambio.getReservaOrigen().getId() != null) {
            intercambio.setReservaOrigen(
                reservaRepository.findById(intercambio.getReservaOrigen().getId())
                    .orElseThrow(() -> new RuntimeException("ReservaOrigen no encontrada"))
            );
        }
        if (intercambio.getReservaDestino() != null && intercambio.getReservaDestino().getId() != null) {
            intercambio.setReservaDestino(
                reservaRepository.findById(intercambio.getReservaDestino().getId())
                    .orElseThrow(() -> new RuntimeException("ReservaDestino no encontrada"))
            );
        }
        return intercambioRepository.save(intercambio);
    }

    public List<Intercambio> obtenerTodos() {
        return intercambioRepository.findAll();
    }

    public Intercambio obtenerPorId(Long id) {
        return intercambioRepository.findById(id).orElse(null);
    }

    public Intercambio actualizar(Intercambio intercambio) {
        return intercambioRepository.save(intercambio);
    }

    public void eliminar(Long id) {
        intercambioRepository.deleteById(id);
    }
}