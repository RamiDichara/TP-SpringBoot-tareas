package com.utn.tareas.service;


import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

@Service
@Profile("prod")
public class MensajeProdService implements MensajeService {

    @Override
    public String mostrarBienvenida() {
        return "Aplicación iniciada correctamente. Bienvenido a Producción.";
    }

    @Override
    public String mostrarDespedida() {
        return "Aplicación finalizada. Gracias por usar el sistema.";
    }
}
