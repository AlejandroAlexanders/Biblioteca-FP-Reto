# Pruebas: estadísticas de la biblioteca (v1.3)

## Pruebas automáticas
Ejecutadas con `java -cp out BibliotecaTest`.

| Caso de prueba | Resultado esperado | Resultado |
|---|---|---|
| Biblioteca vacía | Total 0, prestados 0 y disponibles 0 | PASS |
| 3 libros sin prestar | Total 3, prestados 0 y disponibles 3 | PASS |
| 3 libros, 1 prestado | Prestados 1, disponibles 2 y prestados + disponibles = total | PASS |

Resultado total: 20 pruebas superadas (17 anteriores y 3 nuevas).

## Pruebas manuales
Ejecutadas con `java -cp out biblioteca.Main`.

| Caso de prueba | Resultado esperado | Resultado |
|---|---|---|
| Opción "7. Ver estadísticas" al empezar | Total 2, prestados 0 y disponibles 2 | Correcto |
| Prestar el libro 1 y volver a la opción 7 | Total 2, prestados 1 y disponibles 1 | Correcto |

## Conclusión
Las estadísticas cuentan bien los libros y no rompen las funciones anteriores.
