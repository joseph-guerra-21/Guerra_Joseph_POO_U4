# Proyecto audiovisual — POO Unidad 4: Programación Limpia

**Autor:** Joseph Guerra

## 1. Descripción del proyecto

Este proyecto amplía el sistema de contenidos audiovisuales desarrollado en Java durante la Unidad 2.

En esta nueva etapa se trabaja en el manejo de archivos CSV, pruebas unitarias y mejoras en la organización y calidad del código, aplicando principios de programación limpia.

El sistema permite trabajar con películas, series de televisión, documentales, actores, temporadas e investigadores.

## 2. Objetivos

- Implementar lectura y escritura de archivos CSV.
- Mejorar la organización y legibilidad del código.
- Aplicar principios de programación limpia y SOLID.
- Organizar el sistema mediante el patrón MVC.
- Verificar el funcionamiento mediante pruebas unitarias con JUnit 5.

## 3. Funcionalidades desarrolladas

### Manejo de archivos CSV

Se incorporó la clase `GestorArchivosCSV`, ubicada en el paquete `persistencia`.

Sus funcionalidades incluyen:

- Escritura de información en archivos CSV.
- Lectura de información almacenada.
- Creación automática de directorios.
- Conservación de los datos durante la lectura y escritura.
- Manejo de archivos inexistentes.
- Validación de archivos CSV incorrectos.

### Pruebas unitarias

Se incorporaron pruebas JUnit 5 para comprobar el comportamiento de las clases principales:

- ActorTest
- InvestigadorTest
- TemporadaTest
- PeliculaTest
- SerieDeTVTest
- GestorArchivosCSVTest

En la ejecución realizada en Eclipse se obtuvieron:

**51 pruebas ejecutadas, 0 errores y 0 fallos.**

## 4. Estructura del proyecto

```text
Guerra_Joseph_POO-U2/
│
├── src/
│   ├── persistencia/
│   │   └── GestorArchivosCSV.java
│   │
│   ├── poo/
│   │   └── PruebaRelaciones.java
│   │
│   ├── un1a/
│   │   ├── Actor.java
│   │   ├── Temporada.java
│   │   └── Investigador.java
│   │
│   └── uni1a/
│       └── Clases del modelo audiovisual
│
├── test/
│   ├── persistencia/
│   │   └── GestorArchivosCSVTest.java
│   │
│   ├── un1a/
│   │   ├── ActorTest.java
│   │   ├── InvestigadorTest.java
│   │   └── TemporadaTest.java
│   │
│   └── uni1a/
│       ├── PeliculaTest.java
│       └── SerieDeTVTest.java
│
├── docs/
├── poo/
└── README.md
```

## 5. Requisitos de instalación

- JDK 25.
- Eclipse IDE con soporte para Java.
- JUnit 5.
- Codificación UTF-8.

## 6. Instalación y ejecución

### Clonar el repositorio

```bash
git clone URL_DEL_REPOSITORIO
```

### Importar en Eclipse

1. Abrir Eclipse IDE.
2. Seleccionar File → Import.
3. Elegir General → Existing Projects into Workspace.
4. Seleccionar la carpeta del proyecto.
5. Presionar Finish.

### Ejecutar el proyecto

1. Abrir la carpeta `src/poo`.
2. Seleccionar `PruebaRelaciones.java`.
3. Clic derecho → Run As → Java Application.
4. Consultar los resultados en Console.

### Ejecutar las pruebas unitarias

1. Abrir la carpeta `test`.
2. Seleccionar las clases de prueba.
3. Clic derecho → Run As → JUnit Test.
4. Verificar los resultados en la ventana JUnit.

## 7. Mejoras y pruebas

Se incorporó un gestor independiente para el manejo de archivos CSV y se desarrollaron pruebas unitarias para verificar las funcionalidades principales.

Las siguientes mejoras del proyecto se documentarán conforme se implementen y verifiquen: refactorización, aplicación de principios SOLID, separación MVC e integración de las operaciones de persistencia con el modelo audiovisual.

## 8. Conclusión

El proyecto permite fortalecer los conocimientos de programación orientada a objetos mediante el manejo de archivos, la validación de datos y las pruebas unitarias, estableciendo una base para mejorar la calidad, organización y mantenibilidad del software.