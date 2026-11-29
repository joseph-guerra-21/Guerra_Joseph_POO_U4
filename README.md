Sistema de Gestión de Contenidos Audiovisuales — POO Unidad 4
Autor: Joseph Guerra
1. Descripción del proyecto
Aplicación de consola desarrollada en Java para registrar, administrar y consultar diferentes tipos de contenidos audiovisuales: películas, series de televisión, documentales, podcasts educativos y clases virtuales.
El sistema aplica los principios de programación orientada a objetos mediante herencia, encapsulamiento, abstracción, polimorfismo y relaciones entre objetos.
Además, implementa una arquitectura organizada por responsabilidades, utilizando el patrón MVC y una capa de persistencia que permite guardar y recuperar información mediante archivos CSV.
2. Arquitectura del proyecto
El proyecto está organizado en los siguientes paquetes:
Modelo (uni1a y un1a): contiene las clases que representan los contenidos audiovisuales, actores, temporadas e investigadores.
Vista (vista): contiene la interfaz de consola. VistaContenido define el contrato y ConsolaVista implementa la interacción con el usuario.
Controlador (controlador): contiene ContenidoController, encargado de coordinar las acciones del usuario con el modelo y la persistencia.
Persistencia (persistencia): contiene ContenidoRepository, CsvContenidoRepository y GestorArchivosCSV, responsables del almacenamiento y recuperación de información.
3. Principios de diseño aplicados
El proyecto aplica los cinco principios SOLID:
SRP (Responsabilidad única): cada clase tiene una responsabilidad específica dentro del sistema.
OCP (Abierto/cerrado): la clase abstracta ContenidoAudiovisual permite incorporar nuevos tipos de contenidos mediante herencia.
LSP (Sustitución de Liskov): las subclases pueden utilizarse mediante referencias de tipo ContenidoAudiovisual.
ISP (Segregación de interfaces): se utilizan contratos específicos como VistaContenido y ContenidoRepository.
DIP (Inversión de dependencias): ContenidoController trabaja con abstracciones e implementaciones recibidas mediante el constructor.
4. Funcionalidades principales
Registrar películas y asociar actores.
Registrar series de televisión y administrar sus temporadas.
Registrar documentales con investigadores.
Registrar podcasts educativos con asesores.
Registrar clases virtuales con instructores.
Mostrar los contenidos audiovisuales registrados.
Demostrar el polimorfismo mediante referencias de la clase base.
Guardar la información mediante archivos CSV.
Recuperar los contenidos almacenados desde archivos CSV.
Los datos se almacenan en datos/contenidos.csv. El sistema utiliza una capa de persistencia para convertir los objetos en registros CSV y recuperar posteriormente la información.
5. Estructura del proyecto
Guerra_Joseph_POO_U4/
│
├── src/
│   ├── controlador/
│   │   └── ContenidoController.java
│   │
│   ├── persistencia/
│   │   ├── ContenidoRepository.java
│   │   ├── CsvContenidoRepository.java
│   │   └── GestorArchivosCSV.java
│   │
│   ├── poo/
│   │   ├── Aplicacion.java
│   │   └── PruebaRelaciones.java
│   │
│   ├── un1a/
│   │   ├── Actor.java
│   │   ├── Investigador.java
│   │   └── Temporada.java
│   │
│   ├── uni1a/
│   │   └── Clases del modelo audiovisual
│   │
│   └── vista/
│       ├── ConsolaVista.java
│       └── VistaContenido.java
│
├── datos/
├── docs/
├── poo/
│   └── PruebaAudioVisual.java
├── test/
├── .classpath
├── .gitignore
├── .project
└── README.md
6. Requisitos del sistema
Java Development Kit (JDK) 25.
Eclipse IDE con soporte para Java.
JUnit 5 para la ejecución de pruebas unitarias.
Sistema operativo compatible con Java.
7. Instalación del proyecto

Para instalar y configurar el proyecto, seguir los siguientes pasos:

1. Ingresar al repositorio de GitHub.
2. Seleccionar Code → Download ZIP.
3. Descargar y descomprimir el archivo.
4. Abrir Eclipse IDE.
5. Seleccionar File → Import.
6. Elegir General → Existing Projects into Workspace.
7. Seleccionar la carpeta del proyecto que contiene el archivo ".project".
8. Pulsar Finish.
9. Verificar que el proyecto tenga configurado el JDK 25.

8. Ejecución de la aplicación

La clase principal del proyecto es:

"src/poo/Aplicacion.java"

Para ejecutar el sistema:

1. Abrir Eclipse IDE.
2. Buscar el paquete "poo" dentro de "src".
3. Abrir el archivo "Aplicacion.java".
4. Hacer clic derecho sobre el archivo.
5. Seleccionar Run As → Java Application.
6. Utilizar las opciones disponibles en el menú de consola.

9. Comprobación de relaciones y polimorfismo

Para comprobar las relaciones entre objetos y el funcionamiento del polimorfismo, ejecutar:

"src/poo/PruebaRelaciones.java"

Seleccionar Run As → Java Application.

El resultado esperado es:

"PRUEBAS SUPERADAS: 15"

Las comprobaciones incluyen las relaciones entre películas y actores, series y temporadas, documentales, podcasts educativos y clases virtuales, así como el uso de referencias de tipo "ContenidoAudiovisual".

10. Pruebas unitarias

El proyecto dispone de una carpeta "test/" destinada a las pruebas unitarias mediante JUnit 5.

Para ejecutarlas:

1. Seleccionar la clase de prueba o el conjunto de pruebas.
2. Hacer clic derecho.
3. Seleccionar Run As → JUnit Test.
4. Revisar los resultados en la ventana JUnit de Eclipse.

Las pruebas permiten verificar el comportamiento de los componentes del sistema y detectar posibles errores en su funcionamiento.

11. Documentación

La carpeta "docs/" contiene los recursos de documentación del proyecto, incluidos los diagramas del modelo, la arquitectura del sistema y el informe de la actividad.

12. Repositorio de GitHub

Repositorio del proyecto:

https://github.com/joseph-guerra-21/Guerra_Joseph_POO_U4
