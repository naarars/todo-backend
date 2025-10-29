package com.naara.tareas.controller;

import com.naara.tareas.model.Tarea;
import com.naara.tareas.model.TareaDTO;
import com.naara.tareas.service.TareaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/to-do-list")
public class TareaController {

    @Autowired
    private TareaService tareaService;

    //obtener tareas
    @GetMapping("/tareas")
    public List<Tarea> obtenerTareas(){
        return tareaService.obtenerTodasLasTareas();
    }

    //obtener una tarea
    @GetMapping ("/tareas/{id}")
    public Optional<Tarea> obtenerTarea(@PathVariable Long id){
        return tareaService.obtenerTarea(id);
    }

    //añadir tareas

    @PostMapping("/tareas")
    public Tarea addTarea(@Valid @RequestBody TareaDTO tareaDTO){
        return tareaService.crearTarea(tareaDTO);
    }

    //actualizar tareas

    @PutMapping("/tareas/{id}")
    public Tarea actualizarTarea(@PathVariable Long id, @Valid @RequestBody TareaDTO tareaDTO){
        return tareaService.actualizarTarea(id, tareaDTO.getTitulo(), tareaDTO.getDescripcion(), tareaDTO.getFechaLimite());
    }

    //eliminar tareas

    @DeleteMapping("/tareas/{id}")
    public void eliminarTarea(@PathVariable Long id){
        tareaService.eliminarTarea(id);
    }

}
