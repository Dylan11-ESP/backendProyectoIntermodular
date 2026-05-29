package com.BackendProyecto.backend.controller;

import com.BackendProyecto.backend.model.Reserva;
import com.BackendProyecto.backend.service.ReservaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api")
public class ReservaController {

    private final ReservaService reservaService;

    public ReservaController(ReservaService reservaService) {
        this.reservaService = reservaService;
    }

    @GetMapping("/reservas")
    public List<Reserva> listarReservas() {
        return reservaService.obtenerTodas();
    }

    @GetMapping("/reservas/{id}")
    public Reserva obtenerReserva(@PathVariable Long id) {
        return reservaService.obtenerPorId(id);
    }

    @GetMapping("/usuarios/{usuarioId}/reservas")
    public List<Reserva> listarPorUsuario(@PathVariable Long usuarioId) {
        return reservaService.obtenerPorUsuario(usuarioId);
    }

    @GetMapping("/viviendas/{viviendaId}/reservas")
    public List<Reserva> listarPorVivienda(@PathVariable Long viviendaId) {
        return reservaService.obtenerPorVivienda(viviendaId);
    }

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping("/reservas")
    public Reserva crearReserva(@Valid @RequestBody Reserva reserva) {
        reserva.setId(null);
        return reservaService.guardar(reserva);
    }

    @PutMapping("/reservas/{id}")
    public Reserva editarReserva(@PathVariable Long id, @Valid @RequestBody Reserva reserva) {
        reserva.setId(id);
        return reservaService.actualizar(reserva);
    }

    @ResponseStatus(HttpStatus.NO_CONTENT)
    @DeleteMapping("/reservas/{id}")
    public void borrarReserva(@PathVariable Long id) {
        reservaService.eliminar(id);
    }
}