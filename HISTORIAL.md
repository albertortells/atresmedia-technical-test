# Historial

Aquí queda constancia de cómo se fueron resolviendo los ejercicios de la prueba técnica.

## Ejercicio 0 — Factorial (2026-07-23)

Todo empezó con una clase `Factorial` bastante tramposa: su método `getFactorial` recibía un número `n` y... simplemente lo devolvía tal cual, como si calcular un factorial fuera solo cuestión de fe. `Main` llamaba a `getFactorial(4)` esperando un `24` y se encontraba con un anticlimático `4`.

La primera solución llegó con un bucle `while` sencillo: se partía de `result = n` y, mientras `n` no llegara a `1`, se multiplicaba `result` por `n-1` y se decrementaba `n` en cada vuelta. Para `n=4` el recorrido funcionaba (`4 → 12 → 24`), pero tenía una trampa escondida: si `n` llegaba siendo `0` (o negativo), la condición `n != 1` nunca se cumplía y el bucle se quedaba girando para siempre.

La corrección cambió el enfoque: en vez de arrancar `result` en `n` y frenar comparando con `1`, ahora `result` arranca en `1` (el valor correcto de `0!`) y el bucle solo multiplica mientras `n > 1`. Así el caso `n=0` ya ni siquiera entra al bucle y devuelve `1` directamente, sin riesgo de quedarse colgado.

```java
public static Integer getFactorial(Integer n) {
    int result = 1;
    while(n > 1) {
        result = result * n;
        n--;
    }
    return result;
}
```

Con este cambio, `Main` sigue imprimiendo correctamente `24` para `Factorial.getFactorial(4)`, y además `Factorial.getFactorial(0)` devuelve `1` sin colgar el programa.

Surgió entonces la duda razonable de si `0!` no debería ser `0` en vez de `1`, y de si por tanto `result` debería arrancar en `n` en vez de en `1`. Pero no: por definición matemática, `0! = 1` (es el producto vacío, la misma convención que hace que haya exactamente 1 forma de ordenar 0 elementos), así que arrancar en `1` no es un parche para el caso límite, es simplemente el valor correcto.

Además, arrancar en `n` rompería también el caso general. Con `n=4` y `result = n`, el bucle multiplicaría `result * n` (no `n-1`) en cada vuelta, contando el `4` inicial dos veces: `4 → 16 → 48 → 96`, muy lejos del `24` esperado. La versión con `result = 1` evita ese doble conteo y multiplica exactamente los factores `4, 3, 2`, que es lo que pide la definición de factorial.

## Ejercicio 1 — Servlet (2026-07-24)

La clase `MainServlet` original estaba completamente vacía: extendía `HttpServlet` pero no sobrescribía nada, así que ninguna petición GET a `http://localhost:8080/` tenía respuesta ni contador que valiera la pena.

La primera vuelta añadió lo esencial —un `AtomicInteger contador` y un `doGet` que lo incrementa y escribe el valor actual en la respuesta— pero también coló, sin querer, una anotación `@WebServlet("/")` importada de `jakarta.servlet.annotation`, mientras el resto de la clase seguía extendiendo `javax.servlet.http.HttpServlet`. Dos generaciones distintas de la Servlet API conviviendo en la misma clase: la anotación venía de Jakarta EE (paquete `jakarta.servlet.*`), pero la clase base y las firmas de `doGet` eran del Java EE clásico (`javax.servlet.*`). El motivo resultó ser un polizón en el `pom.xml`: se había añadido `org.apache.tomcat.embed:tomcat-embed-core:11.0.24` como dependencia, y ese artefacto trae consigo sus propias clases `jakarta.servlet.*` (Tomcat 11 es Jakarta EE puro), lo que llevó al autocompletado del IDE a importar `@WebServlet` desde el paquete equivocado. Compilaba sin problema —Java no exige coherencia de tipos entre una clase y sus anotaciones—, pero en un despliegue real sobre el Tomcat ya existente (el enunciado es explícito: no hay que crear el servidor, ya está ahí) la anotación habría quedado muerta, o peor, el servlet ni se habría podido cargar.

La corrección fue doble: quitar del `pom.xml` la dependencia `tomcat-embed-core` (no pintaba nada ahí, el servidor ya está provisto externamente) y eliminar de `MainServlet` tanto el import `jakarta.servlet.annotation.WebServlet` como la propia anotación, dejando que el `web.xml` —que ya declaraba `mainServlet` mapeado a `/*`— se encargue en solitario del registro del servlet. Sin anotaciones redundantes ni namespaces mezclados, solo `javax.servlet.*` de principio a fin.

