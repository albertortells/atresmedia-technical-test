# Ejercicio 1 - Servlet

## Enunciado

En este ejercicio se debe cumplir:

- **A.** El servlet debe recibir peticiones GET en la url: `http://localhost:8080/`
- **B.** Debe contar cada petición y devolver el valor actual.

> **NOTA:** El servidor (Tomcat) sobre el que ejecutar el ejercicio ya debe estar creado, no es necesario crearlo.

## Detalles

- Clase a completar: `com.i3tv.test.MainServlet`, que extiende `HttpServlet`.
- Actualmente la clase está vacía: no mapea ninguna URL ni implementa el método `doGet`.
- Se debe implementar el conteo de peticiones (por ejemplo con un contador interno) y devolver su valor actual en cada respuesta GET.

## Ejecución

Desplegar el proyecto en el Tomcat ya configurado y realizar peticiones GET a `http://localhost:8080/`.
