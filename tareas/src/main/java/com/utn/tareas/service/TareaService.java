package com.utn.tareas.service;


import com.utn.tareas.model.Prioridad;
import com.utn.tareas.model.Tarea;
import com.utn.tareas.repository.TareaRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class TareaService {

    private final TareaRepository tareaRepository;

    @Value("${app.nombre}")
    private String nombreApp;

    @Value("${app.max-tareas}")
    private int maxTareas;

    @Value("${app.mostrar-estadisticas}")
    private boolean mostrarEstadisticas;


    public TareaService(TareaRepository tareaRepository) {
        this.tareaRepository = tareaRepository;
    }

    public Tarea agregarTarea(String descripcion, Prioridad prioridad) {
        if (tareaRepository.obtenerTodas().size() >= maxTareas) {
            throw new IllegalStateException("No se pueden agregar más tareas. Límite alcanzado: " + maxTareas);
        }

        Tarea nueva = new Tarea();
        nueva.setDescripcion(descripcion);
        nueva.setCompletada(false);
        nueva.setPrioridad(prioridad);
        return tareaRepository.guardar(nueva);
    }

    public List<Tarea> listarTodas() {
        return tareaRepository.obtenerTodas();
    }

    public List<Tarea> listarPendientes() {
        return tareaRepository.obtenerTodas()
                .stream()
                .filter(t -> !t.isCompletada())
                .collect(Collectors.toList());
    }

    public List<Tarea> listarCompletadas() {
        return tareaRepository.obtenerTodas()
                .stream()
                .filter(Tarea::isCompletada)
                .collect(Collectors.toList());

    }

    public boolean marcarComoCompletada(Long id) {
        Optional<Tarea> tareaOpt = tareaRepository.buscarPorId(id);
        if (tareaOpt.isPresent()) {
            Tarea tarea = tareaOpt.get();
            tarea.setCompletada(true);
            return true;
        }
        return false;
    }

    public String obtenerEstadisticas() {
        if (!mostrarEstadisticas) {
            return "Las estadísticas están deshabilitadas por configuración.";
        }

        List<Tarea> todas = tareaRepository.obtenerTodas();
        long total = todas.size();
        long completadas = todas.stream().filter(Tarea::isCompletada).count();
        long pendientes = total - completadas;

        return String.format(
                "Estadísticas: \nTotal: %d\nCompletadas: %d\nPendientes: %d",
                nombreApp, total, completadas, pendientes
        );

    }

    public String mostrarConfiguracion () {
        return String.format(
                "Configuración actual:\nNombre: %s\nMáx. tareas: %d\nMostrar estadísticas: %b",
                nombreApp, maxTareas, mostrarEstadisticas
        );
    }


}
