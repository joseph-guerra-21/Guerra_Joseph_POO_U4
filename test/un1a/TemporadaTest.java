package un1a;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class TemporadaTest {

    @Test
    void probarConstructor() {
        Temporada t = new Temporada(1, 10, "Primera");

        assertEquals(1, t.getNumero());
        assertEquals(10, t.getCantidadEpisodios());
        assertEquals("Primera", t.getNombre());
    }

    @Test
    void rechazarNumeroNoPositivo() {
        assertThrows(IllegalArgumentException.class,
            () -> new Temporada(0, 10, "Primera"));

        assertThrows(IllegalArgumentException.class,
            () -> new Temporada(-1, 10, "Primera"));
    }

    @Test
    void rechazarEpisodiosNoPositivos() {
        assertThrows(IllegalArgumentException.class,
            () -> new Temporada(1, 0, "Primera"));

        assertThrows(IllegalArgumentException.class,
            () -> new Temporada(1, -2, "Primera"));
    }

    @Test
    void rechazarNombreVacioONulo() {
        assertThrows(IllegalArgumentException.class,
            () -> new Temporada(1, 10, ""));

        assertThrows(IllegalArgumentException.class,
            () -> new Temporada(1, 10, null));
    }

    @Test
    void probarCambioEpisodios() {
        Temporada t = new Temporada(1, 10, "Primera");

        t.setCantidadEpisodios(12);

        assertEquals(12, t.getCantidadEpisodios());
    }

    @Test
    void rechazarCambioEpisodiosNoPositivos() {
        Temporada t = new Temporada(1, 10, "Primera");

        assertThrows(IllegalArgumentException.class,
            () -> t.setCantidadEpisodios(0));

        assertThrows(IllegalArgumentException.class,
            () -> t.setCantidadEpisodios(-1));
    }

    @Test
    void probarCambioNombre() {
        Temporada t = new Temporada(1, 10, "Primera");

        t.setNombre("  Segunda  ");

        assertEquals("Segunda", t.getNombre());
    }

    @Test
    void rechazarCambioNombreVacioONulo() {
        Temporada t = new Temporada(1, 10, "Primera");

        assertThrows(IllegalArgumentException.class,
            () -> t.setNombre(""));

        assertThrows(IllegalArgumentException.class,
            () -> t.setNombre(null));
    }

    @Test
    void probarToString() {
        Temporada t = new Temporada(1, 10, "Primera");

        assertEquals("Primera", t.toString());
    }
}