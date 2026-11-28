package un1a;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class ActorTest {

    @Test
    void probarConstructor() {
        Actor actor = new Actor("Leonardo", "Drama");

        assertEquals("Leonardo", actor.getNombre());
        assertEquals("Drama", actor.getEspecialidad());
    }

    @Test
    void probarEspaciosEnBlanco() {
        Actor actor = new Actor(" Leonardo ", " Drama ");

        assertEquals("Leonardo", actor.getNombre());
        assertEquals("Drama", actor.getEspecialidad());
    }

    @Test
    void rechazarNombreVacio() {
        assertThrows(IllegalArgumentException.class,
            () -> new Actor("", "Drama"));
    }

    @Test
    void rechazarNombreNulo() {
        assertThrows(IllegalArgumentException.class,
            () -> new Actor(null, "Drama"));
    }

    @Test
    void rechazarEspecialidadVacia() {
        assertThrows(IllegalArgumentException.class,
            () -> new Actor("Leonardo", ""));
    }

    @Test
    void probarCambioDeNombre() {
        Actor actor = new Actor("Leonardo", "Drama");

        actor.setNombre("Tom");

        assertEquals("Tom", actor.getNombre());
    }

    @Test
    void probarToString() {
        Actor actor = new Actor("Leonardo", "Drama");

        assertEquals("Leonardo (Drama)", actor.toString());
    }
}