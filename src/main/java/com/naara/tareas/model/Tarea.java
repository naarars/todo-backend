package com.naara.tareas.model;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
//Builder se encarga de construir objetos de forma flexible, indicando solo los campos que queramos y luego hace lo mismo en el método del servicio
public class Tarea {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String titulo;
    private String descripcion;
    private LocalDate fechaLimite;
    private boolean completada = false;

    public Tarea(String titulo){
        this.titulo = titulo;
    }

}
