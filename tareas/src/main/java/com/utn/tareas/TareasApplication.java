package com.utn.tareas;

import com.utn.tareas.model.Prioridad;
import com.utn.tareas.service.MensajeService;
import com.utn.tareas.service.TareaService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class TareasApplication implements CommandLineRunner {

    private final TareaService tareaService;
    private final MensajeService mensajeService;

    public TareasApplication(TareaService tareaService, MensajeService mensajeService) {
        this.tareaService = tareaService;
        this.mensajeService = mensajeService;
    }

	public static void main(String[] args) {
		SpringApplication.run(TareasApplication.class, args);
	}

    @Override
    public void run(String... args) throws Exception {
        System.out.println("==================================================================");
        System.out.println(mensajeService.mostrarBienvenida());
        System.out.println("==================================================================\n");

        System.out.println(tareaService.mostrarConfiguracion());
        System.out.println();

        System.out.println("Tareas Iniciales:");
        tareaService.listarTodas().forEach(System.out::println);
        System.out.println();

        System.out.println("Agregando nueva tarea...");
        tareaService.agregarTarea("Rendir examen de Spring Boot", Prioridad.ALTA);
        System.out.println("Tarea agregada con éxito");

        System.out.println("Tareas pendientes:");
        tareaService.listarTodas().forEach(System.out::println);
        System.out.println();

        System.out.println("Marcando tarea con ID 1 como completada...");
        boolean marcada = tareaService.marcarComoCompletada(1L);
        System.out.println(marcada ? "Tarea marcada como completada.\n" : "No se encontró la tarea.\n");

        System.out.println("Tareas completadas:");
        tareaService.listarCompletadas().forEach(System.out::println);
        System.out.println();

        System.out.println("==================================================================");
        System.out.println(mensajeService.mostrarDespedida());
        System.out.println("==================================================================");




    }

}
