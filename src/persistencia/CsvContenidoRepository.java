package persistencia;

import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

import uni1a.ClaseVirtual;
import uni1a.ContenidoAudiovisual;
import uni1a.Documental;
import uni1a.Pelicula;
import uni1a.PodcastEducativo;
import uni1a.SerieDeTV;
import un1a.Actor;
import un1a.Investigador;
import un1a.Temporada;

/**
 * Implementación de la persistencia de contenidos mediante archivos CSV.
 * Se encarga de convertir los objetos del modelo a filas CSV y viceversa.
 */
public class CsvContenidoRepository implements ContenidoRepository {

    private final GestorArchivosCSV gestorCSV;
    private final Path archivo;

    public CsvContenidoRepository(GestorArchivosCSV gestorCSV, Path archivo) {
        if (gestorCSV == null || archivo == null) {
            throw new IllegalArgumentException(
                    "El gestor CSV y la ruta del archivo son obligatorios.");
        }
        this.gestorCSV = gestorCSV;
        this.archivo = archivo;
    }

    @Override
    public void guardar(List<ContenidoAudiovisual> contenidos)
            throws IOException {

        if (contenidos == null) {
            throw new IllegalArgumentException(
                    "La lista de contenidos no puede ser nula.");
        }

        List<List<String>> registros = new ArrayList<>();

        for (ContenidoAudiovisual contenido : contenidos) {
            if (contenido == null) {
                throw new IllegalArgumentException(
                        "La lista no puede contener elementos nulos.");
            }
            registros.add(convertirAFila(contenido));
        }

        gestorCSV.escribir(archivo, registros);
    }

    @Override
    public List<ContenidoAudiovisual> cargar() throws IOException {
        List<List<String>> registros = gestorCSV.leer(archivo);
        List<ContenidoAudiovisual> contenidos = new ArrayList<>();

        for (int i = 0; i < registros.size(); i++) {
            try {
                contenidos.add(crearContenido(registros.get(i)));
            } catch (IOException | IllegalArgumentException e) {
                throw new IOException(
                        "Error en el registro " + (i + 1) + ": "
                        + e.getMessage(), e);
            }
        }

        return contenidos;
    }

    private List<String> convertirAFila(ContenidoAudiovisual contenido) {
        List<String> fila = new ArrayList<>();

        fila.add(contenido.getClass().getSimpleName());
        fila.add(contenido.getTitulo());
        fila.add(String.valueOf(contenido.getDuracionEnMinutos()));
        fila.add(contenido.getGenero());

        if (contenido instanceof Pelicula) {
            Pelicula pelicula = (Pelicula) contenido;
            fila.add(pelicula.getEstudio());
            fila.add(String.valueOf(pelicula.getActores().size()));

            for (Actor actor : pelicula.getActores()) {
                fila.add(actor.getNombre());
                fila.add(actor.getEspecialidad());
            }

        } else if (contenido instanceof SerieDeTV) {
            SerieDeTV serie = (SerieDeTV) contenido;
            fila.add(String.valueOf(serie.getListaTemporadas().size()));

            for (Temporada temporada : serie.getListaTemporadas()) {
                fila.add(temporada.getNombre());
                fila.add(String.valueOf(temporada.getCantidadEpisodios()));
            }

        } else if (contenido instanceof Documental) {
            Documental documental = (Documental) contenido;
            fila.add(documental.getTema());
            agregarInvestigador(fila, documental.getInvestigador());

        } else if (contenido instanceof PodcastEducativo) {
            PodcastEducativo podcast = (PodcastEducativo) contenido;
            fila.add(podcast.getPresentador());
            fila.add(podcast.getPlataforma());
            agregarInvestigador(fila, podcast.getAsesor());

        } else if (contenido instanceof ClaseVirtual) {
            ClaseVirtual clase = (ClaseVirtual) contenido;
            fila.add(clase.getMateria());
            fila.add(clase.getNivel());
            agregarInvestigador(fila, clase.getInstructor());

        } else {
            throw new IllegalArgumentException(
                    "Tipo de contenido no soportado: "
                    + contenido.getClass().getName());
        }

        return fila;
    }

    private void agregarInvestigador(
            List<String> fila, Investigador investigador) {

        if (investigador == null) {
            fila.add("");
            fila.add("");
            fila.add("");
        } else {
            fila.add(investigador.getNombre());
            fila.add(investigador.getEspecialidad());
            fila.add(investigador.getInstitucion());
        }
    }

