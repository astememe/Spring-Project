package com.ememe.proyectofinalspring.controllers;


import com.ememe.proyectofinalspring.models.Tarea;
import com.ememe.proyectofinalspring.services.TareaService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.rmi.ServerException;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api")
public class TareaController {
    private final TareaService tareaService;

    public TareaController(TareaService tareaService) {
        this.tareaService = tareaService;
    }

    @GetMapping("/tareas/{id}")
    public ResponseEntity<Tarea> encontrarPorId(@PathVariable("id") String id) {
        Optional<Tarea> tareaOptional = tareaService.getTarea(id);
        return tareaOptional.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/tareas")
    public List<Tarea> filtrarTareas(
            @RequestParam(value = "titulo", required = false) String titulo,
            @RequestParam(value = "terminado", required = false) String terminado
            ) {
        if (terminado == null && titulo == null) {
            return tareaService.getTareas();
        }
        if (titulo != null) {
            return tareaService.getTareas().stream().filter(tarea -> tarea.getTitulo().equalsIgnoreCase(titulo)).toList();
        } else if (terminado.equals("true")) {
            return tareaService.findTareasTerminadas().stream().filter(tarea -> tarea.getTerminado().equalsIgnoreCase(terminado)).toList();
        } else if (terminado.equals("false")) {
            return tareaService.findTareasNoTerminadas().stream().filter(tarea -> tarea.getTerminado().equalsIgnoreCase(terminado)).toList();
        } else {
            return tareaService.getTareas();
        }
    }

    @PostMapping("/tareas")
    public ResponseEntity<Tarea> crearTarea(@RequestBody Tarea newTarea, HttpServletRequest request) throws ServerException {
        Tarea tarea = tareaService.crearTarea(newTarea);
        if (tarea != null) {
            URI location = ServletUriComponentsBuilder.fromRequestUri(request)
                    .path("/{id}")
                    .buildAndExpand(tarea.getId())
                    .toUri();
            return ResponseEntity.created(location).body(tarea);
        } else {
            throw new ServerException("Error in creating the User resource. Try Again.");
        }
    }

    @DeleteMapping("/tareas")
    public ResponseEntity<Tarea> eliminarTareas(@RequestParam(value = "titulo") String titulo) {
        Tarea tarea = tareaService.deleteByTitulo(titulo);
        if (tarea != null) {
            return ResponseEntity.ok(tarea);
        }
        return ResponseEntity.notFound().build();
    }

    @PutMapping("/tareas/completar")
    public ResponseEntity<Tarea> completarTarea(@RequestParam(value = "titulo") String titulo) {
        Tarea tarea = tareaService.markTareasAsDone(titulo);
        if (tarea != null) {
            return ResponseEntity.ok(tarea);
        }
        return ResponseEntity.notFound().build();
    }
}
