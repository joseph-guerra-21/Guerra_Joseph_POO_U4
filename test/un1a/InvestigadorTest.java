package un1a;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

class InvestigadorTest {

    @Test
    void probarConstructor() {
        Investigador i = new Investigador(
            "Ana Ruiz", "Biologia", "Universidad Central");

        assertEquals("Ana Ruiz", i.getNombre());
        assertEquals("Biologia", i.getEspecialidad());
        assertEquals("Universidad Central", i.getInstitucion());
    }

    @Test
    void rechazarNombreVacioONulo() {
        assertThrows(IllegalArgumentException.class,
            () -> new Investigador("", "Biologia", "UCE"));

        assertThrows(IllegalArgumentException.class,
            () -> new Investigador(null, "Biologia", "UCE"));
    }

    @Test
    void rechazarEspecialidadVaciaONula() {
        assertThrows(IllegalArgumentException.class,
            () -> new Investigador("Ana", "", "UCE"));

        assertThrows(IllegalArgumentException.class,
            () -> new Investigador("Ana", null, "UCE"));
    }

    @Test
    void rechazarInstitucionVaciaONula() {
        assertThrows(IllegalArgumentException.class,
            () -> new Investigador("Ana", "Biologia", ""));

        assertThrows(IllegalArgumentException.class,
            () -> new Investigador("Ana", "Biologia", null));
    }

    @Test
    void probarCambioNombre() {
        Investigador i = new Investigador(
            "Ana", "Biologia", "UCE");

        i.setNombre("Carlos");

        assertEquals("Carlos", i.getNombre());
    }

    @Test
    void rechazarCambioNombreVacioONulo() {
        Investigador i = new Investigador(
            "Ana", "Biologia", "UCE");

        assertThrows(IllegalArgumentException.class,
            () -> i.setNombre(""));

        assertThrows(IllegalArgumentException.class,
            () -> i.setNombre(null));
    }

    @Test
    void probarCambioEspecialidad() {
        Investigador i = new Investigador(
            "Ana", "Biologia", "UCE");

        i.setEspecialidad("Quimica");

        assertEquals("Quimica", i.getEspecialidad());
    }

    @Test
    void rechazarCambioEspecialidadVaciaONula() {
        Investigador i = new Investigador(
            "Ana", "Biologia", "UCE");

        assertThrows(IllegalArgumentException.class,
            () -> i.setEspecialidad(""));

        assertThrows(IllegalArgumentException.class,
            () -> i.setEspecialidad(null));
    }

    @Test
    void probarCambioInstitucion() {
        Investigador i = new Investigador(
            "Ana", "Biologia", "UCE");

        i.setInstitucion("Universidad Nacional");

        assertEquals("Universidad Nacional", i.getInstitucion());
    }

    @Test
    void rechazarCambioInstitucionVaciaONula() {
        Investigador i = new Investigador(
            "Ana", "Biologia", "UCE");

        assertThrows(IllegalArgumentException.class,
            () -> i.setInstitucion(""));

        assertThrows(IllegalArgumentException.class,
            () -> i.setInstitucion(null));
    }

    @Test
    void probarMostrarDetalles() {
        Investigador i = new Investigador(
            "Ana Ruiz", "Biologia", "UCE");

        ByteArrayOutputStream salida = new ByteArrayOutputStream();
        PrintStream anterior = System.out;

        try {
            System.setOut(new PrintStream(salida));
            i.mostrarDetalles();
        } finally {
            System.setOut(anterior);
        }

        String resultado = salida.toString();

        assertTrue(resultado.contains("Ana Ruiz"));
        assertTrue(resultado.contains("Biologia"));
        assertTrue(resultado.contains("UCE"));
    }
}