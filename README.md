# Sistema de Contenidos Audiovisuales — POO Unidad 4

**Autor:** Joseph Guerra

## 1. Descripción

Aplicación de consola para registrar y administrar películas, series de televisión, documentales, podcasts educativos y clases virtuales. Permite asociar actores, temporadas e investigadores, mostrar los contenidos y guardar o recuperar la información mediante archivos CSV.

## 2. Arquitectura del proyecto

El proyecto separa las responsabilidades en paquetes:

- `uni1a` y `un1a`: modelo de negocio y relaciones entre las clases.
- `vista`: interfaz de consola. `VistaContenido` define el contrato y `ConsolaVista` implementa la interacción.
- `controlador`: `ContenidoController` coordina las acciones del usuario y el modelo.
- `persistencia`: `ContenidoRepository` define el contrato de almacenamiento; `CsvContenidoRepository` convierte los objetos a registros CSV y viceversa; `GestorArchivosCSV` se ocupa de leer y escribir el formato CSV.

## 3. Principios de diseño aplicados

- **SRP:** la vista gestiona la entrada y salida; el controlador coordina los casos de uso; el repositorio transforma y persiste los objetos; el gestor CSV procesa el archivo.
- **OCP:** `ContenidoAudiovisual` es abstracta y permite incorporar subclases que implementen su comportamiento polimórfico. Para persistir un nuevo tipo también se debe añadir su conversión al repositorio CSV.
- **LSP:** las subclases de `ContenidoAudiovisual` pueden almacenarse y mostrarse mediante referencias de la clase base.
- **ISP:** se utilizan contratos pequeños y específicos: `VistaContenido` y `ContenidoRepository`.
- **DIP:** `ContenidoController` recibe por constructor las abstracciones `VistaContenido` y `ContenidoRepository`, en lugar de crear directamente sus implementaciones.

## 4. Funcionalidades

1. Registrar películas con actores.
2. Registrar series con temporadas y episodios.
3. Registrar documentales con investigador opcional.
4. Registrar podcasts educativos con asesor opcional.
5. Registrar clases virtuales con instructor opcional.
6. Mostrar todos los contenidos mediante polimorfismo.
7. Guardar los contenidos en CSV.
8. Cargar los contenidos desde CSV.

El archivo de datos se crea automáticamente en `datos/contenidos.csv`, dentro de la carpeta de trabajo del proyecto. El formato CSV conserva comas, comillas y saltos de línea dentro de los campos.

## 5. Estructura principal

```text
Guerra_Joseph_POO_U4/
├── src/
│   ├── controlador/
│   │   └── ContenidoController.java
│   ├── persistencia/
│   │   ├── ContenidoRepository.java
│   │   ├── CsvContenidoRepository.java
│   │   └── GestorArchivosCSV.java
│   ├── poo/
│   │   ├── Aplicacion.java
│   │   └── PruebaRelaciones.java
│   ├── un1a/
│   │   ├── Actor.java
│   │   ├── Investigador.java
│   │   └── Temporada.java
│   ├── uni1a/
│   │   └── Clases del modelo audiovisual
│   └── vista/
│       ├── ConsolaVista.java
│       └── VistaContenido.java
├── test/
│   ├── controlador/
│   ├── persistencia/
│   ├── un1a/
│   └── uni1a/
├── docs/
│   ├── Diagrama_Modelo_U4.png
│   ├── Diagrama_MVC_Persistencia_U4.png
│   ├── Diagrama_Modelo_U4.dot
│   ├── Diagrama_MVC_Persistencia_U4.dot
│   └── Informe_Tarea_U4_POOLimpia.pdf
└── README.md
```

## 6. Requisitos

- JDK 25 (el proyecto está configurado para Java 25).
- Eclipse IDE con soporte para Java.
- JUnit 5.

## 7. Importación y ejecución en Eclipse

1. Seleccionar **File → Import**.
2. Elegir **General → Existing Projects into Workspace**.
3. Seleccionar la carpeta del proyecto y finalizar la importación.
4. Abrir `src/poo/Aplicacion.java`.
5. Clic derecho → **Run As → Java Application**.
6. Utilizar las opciones del menú de la consola.

Para comprobar las relaciones y el polimorfismo, ejecutar `src/poo/PruebaRelaciones.java` como **Java Application**. El resultado esperado es `PRUEBAS SUPERADAS: 15`.

## 8. Pruebas unitarias

Las pruebas JUnit 5 están en la carpeta `test/`. Cubren las clases de actores, investigadores, temporadas, películas, series, documentales, podcasts, clases virtuales, el repositorio CSV y el controlador.

Para ejecutarlas, seleccionar las clases de prueba o la carpeta `test/` y elegir **Run As → JUnit Test**. El proyecto contiene 68 métodos de prueba JUnit.

## 9. Diagramas e informe

La carpeta `docs/` contiene el diagrama actualizado del modelo, el diagrama de la arquitectura MVC y persistencia, sus fuentes editables Graphviz (`.dot`) y el informe de la actividad.

## 10. Repositorio

Repositorio del proyecto:  
https://github.com/joseph-guerra-21/Guerra_Joseph_POO_U4

