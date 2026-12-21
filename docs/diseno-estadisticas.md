# Diseño: estadísticas de la biblioteca (v1.3)

## Objetivo
Añadir una opción en el menú que muestre un resumen de la biblioteca: el total de libros, cuántos están prestados y cuántos están disponibles.

## Requisitos
- El menú tiene una opción nueva: "7. Ver estadísticas".
- Muestra el total de libros, los libros prestados y los libros disponibles.
- Los prestados más los disponibles siempre suman el total.
- El título del menú pasa a ser "Biblioteca-FP v1.3".

## Archivos afectados
- `Biblioteca.java`: nuevos métodos `contarTotal()`, `contarPrestados()` y `contarDisponibles()`, que cuentan los libros con un `for` y un `if`.
- `Main.java`: nueva opción "7. Ver estadísticas" en el menú.
