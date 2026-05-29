package com.BackendProyecto.backend.controller;

import com.BackendProyecto.backend.model.Intercambio;
import com.BackendProyecto.backend.service.IntercambioService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api")
public class IntercambioController {

    private final IntercambioService intercambioService;

    public IntercambioController(IntercambioService intercambioService) {
        this.intercambioService = intercambioService;
    }

    @GetMapping("/intercambios")
    public List<Intercambio> listarIntercambios() {
        return intercambioService.obtenerTodos();
    }

    @GetMapping("/intercambios/{id}")
    public Intercambio obtenerIntercambio(@PathVariable Long id) {
        return intercambioService.obtenerPorId(id);
    }

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping("/intercambios")
    public Intercambio crearIntercambio(@Valid @RequestBody Intercambio intercambio) {
        intercambio.setId(null);
        return intercambioService.guardar(intercambio);
    }

    @PutMapping("/intercambios/{id}")
    public Intercambio editarIntercambio(@PathVariable Long id, @Valid @RequestBody Intercambio intercambio) {
        intercambio.setId(id);
        return intercambioService.actualizar(intercambio);
    }

    @ResponseStatus(HttpStatus.NO_CONTENT)
    @DeleteMapping("/intercambios/{id}")
    public void borrarIntercambio(@PathVariable Long id) {
        intercambioService.eliminar(id);
    }
}