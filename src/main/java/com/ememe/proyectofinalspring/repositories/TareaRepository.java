package com.ememe.proyectofinalspring.repositories;

import com.ememe.proyectofinalspring.models.Tarea;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import java.util.List;


@RepositoryRestResource(collectionResourceRel = "tareas", path = "tareas")
public interface TareaRepository extends MongoRepository<Tarea, String>{
    List<Tarea> findByTituloIgnoreCase(@Param("titulo") String titulo);
    List<Tarea> findByTerminado(@Param("estado") String terminado);
}
