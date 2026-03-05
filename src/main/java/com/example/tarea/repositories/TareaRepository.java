package com.example.tarea.repositories;

import com.example.tarea.models.TareaModel;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import java.util.List;
import java.util.Optional;

@RepositoryRestResource(collectionResourceRel = "tareas", path = "tareas")
public interface TareaRepository extends MongoRepository <TareaModel, String>{
    List<TareaModel>findByNombre(@Param("nombre") String nombre);
    Optional<TareaModel> findById(String id);

}
