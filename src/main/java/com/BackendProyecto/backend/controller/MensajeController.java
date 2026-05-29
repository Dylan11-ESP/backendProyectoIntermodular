package com.BackendProyecto.backend.controller;

import com.BackendProyecto.backend.model.Mensaje;
import com.BackendProyecto.backend.service.MensajeService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api")
public class MensajeController {

    private final MensajeService mensajeService;

    public MensajeController(MensajeService mensajeService) {
        this.mensajeService = mensajeService;
    }

    @GetMapping("/mensajes")
    public List<Mensaje> listarMensajes() {
        return mensajeService.obtenerTodos();
    }

    @GetMapping("/mensajes/{id}")
    public Mensaje obtenerMensaje(@PathVariable Long id) {
        return mensajeService.obtenerPorId(id);
    }

    @GetMapping("/usuarios/{receptorId}/mensajes")
    public List<Mensaje> listarPorReceptor(@PathVariable Long receptorId) {
        return mensajeService.obtenerPorReceptor(receptorId);
    }

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping("/mensajes")
    public Mensaje crearMensaje(@Valid @RequestBody Mensaje mensaje) {
        mensaje.setId(null);
        return mensajeService.guardar(mensaje);
    }

    @ResponseStatus(HttpStatus.NO_CONTENT)
    @DeleteMapping("/mensajes/{id}")
    public void borrarMensaje(@PathVariable Long id) {
        mensajeService.eliminar(id);
    }
    
    @PutMapping("/mensajes/{id}")
    public Mensaje editarMensaje(@PathVariable Long id, @Valid @RequestBody Mensaje mensaje) {
        mensaje.setId(id);
        return mensajeService.actualizar(mensaje);
    }
    @GetMapping("/usuarios/{emisorId}/mensajes/enviados")
    public List<Mensaje> listarPorEmisor(@PathVariable Long emisorId) {
        return mensajeService.obtenerPorEmisor(emisorId);
    }
}