# Biblioteca-FP v1.3 — Reto 1.2

Aplicación de consola en Java para gestionar el catálogo y los préstamos de una biblioteca. Permite añadir, listar, prestar, devolver y eliminar libros, buscarlos por año de publicación y ver las estadísticas de la biblioteca. Incluye dos libros de ejemplo al arrancar. Los datos se mantienen en memoria y se pierden al cerrar. No requiere Maven, Gradle ni base de datos.

## 1. Requisitos e instalación

- JDK 17 o superior (recomendado JDK 21).
- Git y Visual Studio Code (recomendados para el reto).
- En Windows, instalar el JDK desde PowerShell:

```powershell
winget install --id EclipseAdoptium.Temurin.21.JDK -e
```

Alternativa: https://adoptium.net/temurin/releases/ (JDK 21, instalador Windows adecuado a la arquitectura del equipo; habilitar PATH y JAVA_HOME si se ofrecen). Reiniciar la terminal/VS Code tras instalar.

```powershell
java -version
javac -version
```

## 2. Compilación y ejecución

Descomprimir el ZIP o clonar el repositorio. Abrir la carpeta raíz `Biblioteca-FP` en VS Code y ejecutar en la terminal (Windows, Linux o macOS):

```sh
javac -encoding UTF-8 -d out src/main/java/biblioteca/Libro.java src/main/java/biblioteca/Biblioteca.java src/main/java/biblioteca/Main.java
java -cp out biblioteca.Main
```

`javac` traduce los archivos `.java` a bytecode `.class` en `out/`; `-encoding UTF-8` establece la codificación y `-d out` el destino. `java` ejecuta la clase principal a través de la JVM; `-cp out` indica dónde buscar clases y `biblioteca.Main` incluye el nombre del paquete. Recompilar después de modificar Java.

## 3. Uso

| Opción | Acción |
|---|---|
| 1 | Listar libros: ID, título, autor, año de publicación y estado. |
| 2 | Añadir un libro con título, autor y año de publicación. |
| 3 | Prestar un libro disponible indicando ID y prestatario. |
| 4 | Devolver un libro prestado indicando ID. |
| 5 | Eliminar un libro disponible por ID. |
| 6 | Buscar los libros de un año de publicación. |
| 7 | Ver estadísticas: total de libros, prestados y disponibles. |
| 0 | Salir. |

### Mejoras realizadas

| Versión | Mejora | Por qué | Diseño | Pruebas |
|---|---|---|---|---|
| v1.1 | Año de publicación de los libros | Guardar más información de cada libro. | [Diseño](docs/diseno-anio.md) | [Pruebas](tests/pruebas-anio.md) |
| v1.2 | Búsqueda por año de publicación | Encontrar los libros de un año sin revisar toda la lista. | [Diseño](docs/diseno-busqueda-anio.md) | [Pruebas](tests/pruebas-busqueda-anio.md) |
| v1.3 | Estadísticas de la biblioteca | Ver el estado de la biblioteca sin contar los libros uno por uno. | [Diseño](docs/diseno-estadisticas.md) | [Pruebas](tests/pruebas-estadisticas.md) |

## 4. Estructura

- `src/main/java/biblioteca/Main.java`: menú y entrada/salida de consola.
- `src/main/java/biblioteca/Libro.java`: modelo de datos.
- `src/main/java/biblioteca/Biblioteca.java`: catálogo, préstamos, búsqueda por año, estadísticas y validaciones.
- `docs/`: arquitectura y documentos de diseño de cada versión.
- `tests/`: pruebas automáticas y resultados de cada versión.
- `.github/`: plantillas de Issues, PR y guías de ramas, commits, Milestones y Releases.
- `.gitignore`: excluye binarios, archivos locales y datos generados.

## 5. Pruebas

Después de compilar el proyecto, ejecutar:

```sh
javac -encoding UTF-8 -cp out -d out tests/BibliotecaTest.java
java -cp out BibliotecaTest
```

Consultar también [pruebas manuales](tests/README.md) y [arquitectura](docs/arquitectura.md).

## 6. Flujo de trabajo individual del reto

Cada alumno debe crear y gestionar su propio repositorio, completar las tres Milestones y las nueve Issues. El grupo se utiliza exclusivamente para la presentación final; no se reparten las tareas de Git ni se comparte el repositorio.

Publicar la versión inicial en `main`, crear `develop` desde ella y publicar ambas ramas. Crear una rama por Issue. Las ramas DOCS y FEATURE parten de develop; TEST puede partir de FEATURE para probar la mejora. Cuando las tres tareas estén listas, abrir las PR e integrar en orden DOCS, FEATURE y TEST mediante merge commits. Las PR de Issues apuntan a `develop` (usar `Refs #N`). Al integrar las tres tareas de una Milestone en `develop`, abrir una PR de `develop` a `main` con `Closes #N` para cada Issue que se completa. Revisar personalmente los cambios, integrar, actualizar ramas y crear el tag/release correspondiente. No trabajar directamente en `main` ni `develop`. Consultar [.github/CONTRIBUTING.md](.github/CONTRIBUTING.md).

Las plantillas de ramas, commits, Milestones y Releases se consultan manualmente. Crear las etiquetas que falten antes de abrir Issues. No subir `out/` ni datos locales.
