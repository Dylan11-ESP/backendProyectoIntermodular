package com.BackendProyecto.backend.repository;

import com.BackendProyecto.backend.model.Intercambio;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.BackendProyecto.backend.model.Reserva;
import java.util.List;


@Repository
public interface IntercambioRepository extends JpaRepository<Intercambio, Long> {
    List<Intercambio> findByReservaOrigen(Reserva reserva);
    List<Intercambio> findByReservaDestino(Reserva reserva);
}