```java
@Override
protected void doGet(HttpServletRequest request,
                     HttpServletResponse response)
        throws IOException {

    int valorActual = contador.incrementAndGet();

    response.setContentType("text/plain");
    PrintWriter out = response.getWriter();
    out.println(valorActual);
}
```

Con esto, cada GET a `http://localhost:8080/` incrementa el contador de forma segura ante concurrencia (`AtomicInteger`) y devuelve el valor actual, tal y como pedía el enunciado.

## Ejercicio 2 — Spring sin anotaciones (2026-07-24)

Este ejercicio venía con truco doble: dos fallos independientes que había que encontrar antes de poder arreglar nada.

El primero estaba a la vista en `BeanExample`: la clase solo tenía el getter de `property`, sin setter. El `applicationContext.xml` intentaba inyectar el valor con `<property name="property" value="${base.property}" />`, pero sin un setter, Spring no tiene forma de escribir esa propiedad — el contenedor habría fallado al construir el bean con un `NotWritablePropertyException`.

El segundo fallo era más escurridizo, escondido en un fichero de propiedades: `base.properties` definía la clave `fake.property`, mientras que el XML pedía resolver el placeholder `${base.property}`. El `PropertyPlaceholderConfigurer` no encuentra esa clave y el arranque del contexto revienta con un `IllegalArgumentException: Could not resolve placeholder 'base.property'` — un desajuste de nombres que ni compilador ni IDE detectan, solo se ve al ejecutar.

La solución, sin tocar el XML ni añadir una sola anotación (como pedía el enunciado): añadir el setter que faltaba en `BeanExample`...

```java
public void setProperty(String property) {
    this.property = property;
}
```

...y renombrar la clave en `base.properties` de `fake.property` a `base.property`, para que coincida con lo que el XML espera resolver.

Ejecutando `Main` tras el arreglo, el contexto de Spring arranca limpio y la consola imprime `"La prueba ha ido bien"`, confirmando que el bean se construye e inyecta correctamente por configuración XML pura.

## Ejercicio 3 — Spring Annotations (2026-07-24)

Aquí las piezas del `applicationContext.xml` ya estaban puestas —`<context:annotation-config />` y `<context:component-scan base-package="com.i3tv.test" />`— pero las clases Java no hacían ni el más mínimo esfuerzo por dejarse encontrar. `ServiceExample` sí llevaba su `@Service`, pero `BeanExample` no tenía ninguna anotación, así que el component-scan pasaba de largo y nunca la registraba como bean. Y aunque la hubiera registrado, `ServiceExample.beanExample` no tenía `@Autowired`, así que Spring jamás se lo habría inyectado: `print()` habría reventado con un `NullPointerException` al intentar llamar a `getProperty()` sobre un `null`.

La solución fue puramente declarativa, sin tocar el XML:

```java
@Component
public class BeanExample {

    @Value("${base.property}")
    private String property;
    ...
}
```

```java
@Service
public class ServiceExample {

    @Autowired private BeanExample beanExample;
    ...
}
```

`@Component` hace que el component-scan por fin registre `BeanExample` como bean, `@Value("${base.property}")` resuelve directamente la propiedad desde `base.properties` (sin necesidad de setter XML), y `@Autowired` le dice a Spring que inyecte esa instancia en `ServiceExample`.

Ejecutando `Main`, el contexto arranca y la consola vuelve a imprimir `"La prueba ha ido bien"`, esta vez resuelto enteramente por anotaciones.

## Ejercicio 4 — REST CRUD de Usuarios (2026-07-24)

`UserController` estaba vacía, así que lo primero fue construir los cuatro endpoints apoyándose en `UserService` (ya resuelto de antemano): `GET /{id}`, `POST`, `PUT` y `DELETE /{id}`, capturando `UserNotFounException` para devolver 404 donde corresponde. La lógica de negocio quedó bien encajada a la primera.

Pero se coló un despiste muy típico: `@RestController("/users")`, con la intención de fijar `/users` como prefijo de todas las rutas. El problema es que ese `value` no es una ruta — es el nombre del bean, el mismo atributo heredado de `@Component`, y da igual escribirlo posicional o como `@RestController(value="/users")`: nunca participa en el routing. Arrancando la app de verdad y mirando el log de arranque quedó clarísimo:

```
Mapped "{[/{id}],methods=[GET]}"    → UserController.get
Mapped "{[],methods=[POST]}"        → UserController.post
Mapped URL path [/users] onto handler '/users'   ← BeanNameUrlHandlerMapping, no las anotaciones
```

