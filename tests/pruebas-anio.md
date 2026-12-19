# Pruebas: año de publicación de los libros (v1.1)

## Pruebas automáticas
Ejecutadas con `java -cp out BibliotecaTest`.

| Caso de prueba | Resultado esperado | Resultado |
|---|---|---|
| Añadir un libro con año 2001 | El libro guarda el año 2001 | PASS |
| Añadir un libro sin año | El año queda en 0 | PASS |
| Prestar un libro con año | El libro conserva su año | PASS |
| Devolver un libro con año | El libro conserva su año | PASS |

Resultado total: 14 pruebas superadas (10 de la v1.0 y 4 nuevas).

## Pruebas manuales
Ejecutadas con `java -cp out biblioteca.Main`.

| Caso de prueba | Resultado esperado | Resultado |
|---|---|---|
| Añadir un libro desde el menú | El programa pide el año de publicación | Correcto |
| Listar los libros | Se muestra el año de cada libro | Correcto |

## Conclusión
La mejora del año de publicación funciona correctamente y no rompe las funciones de la v1.0.