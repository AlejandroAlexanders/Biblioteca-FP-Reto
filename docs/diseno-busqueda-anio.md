# Diseño: búsqueda por año de publicación (v1.2)

## Objetivo
Añadir una opción en el menú para buscar los libros de un año de publicación. Así se aprovecha el año que se añadió a cada libro en la v1.1.

## Requisitos
- El menú tiene una opción nueva: "6. Buscar por año".
- El programa pide un año y muestra todos los libros publicados ese año, con el mismo formato que "Listar libros".
- Si no hay ningún libro de ese año, muestra el aviso "No hay libros de ese año.".
- El título del menú pasa a ser "Biblioteca-FP v1.2".

## Archivos afectados
- `Biblioteca.java`: nuevo método `buscarPorAnio(int anio)` que recorre los libros con un `for` y devuelve una lista con los de ese año.
- `Main.java`: nueva opción "6. Buscar por año" en el menú.
