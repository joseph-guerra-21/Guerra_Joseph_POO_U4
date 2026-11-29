# Resultados de las pruebas

Clase ejecutada: poo.PruebaRelaciones.
Entorno: Eclipse IDE con Java 25.

## Resultado observado

PRUEBAS SUPERADAS: 15

## Comprobaciones realizadas

1. Agregar un actor a una pelicula.
2. Evitar duplicar el mismo actor.
3. Retirar un actor de una pelicula.
4. Conservar el actor en otra pelicula.
5. Crear una temporada dentro de una serie.
6. Comprobar su cantidad de episodios.
7. Retirar una temporada.
8. Comprobar que la serie queda sin temporadas.
9. Asignar un investigador a un documental.
10. Desvincularlo del documental.
11. Asignar un asesor a un podcast.
12. Desvincularlo del podcast.
13. Asignar un instructor a una clase virtual.
14. Desvincularlo de la clase.
15. Rechazar una materia vacia.

## Polimorfismo

Se ejecuto mostrarDetalles() sobre cinco subclases mediante
referencias de tipo ContenidoAudiovisual.

Estas comprobaciones cubren los casos descritos;
no representan una prueba exhaustiva de todas las entradas.

## Pruebas adicionales incorporadas

Se añadieron pruebas JUnit 5 para `Documental`, `PodcastEducativo`, `ClaseVirtual`,
`CsvContenidoRepository` y `ContenidoController`. El proyecto contiene actualmente
68 métodos de prueba JUnit en la carpeta `test/`.

La verificación de integración realizada para esta versión confirmó:
- Compilación de todos los archivos de `src/` sin errores ni advertencias.
- Registro, guardado y recuperación de los cinco tipos de contenido mediante CSV.
- Conservación de actores, temporadas e investigadores en el ciclo de guardado y carga.

La ejecución completa de los 68 métodos JUnit debe realizarse desde Eclipse con el
contenedor JUnit 5 configurado en el proyecto.
