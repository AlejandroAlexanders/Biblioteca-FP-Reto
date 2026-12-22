# Arquitectura de Biblioteca-FP

El programa está dividido en tres clases para separar interfaz, datos y lógica de negocio.

| Clase | Responsabilidad |
|---|---|
| `Main` | Leer opciones y mostrar resultados por consola. |
| `Libro` | Representar el ID, título, autor, año de publicación y prestatario mediante un record. |
| `Biblioteca` | Mantener el catálogo y gestionar las operaciones de alta, préstamo, devolución, baja, búsqueda por año y estadísticas. |

`Main` llama a los métodos de `Biblioteca`; esta clase utiliza un `LinkedHashMap<Integer, Libro>` para almacenar los libros y conservar el orden de inserción. Un libro está disponible cuando `prestatario` es `null`. Al prestar o devolver, se crea un nuevo record con el estado actualizado. El ID es secuencial y no se reutiliza durante una ejecución.

Los métodos añadidos en las tres mejoras son:

- `agregar(titulo, autor, anio)` (v1.1): guarda el año de publicación. Si se añade un libro sin año, el año es 0.
- `buscarPorAnio(anio)` (v1.2): recorre los libros y devuelve una lista con los de ese año.
- `contarTotal()`, `contarPrestados()` y `contarDisponibles()` (v1.3): recorren los libros y los cuentan.

Los datos residen en RAM. Esta versión no implementa categorías, plazos de devolución ni persistencia en disco. Son posibilidades de mejora, no requisitos obligatorios: cada alumno debe imaginar tres mejoras propias para el Reto 1.2.
