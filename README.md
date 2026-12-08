# Kata 4 - Servicio web con Javalin

## Objetivo

Implementar un servicio web utilizando Javalin a partir del dominio desarrollado en la kata 3, manteniendo la separación entre la lógica de negocio y los adaptadores.

## Tecnologías utilizadas

- Java 26
- Maven
- Javalin 7.2.4
- Gson 2.14.0
- IntelliJ IDEA

## Arquitectura

El proyecto sigue una arquitectura de puertos y adaptadores, separando las responsabilidades de sus componentes.

- `UserReport`: agrupa los usuarios y su resumen.
- `UserService`: contiene la lógica de negocio.
- `UserEndpoint`: gestiona las peticiones y respuestas HTTP.
- `UserWebServer`: configura y arranca el servidor Javalin.
- `JsonRandomUserReader`: obtiene los usuarios desde la API de Random User.
- `UserServiceCheck`: verifica la lógica de negocio de forma independiente.

## Compilación y ejecución

Abrir el proyecto en IntelliJ IDEA e importar las dependencias de Maven.

Compilar mediante `mvn clean compile` o utilizando la opción Build Project de IntelliJ IDEA.

Ejecutar la clase `UserWebServer`.

El servidor estará disponible en `http://localhost:8081`.

Se necesita conexión a Internet para obtener los usuarios de Random User durante el arranque.

## Operaciones disponibles

| Método | Ruta | Descripción |
|---|---|---|
| GET | /users | Obtiene el informe completo de usuarios. |
| GET | /users/{name} | Busca un usuario por su nombre. |

## Verificación

Se han realizado comprobaciones mediante curl:

- `curl -i http://localhost:8081/users`
- `curl -i http://localhost:8081/users/inexistente`
- `curl -i http://localhost:8081/users/%20`

Para comprobar una búsqueda válida, se selecciona un nombre devuelto por la primera petición y se utiliza en la segunda ruta, codificando los espacios como `%20`.

Los códigos de respuesta comprobados son:

- 200 OK: petición correcta.
- 400 Bad Request: nombre no válido.
- 404 Not Found: usuario inexistente.

También se ha implementado la clase `UserServiceCheck` para comprobar el funcionamiento del servicio sin necesidad de arrancar el servidor web.

## Proceso de desarrollo

La implementación parte del código desarrollado en la kata 3, reutilizando el modelo, los adaptadores y la transformación de usuarios.

Se ha realizado una implementación funcional y su correspondiente verificación. Las repeticiones adicionales quedan pendientes.

## Vídeo explicativo

https://youtu.be/CPZza_WJpw0

## Autor

Pablo Santana González

Ingeniería de Software II - ULPGC