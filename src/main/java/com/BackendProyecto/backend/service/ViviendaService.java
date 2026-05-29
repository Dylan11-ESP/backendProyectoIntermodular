package com.BackendProyecto.backend.service;
import com.BackendProyecto.backend.model.Reserva;
import com.BackendProyecto.backend.model.Vivienda;
import com.BackendProyecto.backend.repository.IntercambioRepository;
import com.BackendProyecto.backend.repository.ViviendaRepository;
import com.BackendProyecto.backend.repository.ReservaRepository;
import com.BackendProyecto.backend.repository.MensajeRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ViviendaService {
    private final ViviendaRepository viviendaRepository;
    private final IntercambioRepository intercambioRepository;
    private final ReservaRepository reservaRepository;
    private final MensajeRepository mensajeRepository;

    public ViviendaService(ViviendaRepository viviendaRepository, IntercambioRepository intercambioRepository,ReservaRepository reservaRepository,MensajeRepository mensajeRepository) {
        this.viviendaRepository = viviendaRepository;
        this.intercambioRepository = intercambioRepository;
        this.reservaRepository = reservaRepository;
         this.mensajeRepository = mensajeRepository;
    }

    public Vivienda guardar(Vivienda vivienda) {
    if ("INTERCAMBIO".equals(vivienda.getTipo())) {
        vivienda.setPrecioNoche(null);
    }
        return viviendaRepository.save(vivienda);
    }

    public List<Vivienda> obtenerTodas() {
        return viviendaRepository.findAll();
    }

    public Vivienda obtenerPorId(Long id) {
        return viviendaRepository.findById(id).orElse(null);
    }

    public List<Vivienda> obtenerPorUsuario(Long usuarioId) {
        return viviendaRepository.findByUsuarioId(usuarioId);
    }

    public List<Vivienda> obtenerPorCiudad(String ciudad) {
        return viviendaRepository.findByCiudad(ciudad);
    }

    public Vivienda actualizar(Vivienda vivienda) {
        return viviendaRepository.save(vivienda);
    }

public void eliminar(Long id) {
    Vivienda vivienda = viviendaRepository.findById(id).orElse(null);
    if (vivienda == null) {
        return;
    }
    
    mensajeRepository.findByViviendaId(id).forEach(m -> mensajeRepository.delete(m));
    
    for (Reserva reserva : vivienda.getReservas()) {
        intercambioRepository.findByReservaOrigen(reserva).forEach(i -> intercambioRepository.delete(i));
        intercambioRepository.findByReservaDestino(reserva).forEach(i -> intercambioRepository.delete(i));
        reservaRepository.delete(reserva);
    }
    
    viviendaRepository.deleteById(id);
}

    public Vivienda valorar(Long id, int puntuacion) {
        Vivienda vivienda = viviendaRepository.findById(id).orElse(null);
        if (vivienda == null) return null;
        int num = vivienda.getNumValoraciones() == null ? 0 : vivienda.getNumValoraciones();
        double mediaActual = vivienda.getPuntuacionMedia() == null ? 0 : vivienda.getPuntuacionMedia();
        double nuevaMedia = (mediaActual * num + puntuacion) / (num + 1);
        vivienda.setPuntuacionMedia(Math.round(nuevaMedia * 10.0) / 10.0);
        vivienda.setNumValoraciones(num + 1);
        return viviendaRepository.save(vivienda);
    }
    public List<Vivienda> obtenerRanking() {
        return viviendaRepository.findAll().stream()
            .filter(v -> v.getActiva() && v.getNumValoraciones() > 0)
            .sorted((a, b) -> Double.compare(b.getPuntuacionMedia(), a.getPuntuacionMedia()))
            .limit(10)
            .collect(Collectors.toList());
    }
}