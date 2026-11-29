package persistencia;

import static org.junit.jupiter.api.Assertions.*;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import uni1a.ClaseVirtual;
import uni1a.ContenidoAudiovisual;
import uni1a.Documental;
import uni1a.Pelicula;
import uni1a.PodcastEducativo;
import uni1a.SerieDeTV;
import un1a.Actor;
import un1a.Investigador;

class CsvContenidoRepositoryTest {

    @TempDir
    Path directorioTemporal;

    @Test
    void guardarYCargarTodosLosTiposDeContenido() throws IOException {
        Path archivo = directorioTemporal.resolve("datos/contenidos.csv");

        CsvContenidoRepository repositorio =
                new CsvContenidoRepository(new GestorArchivosCSV(), archivo);

        Pelicula pelicula = new Pelicula(
                "Película, especial", 120, "Drama", "Estudio Norte");
        pelicula.agregarActor(new Actor("Ana Torres", "Drama"));

        SerieDeTV serie = new SerieDeTV(
                "Serie científica", 40, "Educativo", 0);
        serie.agregarTemporada("Primera", 8);
        serie.agregarTemporada("Segunda", 10);

        Investigador investigador = new Investigador(
                "Luis Pérez", "Física", "Universidad Central");

        Documental documental = new Documental(
                "El universo", 50, "Ciencia", "Astronomía");
        documental.asignarInvestigador(investigador);

        PodcastEducativo podcast = new PodcastEducativo(
                "Ciencia al día", 30, "Educativo", "María", "Spotify");
        podcast.asignarAsesor(investigador);

        ClaseVirtual clase = new ClaseVirtual(
                "Java básico", 60, "Educativo",
                "Programación", "Básico");

        List<ContenidoAudiovisual> originales = List.of(
                pelicula, serie, documental, podcast, clase);

        repositorio.guardar(originales);
        List<ContenidoAudiovisual> recuperados = repositorio.cargar();

        assertEquals(5, recuperados.size());

        Pelicula peliculaRecuperada = (Pelicula) recuperados.get(0);
        assertEquals("Película, especial", peliculaRecuperada.getTitulo());
        assertEquals("Estudio Norte", peliculaRecuperada.getEstudio());
        assertEquals(1, peliculaRecuperada.getActores().size());
        assertEquals("Ana Torres",
                peliculaRecuperada.getActores().get(0).getNombre());

        SerieDeTV serieRecuperada = (SerieDeTV) recuperados.get(1);
        assertEquals(2, serieRecuperada.getTemporadas());
        assertEquals(10, serieRecuperada.getListaTemporadas()
                .get(1).getCantidadEpisodios());

        Documental documentalRecuperado =
                (Documental) recuperados.get(2);
        assertEquals("Astronomía", documentalRecuperado.getTema());
        assertEquals("Luis Pérez",
                documentalRecuperado.getInvestigador().getNombre());

        PodcastEducativo podcastRecuperado =
                (PodcastEducativo) recuperados.get(3);
        assertEquals("Spotify", podcastRecuperado.getPlataforma());
        assertEquals("Luis Pérez",
                podcastRecuperado.getAsesor().getNombre());

        ClaseVirtual claseRecuperada =
                (ClaseVirtual) recuperados.get(4);
        assertEquals("Programación", claseRecuperada.getMateria());
        assertNull(claseRecuperada.getInstructor());
    }

    @Test
    void cargarArchivoInexistenteDevuelveListaVacia() throws IOException {
        Path archivo = directorioTemporal.resolve("no-existe.csv");

        CsvContenidoRepository repositorio =
                new CsvContenidoRepository(new GestorArchivosCSV(), archivo);

        assertTrue(repositorio.cargar().isEmpty());
    }

    @Test
    void rechazarRegistroConDuracionNoNumerica() throws IOException {
        Path archivo = directorioTemporal.resolve("invalido.csv");
        Files.writeString(
                archivo,
                "Pelicula,Titulo,no-numero,Drama,Estudio,0");

        CsvContenidoRepository repositorio =
                new CsvContenidoRepository(new GestorArchivosCSV(), archivo);

        assertThrows(IOException.class, repositorio::cargar);
    }

    @Test
    void rechazarRepositorioConRutaNula() {
        assertThrows(IllegalArgumentException.class,
                () -> new CsvContenidoRepository(
                        new GestorArchivosCSV(), null));
    }
}
