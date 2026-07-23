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
