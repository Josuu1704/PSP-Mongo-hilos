package com.example.tarea.controllers;

import com.example.tarea.models.TareaModel;
import com.example.tarea.services.TareaServices;
import com.sun.net.httpserver.HttpsServer;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.rmi.ServerException;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1")

public class TareaController {
    private final TareaServices tareaService;

    public TareaController(TareaServices tareaService) {
        this.tareaService = tareaService;
    }

    @GetMapping("/tareas/{id}")
    public ResponseEntity<TareaModel> buscarId(@PathVariable("id") String id){
        Optional<TareaModel> tarea = tareaService.obtener(id);
        return tarea.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/tareas")
    public List<TareaModel> filtrarTarea(
            @RequestParam(value = "nombre", required = false) String nombre
    ){
        if (nombre == null){
            return tareaService.listar();
        }else{
            return tareaService.listar().stream().filter(tarea -> tarea.getNombre().contains(nombre)).toList();
        }
    }

    @PostMapping("/tareas")
    public ResponseEntity<TareaModel> createTarea(@RequestBody TareaModel newTarea, HttpServletRequest request) throws ServletException, ServerException {
        TareaModel tareaModel = tareaService.crearTarea(newTarea);
        if(tareaModel != null){
            URI location = ServletUriComponentsBuilder.fromRequestUri(request).path("/{id}").buildAndExpand(tareaModel.getId()).toUri();
            return ResponseEntity.created(location).body(tareaModel);
        }else{
            throw new ServerException("ERROR: No se pudo crear la tarea");
        }
    }

    @DeleteMapping("/tareas")
    public ResponseEntity<TareaModel> eliminarTarea(@RequestParam(value = "nombre")String nombre){
        TareaModel tareaModel = tareaService.borrarTarea(nombre);
        if(tareaModel != null){
            return ResponseEntity.ok(tareaModel);
        }
        return ResponseEntity.notFound().build();
    }
}

