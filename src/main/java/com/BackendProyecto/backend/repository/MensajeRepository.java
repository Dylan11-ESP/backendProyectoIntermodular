package com.BackendProyecto.backend.repository;

import com.BackendProyecto.backend.model.Mensaje;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface MensajeRepository extends JpaRepository<Mensaje, Long> {
    List<Mensaje> findByReceptorId(Long receptorId);
    List<Mensaje> findByEmisorId(Long emisorId);
    List<Mensaje> findByViviendaId(Long viviendaId);
}