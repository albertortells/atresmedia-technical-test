# Ejercicio 3 - Spring Annotations

## Enunciado

Corregir los errores de ejecución. Debe solucionarse **mediante anotaciones**.

## Detalles

- `Main` carga el contexto de Spring desde `classpath:applicationContext.xml`, que ya tiene habilitados `<context:annotation-config />` y `<context:component-scan base-package="com.i3tv.test" />`.
- Obtiene el bean `ServiceExample` y llama a `service.print()`, que a su vez llama a `beanExample.getProperty()`.
- `ServiceExample` está anotada con `@Service`, pero su campo `beanExample` no está anotado ni inyectado (no hay `@Autowired`), por lo que será `null` y el `print()` lanzará `NullPointerException`.
- `BeanExample` no está anotada como componente de Spring (no tiene `@Component`), por lo que el `component-scan` no la registrará como bean.
- La solución debe resolverse añadiendo las anotaciones necesarias (`@Component`, `@Autowired`, etc.), sin modificar el XML.

## Ejecución

Ejecutar la clase `com.i3tv.test.Main`.
