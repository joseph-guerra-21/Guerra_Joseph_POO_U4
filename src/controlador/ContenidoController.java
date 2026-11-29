package controlador;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import persistencia.ContenidoRepository;
import uni1a.ClaseVirtual;
import uni1a.ContenidoAudiovisual;
import uni1a.Documental;
import uni1a.Pelicula;
import uni1a.PodcastEducativo;
import uni1a.SerieDeTV;
import un1a.Actor;
import un1a.Investigador;
import vista.VistaContenido;

/**
 * Coordina las acciones del usuario con el modelo y el repositorio.
 */
public class ContenidoController {

    private final VistaContenido vista;
    private final ContenidoRepository repositorio;
    private final List<ContenidoAudiovisual> contenidos;

    public ContenidoController(
            VistaContenido vista, ContenidoRepository repositorio) {

        if (vista == null || repositorio == null) {
            throw new IllegalArgumentException(
                    "La vista y el repositorio son obligatorios.");
        }

        this.vista = vista;
        this.repositorio = repositorio;
        this.contenidos = new ArrayList<>();
    }

    public void iniciar() {
        int opcion;

        do {
            vista.mostrarMenuPrincipal();
            opcion = vista.leerOpcion();

            switch (opcion) {
                case 1:
                    registrarPelicula();
                    break;
                case 2:
                    registrarSerie();
                    break;
                case 3:
                    registrarDocumental();
                    break;
                case 4:
                    registrarPodcast();
                    break;
                case 5:
                    registrarClaseVirtual();
                    break;
                case 6:
                    mostrarContenidos();
                    break;
                case 7:
                    guardarContenidos();
                    break;
                case 8:
                    cargarContenidos();
                    break;
                case 0:
                    vista.mostrarMensaje("Saliendo del sistema...");
                    break;
                default:
                    vista.mostrarError("Opción no válida.");
                    break;
            }
        } while (opcion != 0);
    }

    private void registrarPelicula() {
        String titulo = leerTextoObligatorio("Título: ");
        int duracion = leerEnteroMinimo("Duración en minutos: ", 1);
        String genero = leerTextoObligatorio("Género: ");
        String estudio = leerTextoObligatorio("Estudio: ");

        Pelicula pelicula = new Pelicula(titulo, duracion, genero, estudio);

        int cantidadActores = leerEnteroMinimo("Cantidad de actores: ", 0);
        for (int i = 0; i < cantidadActores; i++) {
            vista.mostrarMensaje("Actor " + (i + 1));
            String nombre = leerTextoObligatorio("Nombre: ");
            String especialidad = leerTextoObligatorio("Especialidad: ");
            pelicula.agregarActor(new Actor(nombre, especialidad));
        }

        contenidos.add(pelicula);
        vista.mostrarMensaje("Película registrada correctamente.");
    }

    private void registrarSerie() {
        String titulo = leerTextoObligatorio("Título: ");
        int duracion = leerEnteroMinimo(
                "Duración de cada episodio en minutos: ", 1);
        String genero = leerTextoObligatorio("Género: ");

        SerieDeTV serie = new SerieDeTV(titulo, duracion, genero, 0);
        int cantidadTemporadas = leerEnteroMinimo(
                "Cantidad de temporadas: ", 0);

        for (int i = 0; i < cantidadTemporadas; i++) {
            vista.mostrarMensaje("Temporada " + (i + 1));
            String nombre = leerTextoObligatorio("Nombre de la temporada: ");
            int episodios = leerEnteroMinimo("Cantidad de episodios: ", 1);
            serie.agregarTemporada(nombre, episodios);
        }

        contenidos.add(serie);
        vista.mostrarMensaje("Serie registrada correctamente.");
    }

    private void registrarDocumental() {
        String titulo = leerTextoObligatorio("Título: ");
        int duracion = leerEnteroMinimo("Duración en minutos: ", 1);
        String genero = leerTextoObligatorio("Género: ");
        String tema = leerTextoObligatorio("Tema: ");

        Documental documental = new Documental(titulo, duracion, genero, tema);

        if (confirmar("¿Asignar investigador?")) {
            documental.asignarInvestigador(leerInvestigador());
        }

        contenidos.add(documental);
        vista.mostrarMensaje("Documental registrado correctamente.");
    }