Los endpoints reales vivían en la raíz (`/`, `/{id}`), y `/users` solo "funcionaba" a medias por un mecanismo heredado de Spring que registra como URL cualquier bean cuyo nombre empiece por `/`. Con `curl` en caliente se veía la inconsistencia: `GET /users/1` devolvía 405, `GET /users` (sin id) devolvía 400 al intentar convertir `"users"` a `Integer`, y `POST /users` colaba un 201 por la puerta de atrás.

La corrección fue separar responsabilidades: `@RestController` para marcar el bean como controlador REST, y `@RequestMapping("/users")` — el único mecanismo real para fijar un prefijo de ruta a nivel de clase — para el prefijo:

```java
@RestController
@RequestMapping("/users")
public class UserController {
    ...
}
```

Con la app reconstruida y arrancada de nuevo, el log ya mapea limpio (`/users/{id}`, `/users`) y sin el mapeo fantasma. Probado el CRUD completo con `curl` contra `/users`: `GET /users/1` → 404 antes de crear, `POST /users` → 201, `GET /users/1` → 200 con el usuario, `PUT /users` → 204 y el nombre actualizado, `DELETE /users/1` → 204, y `GET /users/1` → 404 tras borrar. Las rutas viejas de la raíz (`/`, `/1`) ya no responden como antes (404/405), confirmando que el prefijo `/users` es ahora el único camino real hacia el controller.

## Ejercicio 5 — Número más cercano a cero (2026-07-24)

`getClosestToZero` era otro caso de "resultado a fe": siempre devolvía `0`, acertando por pura casualidad en el único test (`test4`) que esperaba justamente ese valor.

La solución recorre el array manteniendo un candidato `cercano` (arrancando en `values[0]`) y comparando valores absolutos: si el actual tiene un valor absoluto menor, se convierte en el nuevo candidato. El detalle fino está en el criterio de desempate: cuando dos números son equidistantes de cero (mismo valor absoluto), solo se reemplaza el candidato si el nuevo es *mayor* que el actual — así, entre un negativo y su positivo equivalente, siempre acaba ganando el positivo, tal y como pedía el enunciado.

```java
public static int getClosestToZero(int[] values) {
    int cercano = values[0];
    for (int i = 0; i < values.length; i++) {
        int actual = values[i];
        if (Math.abs(actual) < Math.abs(cercano)) {
            cercano = actual;
        } else if (Math.abs(actual) == Math.abs(cercano) && actual > cercano) {
            cercano = actual;
        }
    }
    return cercano;
}
```

Ejecutando `ArrayTest.main`, los cuatro casos ya incluidos dieron el resultado esperado: `{-3,2,3,4}` → `2`, `{1,-1,2,-5}` → `1`, `{3,-1,2,-5}` → `-1`, `{3,-1,0,-5}` → `0`. Y probando aparte el caso de empate explícito —no cubierto por los tests originales—, tanto `{-2,2}` como `{2,-2}` devuelven `2`, confirmando que el orden de aparición no rompe la regla de "gana el positivo".

## Ejercicio 6 — Palíndromo (2026-07-24)

`isPalindrome` devolvía `false` a pelo. La primera vuelta trajo la comparación carácter a carácter de fuera hacia dentro (`trim[i]` contra `trim[lastPos]`), y pasaba los 5 casos ya presentes en `PalindromeTest`... pero fallaba justo en el ejemplo que el propio enunciado usa para *definir* qué es un palíndromo: `"a esa paloma ese amo la pasea"`. La única normalización que hacía era `s.trim()` (quitar espacios de los extremos), así que una frase con espacios internos y mayúsculas nunca iba a casar carácter a carácter consigo misma invertida — ni esa frase, ni un clásico como `"Anita lava la tina"`.

La corrección fue normalizar antes de comparar: pasar todo a minúsculas y eliminar los espacios internos, no solo los de los extremos.

```java
char[] trim = s.toLowerCase(Locale.ROOT).replaceAll("\\s+", "").toCharArray();
```

Y ya que el propio enunciado del test pedía explícitamente completar los casos que faltaran, se añadieron a `PalindromeTest`: la frase de ejemplo del enunciado, un caso con mayúsculas mezcladas, la cadena vacía y un caso negativo con espacios (`"No Puede serLo"`).

Con `mvn test`, la clase `PalindromeTest` pasa entera (1 test, 0 fallos), confirmando que la normalización cubre tanto los casos simples como los de frase completa que pedía el enunciado.
