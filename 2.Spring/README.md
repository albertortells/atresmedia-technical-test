# Ejercicio 2 - Spring (sin anotaciones)

## Enunciado

Corregir los errores de ejecución **sin usar anotaciones**.

## Detalles

- `Main` carga el contexto de Spring desde `classpath:applicationContext.xml` (configuración XML, sin `@Component`/`@Service`, etc.) y obtiene el bean `BeanExample` para imprimir su propiedad `property`.
- `applicationContext.xml` define el bean `beanExample` inyectando la propiedad `property` con el valor `${base.property}`, resuelto mediante un `PropertyPlaceholderConfigurer` que carga `classpath:base.properties`.
- La clase `BeanExample` solo tiene el getter de `property`, sin setter, por lo que Spring no puede inyectar el valor definido en el XML.
- La solución debe resolverse editando el XML y/o las clases Java, pero sin introducir anotaciones (`@Component`, `@Value`, `@Autowired`, etc.).

## Ejecución

Ejecutar la clase `com.i3tv.test.Main`.
