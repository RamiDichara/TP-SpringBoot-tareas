# TP Spring Boot - Gestión de Tareas 

## Descripción del proyecto
Este proyecto es un Trabajo Práctico de la materia [Nombre de la materia] de UTN.  
Se trata de una aplicación de consola para gestionar tareas con funcionalidades como:

- Crear tareas con descripción y prioridad.
- Listar tareas pendientes y completadas.
- Marcar tareas como completadas.
- Mostrar estadísticas de tareas.
- Configuración por perfiles (*dev* y *prod*).

El objetivo es demostrar buenas prácticas en Spring Boot: estructura de paquetes profesional, inyección de dependencias, uso de *profiles* y beans condicionales.

---

## Tecnologías utilizadas
- Java 17
- Spring Boot 3.x
- Maven
- Lombok
- DevTools

---

## Instrucciones para ejecutar el proyecto


1. Clonar el repositorio:
```bash
git clone https://github.com/tu-usuario/tp-springboot-tareas.git
cd tp-springboot-tareas
```
2. Ejecutar con Maven
```bash
mvn spring-boot:run
```
3. La aplicacion se ejecutará automáticamente y mostrará el flujo definido en CommandLineRunner


## Como cambiar entre profiles 

Por defecto, la aplicacion usa el profile dev.
Para usar prod, modificar en ``application.properties``:
```
spring.profiles.active=prod
```

## Capturas de Pantalla

Las capturas de pantalla de las salidas con ``dev`` y ``prod`` se encuentran en la carpeta /Screenshots

## Conclusiones Personales
Durante el desarrollo del TP aprendí a:
* Manejar Spring Boot con estructura profesional de paquetes.
* Uso de perfiles para separar configuraciones entre desarrollo y producción.
* Creación de beans condicionales con @Profile.
* Flujo de ejecución automatizado con CommandLineRunner.
* Importancia de un README profesional y documentación clara.


## Autor

* Nombre: Ramiro Dichara
* Legajo: 50879