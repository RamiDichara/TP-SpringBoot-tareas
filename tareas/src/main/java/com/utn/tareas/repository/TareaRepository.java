package com.utn.tareas.repository;

import com.utn.tareas.model.Prioridad;
import com.utn.tareas.model.Tarea;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class TareaRepository {

    private final List<Tarea> tareas = new ArrayList<>();

    private final AtomicLong contador = new AtomicLong(1);

    public TareaRepository() {
        tareas.add(new Tarea(contador.getAndIncrement(), "Estudiar Unidad 9 Física", false, Prioridad.ALTA));
        tareas.add(new Tarea(contador.getAndIncrement(), "Salir a correr", true, Prioridad.MEDIA));
        tareas.add(new Tarea(contador.getAndIncrement(), "Ordenar cuarto", false, Prioridad.BAJA));
        tareas.add(new Tarea(contador.getAndIncrement(), "Lavar Platos", true, Prioridad.MEDIA));
        tareas.add(new Tarea(contador.getAndIncrement(), "Hacer TP Spring Boot", true, Prioridad.ALTA));
    }

    public Tarea guardar(Tarea tarea) {
        tarea.setId(contador.getAndIncrement());
        tareas.add(tarea);
        return tarea;
    }

    public List<Tarea> obtenerTodas(){
        return tareas;
    }
    public Optional<Tarea> buscarPorId(Long id) {
        return tareas.stream()
                .filter(t -> t.getId().equals(id))
                .findFirst();
    }

    public boolean eliminarPorId(Long id) {
        return tareas.removeIf(t -> t.getId().equals(id));
    }

}
