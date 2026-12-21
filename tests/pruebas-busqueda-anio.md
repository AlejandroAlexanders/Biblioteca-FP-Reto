# Pruebas: búsqueda por año de publicación (v1.2)

## Pruebas automáticas
Ejecutadas con `java -cp out BibliotecaTest`.

| Caso de prueba | Resultado esperado | Resultado |
|---|---|---|
| Buscar un año con libros (1999) | Aparece solo "Libro F" | PASS |
| Buscar un año sin libros (1800) | La lista sale vacía | PASS |
| Buscar varios libros del mismo año (2001) | Aparecen los 2 libros de 2001 | PASS |

Resultado total: 17 pruebas superadas (14 anteriores y 3 nuevas).

## Pruebas manuales
Ejecutadas con `java -cp out biblioteca.Main`.

| Caso de prueba | Resultado esperado | Resultado |
|---|---|---|
| Opción "6. Buscar por año" con el año 1605 | Se muestra "Don Quijote de la Mancha" con el mismo formato que "Listar libros" | Correcto |
| Opción "6. Buscar por año" con el año 2000 | Se muestra "No hay libros de ese año." | Correcto |

## Conclusión
La búsqueda por año de publicación funciona correctamente y no rompe las funciones anteriores.
