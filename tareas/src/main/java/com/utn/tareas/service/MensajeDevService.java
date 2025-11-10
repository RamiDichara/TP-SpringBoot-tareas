package com.utn.tareas.service;


import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

@Service
@Profile("dev")
public class MensajeDevService implements MensajeService {

    @Override
    public String mostrarBienvenida() {
        return "Bienvenido al entorno de *DESARROLLO* de la app Tareas UTN. \n" +
                "Podés probar libremente, los cambios no afectarán producción";
    }

    @Override
    public String mostrarDespedida() {
        return "Fin de la sesión de desarrollo. ¡Recordá guardar tus cambios!";
    }

}