    private ContenidoAudiovisual crearContenido(List<String> fila)
            throws IOException {

        if (fila == null || fila.size() < 4) {
            throw new IOException("Registro incompleto.");
        }

        String tipo = fila.get(0);
        String titulo = fila.get(1);
        int duracion = convertirEntero(fila.get(2), "duración");
        String genero = fila.get(3);

        if (titulo == null || titulo.trim().isEmpty()) {
            throw new IOException("El título está vacío.");
        }
        if (genero == null || genero.trim().isEmpty()) {
            throw new IOException("El género está vacío.");
        }
        if (duracion <= 0) {
            throw new IOException("La duración debe ser mayor que cero.");
        }

        switch (tipo) {
            case "Pelicula": {
                exigirCampos(fila, 6, "película");

                String estudio = fila.get(4);
                int cantidadActores = convertirEntero(
                        fila.get(5), "cantidad de actores");

                if (cantidadActores < 0
                        || fila.size() != 6 + cantidadActores * 2) {
                    throw new IOException(
                            "La cantidad de actores no coincide con los datos.");
                }

                Pelicula pelicula = new Pelicula(
                        titulo, duracion, genero, estudio);

                int posicion = 6;
                for (int i = 0; i < cantidadActores; i++) {
                    pelicula.agregarActor(new Actor(
                            fila.get(posicion),
                            fila.get(posicion + 1)));
                    posicion += 2;
                }
                return pelicula;
            }

            case "SerieDeTV": {
                exigirCampos(fila, 5, "serie");

                int cantidadTemporadas = convertirEntero(
                        fila.get(4), "cantidad de temporadas");

                if (cantidadTemporadas < 0
                        || fila.size() != 5 + cantidadTemporadas * 2) {
                    throw new IOException(
                            "La cantidad de temporadas no coincide con los datos.");
                }

                SerieDeTV serie = new SerieDeTV(
                        titulo, duracion, genero, 0);

                int posicion = 5;
                for (int i = 0; i < cantidadTemporadas; i++) {
                    String nombre = fila.get(posicion);
                    int episodios = convertirEntero(
                            fila.get(posicion + 1), "episodios");
                    serie.agregarTemporada(nombre, episodios);
                    posicion += 2;
                }
                return serie;
            }

            case "Documental": {
                exigirCampos(fila, 8, "documental");

                Documental documental = new Documental(
                        titulo, duracion, genero, fila.get(4));

                Investigador investigador =
                        leerInvestigadorDesdeFila(fila, 5);

                if (investigador != null) {
                    documental.asignarInvestigador(investigador);
                }
                return documental;
            }

            case "PodcastEducativo": {
                exigirCampos(fila, 9, "podcast");

                PodcastEducativo podcast = new PodcastEducativo(
                        titulo, duracion, genero, fila.get(4), fila.get(5));

                Investigador asesor = leerInvestigadorDesdeFila(fila, 6);
                if (asesor != null) {
                    podcast.asignarAsesor(asesor);
                }
                return podcast;
            }

            case "ClaseVirtual": {
                exigirCampos(fila, 9, "clase virtual");

                ClaseVirtual clase = new ClaseVirtual(
                        titulo, duracion, genero, fila.get(4), fila.get(5));

                Investigador instructor =
                        leerInvestigadorDesdeFila(fila, 6);

                if (instructor != null) {
                    clase.asignarInstructor(instructor);
                }
                return clase;
            }

            default:
                throw new IOException(
                        "Tipo de contenido desconocido: " + tipo);
        }
    }

    private Investigador leerInvestigadorDesdeFila(
            List<String> fila, int posicion) throws IOException {

        String nombre = fila.get(posicion);
        String especialidad = fila.get(posicion + 1);
        String institucion = fila.get(posicion + 2);

        if (nombre.isEmpty() && especialidad.isEmpty()
                && institucion.isEmpty()) {
            return null;
        }

        return new Investigador(nombre, especialidad, institucion);
    }

    private void exigirCampos(
            List<String> fila, int minimo, String tipo) throws IOException {

        if (fila.size() < minimo) {
            throw new IOException("Registro de " + tipo + " incompleto.");
        }
    }

    private int convertirEntero(String valor, String campo)
            throws IOException {
        try {
            return Integer.parseInt(valor);
        } catch (NumberFormatException e) {
            throw new IOException(
                    "Valor numérico inválido en " + campo + ": " + valor, e);
        }
    }
}