    private void registrarPodcast() {
        String titulo = leerTextoObligatorio("Título: ");
        int duracion = leerEnteroMinimo("Duración en minutos: ", 1);
        String genero = leerTextoObligatorio("Género: ");
        String presentador = leerTextoObligatorio("Presentador: ");
        String plataforma = leerTextoObligatorio("Plataforma: ");

        PodcastEducativo podcast = new PodcastEducativo(
                titulo, duracion, genero, presentador, plataforma);

        if (confirmar("¿Asignar asesor?")) {
            podcast.asignarAsesor(leerInvestigador());
        }

        contenidos.add(podcast);
        vista.mostrarMensaje("Podcast educativo registrado correctamente.");
    }

    private void registrarClaseVirtual() {
        String titulo = leerTextoObligatorio("Título: ");
        int duracion = leerEnteroMinimo("Duración en minutos: ", 1);
        String genero = leerTextoObligatorio("Género: ");
        String materia = leerTextoObligatorio("Materia: ");
        String nivel = leerTextoObligatorio("Nivel: ");

        ClaseVirtual clase = new ClaseVirtual(
                titulo, duracion, genero, materia, nivel);

        if (confirmar("¿Asignar instructor?")) {
            clase.asignarInstructor(leerInvestigador());
        }

        contenidos.add(clase);
        vista.mostrarMensaje("Clase virtual registrada correctamente.");
    }

    private Investigador leerInvestigador() {
        String nombre = leerTextoObligatorio("Nombre del investigador: ");
        String especialidad = leerTextoObligatorio("Especialidad: ");
        String institucion = leerTextoObligatorio("Institución: ");
        return new Investigador(nombre, especialidad, institucion);
    }

    private void mostrarContenidos() {
        if (contenidos.isEmpty()) {
            vista.mostrarMensaje("No existen contenidos registrados.");
            return;
        }

        vista.mostrarMensaje("LISTA DE CONTENIDOS AUDIOVISUALES");
        for (ContenidoAudiovisual contenido : contenidos) {
            contenido.mostrarDetalles();
        }
    }

    private void guardarContenidos() {
        try {
            repositorio.guardar(contenidos);
            String verbo = contenidos.size() == 1 ? "guardó" : "guardaron";
            String nombre = contenidos.size() == 1 ? "contenido" : "contenidos";
            vista.mostrarMensaje(
                    "Se " + verbo + " " + contenidos.size()
                    + " " + nombre + " correctamente.");
        } catch (IOException | IllegalArgumentException e) {
            vista.mostrarError("No se pudo guardar: " + e.getMessage());
        }
    }

    private void cargarContenidos() {
        try {
            List<ContenidoAudiovisual> cargados = repositorio.cargar();

            if (cargados.isEmpty()) {
                vista.mostrarMensaje(
                        "El archivo CSV no existe o no contiene registros.");
                return;
            }

            // Se reemplazan los datos solo después de una carga completa.
            contenidos.clear();
            contenidos.addAll(cargados);

            String verbo = contenidos.size() == 1 ? "cargó" : "cargaron";
            String nombre = contenidos.size() == 1 ? "contenido" : "contenidos";
            vista.mostrarMensaje(
                    "Se " + verbo + " " + contenidos.size()
                    + " " + nombre + " correctamente.");
        } catch (IOException | IllegalArgumentException e) {
            vista.mostrarError("No se pudo cargar: " + e.getMessage());
        }
    }

    private String leerTextoObligatorio(String mensaje) {
        while (true) {
            String valor = vista.leerTexto(mensaje);
            if (valor != null && !valor.trim().isEmpty()) {
                return valor.trim();
            }
            vista.mostrarError("Este campo no puede estar vacío.");
        }
    }

    private int leerEnteroMinimo(String mensaje, int minimo) {
        while (true) {
            int valor = vista.leerEntero(mensaje);
            if (valor >= minimo) {
                return valor;
            }
            vista.mostrarError(
                    "Ingrese un número mayor o igual que " + minimo + ".");
        }
    }

    private boolean confirmar(String mensaje) {
        while (true) {
            int opcion = vista.leerEntero(
                    mensaje + " (1 = Sí / 0 = No): ");

            if (opcion == 1) {
                return true;
            }
            if (opcion == 0) {
                return false;
            }

            vista.mostrarError("Ingrese 1 para Sí o 0 para No.");
        }
    }
}
