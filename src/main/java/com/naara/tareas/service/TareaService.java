package com.naara.tareas.service;

import com.naara.tareas.model.Tarea;
import com.naara.tareas.model.TareaDTO;
import com.naara.tareas.repository.TareaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class TareaService {

    @Autowired
    public TareaRepository tareaRepository;

    public Tarea crearTarea(TareaDTO tareaDto) {
        //El builder se encarga de crear el objeto con las propiedades necesarias, incluso si se omite alguna de ellas
        Tarea tarea = Tarea.builder()
                .titulo(tareaDto.getTitulo()).descripcion(tareaDto.getDescripcion()).fechaLimite(tareaDto.getFechaLimite()).build();
        tareaRepository.save(tarea);
        return tarea;
    }

    public Optional<Tarea> leerTarea(Long id) {
        return tareaRepository.findById(id);
    }

    public Tarea actualizarTarea(Long id, String tituloTarea, String descripcion, LocalDate fechaLimite) {

        Tarea tarea = tareaRepository.findById(id).
                orElseThrow(() -> new RuntimeException("Tarea no encontrada"));

        if (tituloTarea != null) tarea.setTitulo(tituloTarea);
        if (descripcion != null) tarea.setDescripcion(descripcion);
        if (fechaLimite != null) tarea.setFechaLimite(fechaLimite);
        tareaRepository.save(tarea);
        return tarea;

    }

    public void eliminarTarea(Long id) {
        Tarea tarea = tareaRepository.findById(id).orElseThrow(() -> new RuntimeException("Tarea no encontrada"));

        tareaRepository.delete(tarea);
    }

    public List<Tarea> obtenerTodasLasTareas() {
        return tareaRepository.findAll();
    }

    public Optional<Tarea> obtenerTarea(Long id){
        return tareaRepository.findById(id);
    }
}
