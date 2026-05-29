package com.BackendProyecto.backend.controller;

import com.BackendProyecto.backend.model.Vivienda;
import com.BackendProyecto.backend.service.ViviendaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import java.util.Map;
import java.util.List;

@RestController
@RequestMapping("/api")
public class ViviendaController {

    private final ViviendaService viviendaService;

    public ViviendaController(ViviendaService viviendaService) {
        this.viviendaService = viviendaService;
    }

    @GetMapping("/viviendas")
    public List<Vivienda> listarViviendas() {
        return viviendaService.obtenerTodas();
    }

    @GetMapping("/viviendas/{id}")
    public Vivienda obtenerVivienda(@PathVariable Long id) {
        return viviendaService.obtenerPorId(id);
    }

    @GetMapping("/viviendas/ciudad/{ciudad}")
    public List<Vivienda> listarPorCiudad(@PathVariable String ciudad) {
        return viviendaService.obtenerPorCiudad(ciudad);
    }

    @GetMapping("/usuarios/{usuarioId}/viviendas")
    public List<Vivienda> listarPorUsuario(@PathVariable Long usuarioId) {
        return viviendaService.obtenerPorUsuario(usuarioId);
    }

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping("/viviendas")
    public Vivienda crearVivienda(@Valid @RequestBody Vivienda vivienda) {
        vivienda.setId(null);
        return viviendaService.guardar(vivienda);
    }

    @PutMapping("/viviendas/{id}")
    public Vivienda editarVivienda(@PathVariable Long id, @Valid @RequestBody Vivienda vivienda) {
        vivienda.setId(id);
        return viviendaService.actualizar(vivienda);
    }

    @ResponseStatus(HttpStatus.NO_CONTENT)
    @DeleteMapping("/viviendas/{id}")
    public void borrarVivienda(@PathVariable Long id) {
        viviendaService.eliminar(id);
    }
    
    @PutMapping("/viviendas/{id}/valorar")
    public ResponseEntity<Vivienda> valorar(@PathVariable Long id, @RequestBody Map<String, Integer> datos) {
    int puntuacion = datos.get("puntuacion");
    if (puntuacion < 1 || puntuacion > 5) return ResponseEntity.badRequest().build();
    Vivienda vivienda = viviendaService.valorar(id, puntuacion);
    if (vivienda == null) return ResponseEntity.notFound().build();
    return ResponseEntity.ok(vivienda);
    }
    
    @GetMapping("/viviendas/ranking")
    public List<Vivienda> ranking() {
        return viviendaService.obtenerRanking();
    }
    
}