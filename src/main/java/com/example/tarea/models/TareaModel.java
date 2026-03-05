package com.example.tarea.models;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.time.LocalDate;

public class TareaModel {
    private String nombre;
    private String descripcion;
    private String id;

    @JsonFormat(pattern = "dd-MM-yyyy")
    private LocalDate fechaTarea = LocalDate.now();

    public String getId() {
        return id;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public LocalDate getFechaTarea() {
        return fechaTarea;
    }

    public void setFechaTarea(LocalDate fechaTarea) {
        this.fechaTarea = fechaTarea;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}
