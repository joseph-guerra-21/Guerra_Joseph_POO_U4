package uni1a;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class SerieDeTVTest {

    @Test
    void probarConstructor() {
        SerieDeTV serie = new SerieDeTV(
            "Dark", 50, "Suspenso", 2);

        assertEquals(2, serie.getTemporadas());
        assertEquals("Temporada 1",
            serie.getListaTemporadas().get(0).getNombre());
    }

    @Test
    void rechazarCantidadNegativaConstructor() {
        assertThrows(IllegalArgumentException.class,
            () -> new SerieDeTV("Dark", 50, "Suspenso", -1));
    }

    @Test
    void probarAumentarTemporadas() {
        SerieDeTV serie = new SerieDeTV(
            "Dark", 50, "Suspenso", 1);

        serie.setTemporadas(3);

        assertEquals(3, serie.getTemporadas());
    }

    @Test
    void probarReducirTemporadas() {
        SerieDeTV serie = new SerieDeTV(
            "Dark", 50, "Suspenso", 3);

        serie.setTemporadas(1);

        assertEquals(1, serie.getTemporadas());
    }

    @Test
    void rechazarCantidadNegativaSetter() {
        SerieDeTV serie = new SerieDeTV(
            "Dark", 50, "Suspenso", 1);

        assertThrows(IllegalArgumentException.class,
            () -> serie.setTemporadas(-1));
    }

    @Test
    void probarAgregarTemporada() {
        SerieDeTV serie = new SerieDeTV(
            "Dark", 50, "Suspenso", 0);

        serie.agregarTemporada("Especial", 8);

        assertEquals(1, serie.getTemporadas());
        assertEquals("Especial",
            serie.getListaTemporadas().get(0).getNombre());
        assertEquals(8,
            serie.getListaTemporadas().get(0).getCantidadEpisodios());
    }

    @Test
    void rechazarNombreVacioONulo() {
        SerieDeTV serie = new SerieDeTV(
            "Dark", 50, "Suspenso", 0);

        assertThrows(IllegalArgumentException.class,
            () -> serie.agregarTemporada("", 5));

        assertThrows(IllegalArgumentException.class,
            () -> serie.agregarTemporada(null, 5));
    }

    @Test
    void rechazarEpisodiosNoPositivos() {
        SerieDeTV serie = new SerieDeTV(
            "Dark", 50, "Suspenso", 0);

        assertThrows(IllegalArgumentException.class,
            () -> serie.agregarTemporada("Especial", 0));

        assertThrows(IllegalArgumentException.class,
            () -> serie.agregarTemporada("Especial", -1));
    }

    @Test
    void probarQuitarTemporada() {
        SerieDeTV serie = new SerieDeTV(
            "Dark", 50, "Suspenso", 2);

        assertTrue(serie.quitarTemporada(1));
        assertEquals(1, serie.getTemporadas());
        assertFalse(serie.quitarTemporada(1));
    }

    @Test
    void listaNoModificable() {
        SerieDeTV serie = new SerieDeTV(
            "Dark", 50, "Suspenso", 2);

        assertThrows(UnsupportedOperationException.class,
            () -> serie.getListaTemporadas().clear());
    }

    @Test
    void probarMostrarDetalles() {
        SerieDeTV serie = new SerieDeTV(
            "Dark", 50, "Suspenso", 1);

        assertDoesNotThrow(() -> serie.mostrarDetalles());
    }
}