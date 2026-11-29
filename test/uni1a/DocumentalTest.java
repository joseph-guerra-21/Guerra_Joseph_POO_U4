package uni1a;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import un1a.Investigador;

class DocumentalTest {

    @Test
    void probarConstructorYTema() {
        Documental documental = new Documental(
                "El universo", 50, "Ciencia", "Astronomía");

        assertEquals("El universo", documental.getTitulo());
        assertEquals(50, documental.getDuracionEnMinutos());
        assertEquals("Ciencia", documental.getGenero());
        assertEquals("Astronomía", documental.getTema());
    }

    @Test
    void rechazarTemaVacioONulo() {
        Documental documental = new Documental(
                "El universo", 50, "Ciencia", "Astronomía");

        assertThrows(IllegalArgumentException.class,
                () -> documental.setTema(""));
        assertThrows(IllegalArgumentException.class,
                () -> documental.setTema(null));
    }

    @Test
    void asignarYDesvincularInvestigador() {
        Documental documental = new Documental(
                "El universo", 50, "Ciencia", "Astronomía");
        Investigador investigador = new Investigador(
                "Luis Pérez", "Física", "Universidad Central");

        documental.asignarInvestigador(investigador);
        assertSame(investigador, documental.getInvestigador());

        documental.desvincularInvestigador();
        assertNull(documental.getInvestigador());
    }

    @Test
    void rechazarInvestigadorNulo() {
        Documental documental = new Documental(
                "El universo", 50, "Ciencia", "Astronomía");

        assertThrows(IllegalArgumentException.class,
                () -> documental.asignarInvestigador(null));
    }
}
