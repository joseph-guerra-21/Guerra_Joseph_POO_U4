package uni1a;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import un1a.Actor;

class PeliculaTest {

    @Test
    void probarConstructor() {
        Pelicula pelicula = new Pelicula(
            "Titanic", 195, "Drama", "Paramount"
        );

        assertEquals("Titanic", pelicula.getTitulo());
        assertEquals(195, pelicula.getDuracionEnMinutos());
        assertEquals("Drama", pelicula.getGenero());
        assertEquals("Paramount", pelicula.getEstudio());
    }

    @Test
    void probarCambioDeEstudio() {
        Pelicula pelicula = new Pelicula(
            "Titanic", 195, "Drama", "Paramount"
        );

        pelicula.setEstudio(" Warner Bros ");

        assertEquals("Warner Bros", pelicula.getEstudio());
    }

    @Test
    void rechazarEstudioVacio() {
        Pelicula pelicula = new Pelicula(
            "Titanic", 195, "Drama", "Paramount"
        );

        assertThrows(IllegalArgumentException.class,
            () -> pelicula.setEstudio(""));
    }

    @Test
    void agregarActor() {
        Pelicula pelicula = new Pelicula(
            "Titanic", 195, "Drama", "Paramount"
        );

        Actor actor = new Actor("Leonardo", "Drama");

        pelicula.agregarActor(actor);
        pelicula.agregarActor(actor);

        assertEquals(1, pelicula.getActores().size());
    }

    @Test
    void rechazarActorNulo() {
        Pelicula pelicula = new Pelicula(
            "Titanic", 195, "Drama", "Paramount"
        );

        assertThrows(IllegalArgumentException.class,
            () -> pelicula.agregarActor(null));
    }

    @Test
    void quitarActor() {
        Pelicula pelicula = new Pelicula(
            "Titanic", 195, "Drama", "Paramount"
        );

        Actor actor = new Actor("Leonardo", "Drama");

        pelicula.agregarActor(actor);

        assertTrue(pelicula.quitarActor(actor));
        assertEquals(0, pelicula.getActores().size());
    }

    @Test
    void listaActoresNoModificable() {
        Pelicula pelicula = new Pelicula(
            "Titanic", 195, "Drama", "Paramount"
        );

        Actor actor = new Actor("Leonardo", "Drama");
        pelicula.agregarActor(actor);

        assertThrows(UnsupportedOperationException.class,
            () -> pelicula.getActores().clear());
    }
}