package com.example.tarea.services;

import com.example.tarea.models.TareaModel;
import com.example.tarea.repositories.TareaRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TareaServices {
    private final TareaRepository tareaRepository;
    public TareaServices(TareaRepository tareaRepository) {
        this.tareaRepository = tareaRepository;
    }

    public Optional<TareaModel> obtener(String id){
        return tareaRepository.findById(id);

    }
    public List<TareaModel> listar(){
        List<TareaModel> tareas = tareaRepository.findAll();
        if (tareas.isEmpty()){
            System.out.println("Tarea no encontrada");
        }
        return tareas;
    }

    public TareaModel crearTarea(TareaModel tareaModel){
        Thread hilo = new Thread();
        hilo.start();
        try{
            hilo.sleep(1000);
        } catch (InterruptedException e){
            throw new RuntimeException(e);
        }

        if (tareaRepository.findByNombre(tareaModel.getNombre()).isEmpty()){
            return tareaRepository.save(tareaModel);
        }
        return null;
    }

    public TareaModel borrarTarea(String nombreTarea){
        List<TareaModel> tareas = tareaRepository.findByNombre(nombreTarea);
        if (!tareas.isEmpty()){
            TareaModel tareaEliminada = tareas.get(0);
            tareaRepository.delete(tareaEliminada);
            return tareaEliminada;
        }
        return null;
    }
}
