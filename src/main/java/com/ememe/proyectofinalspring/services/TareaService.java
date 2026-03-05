package com.ememe.proyectofinalspring.services;

import com.ememe.proyectofinalspring.models.Tarea;
import com.ememe.proyectofinalspring.repositories.TareaRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TareaService {
    private final TareaRepository tareaRepository;


    public TareaService(TareaRepository tareaRepository) {
        this.tareaRepository = tareaRepository;
    }

    public Optional<Tarea> getTarea(String id) {
        return tareaRepository.findById(id);
    }

    public List<Tarea> getTareas() {
        return tareaRepository.findAll();
    }

    public Tarea crearTarea(Tarea tarea) {
        Thread hilo = new Thread();
        hilo.start();
        try {
            hilo.sleep(5000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        if (tareaRepository.findByTituloIgnoreCase(tarea.getTitulo()).isEmpty()) {
            return tareaRepository.save(tarea);
        }
        return null;
    }

    public Tarea deleteByTitulo(String titulo) {
        List<Tarea> tareas = tareaRepository.findByTituloIgnoreCase(titulo);

        if (!tareas.isEmpty()) {
            Tarea tarea = tareas.get(0);
            tareaRepository.delete(tarea);
            return tarea;
        }
        return null;
    }

    public List<Tarea> findTareasTerminadas() {
        return tareaRepository.findByTerminado("true");
    }
    public List<Tarea> findTareasNoTerminadas() {
        return tareaRepository.findByTerminado("false");
    }

    public Tarea markTareasAsDone(String titulo) {
        List<Tarea> tareas = tareaRepository.findByTituloIgnoreCase(titulo);
        if (!tareas.isEmpty()) {
            Tarea tarea = tareas.get(0);
            tarea.setTerminado("true");
            return tareaRepository.save(tarea);
        }
        return null;
    }
}
