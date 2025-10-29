package com.naara.tareas.repository;

import com.naara.tareas.model.Tarea;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TareaRepository extends JpaRepository <Tarea, Long> {
    public Tarea findByTitulo(String titulo);
}
