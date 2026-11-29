package uni1a;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import un1a.Investigador;

class PodcastEducativoTest {

    @Test
    void probarConstructor() {
        PodcastEducativo podcast = new PodcastEducativo(
                "Ciencia al día", 30, "Educativo", "María", "Spotify");

        assertEquals("Ciencia al día", podcast.getTitulo());
        assertEquals(30, podcast.getDuracionEnMinutos());
        assertEquals("Educativo", podcast.getGenero());
        assertEquals("María", podcast.getPresentador());
        assertEquals("Spotify", podcast.getPlataforma());
    }

    @Test
    void rechazarPresentadorYPlataformaVacios() {
        PodcastEducativo podcast = new PodcastEducativo(
                "Ciencia al día", 30, "Educativo", "María", "Spotify");

        assertThrows(IllegalArgumentException.class,
                () -> podcast.setPresentador(" "));
        assertThrows(IllegalArgumentException.class,
                () -> podcast.setPlataforma(null));
    }

    @Test
    void asignarYDesvincularAsesor() {
        PodcastEducativo podcast = new PodcastEducativo(
                "Ciencia al día", 30, "Educativo", "María", "Spotify");
        Investigador asesor = new Investigador(
                "Ana Ruiz", "Biología", "UCE");

        podcast.asignarAsesor(asesor);
        assertSame(asesor, podcast.getAsesor());

        podcast.desvincularAsesor();
        assertNull(podcast.getAsesor());
    }

    @Test
    void rechazarAsesorNulo() {
        PodcastEducativo podcast = new PodcastEducativo(
                "Ciencia al día", 30, "Educativo", "María", "Spotify");

        assertThrows(IllegalArgumentException.class,
                () -> podcast.asignarAsesor(null));
    }
}
