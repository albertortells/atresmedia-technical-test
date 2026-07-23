# Ejercicio 4 - Spring Boot REST (CRUD Usuarios)

## Enunciado

Crea un REST en la clase `UserController`, con los métodos CRUD para la entidad `User`.
El servicio `UserService` con la lógica de negocio ya está creado. Haz uso de él en el controller.

> **NOTA:** El proyecto es un Spring Boot. Para arrancarlo, simplemente ejecutar el `Main`.

## Detalles

- Entidad: `com.i3tv.test.User` (`id`, `name`).
- Lógica de negocio ya implementada en `com.i3tv.test.UserService` (bean `@Service`), con los métodos:
  - `create(User user)`
  - `read(Integer id)`
  - `update(User user)`
  - `delete(Integer id)`
  - Lanza `UserNotFounException` (que extiende `IllegalArgumentException`) si el usuario no existe al leer, actualizar o eliminar.
- Clase a completar: `com.i3tv.test.UserController`, actualmente vacía. Se debe convertir en un `@RestController` que exponga los endpoints CRUD (crear, leer, actualizar y eliminar usuarios) delegando la lógica en `UserService`.

## Ejecución

Ejecutar la clase `com.i3tv.test.Main` (aplicación Spring Boot autocontenida, arranca su propio servidor embebido).
