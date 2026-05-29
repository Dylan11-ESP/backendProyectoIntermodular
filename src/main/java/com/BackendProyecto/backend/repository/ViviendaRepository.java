package com.BackendProyecto.backend.repository;

import com.BackendProyecto.backend.model.Vivienda;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ViviendaRepository extends JpaRepository<Vivienda, Long> {
    List<Vivienda> findByUsuarioId(Long usuarioId);
    List<Vivienda> findByCiudad(String ciudad);
}