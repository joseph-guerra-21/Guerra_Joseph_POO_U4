package uni1a;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import un1a.Investigador;

class ClaseVirtualTest {

    @Test
    void probarConstructor() {
        ClaseVirtual clase = new ClaseVirtual(
                "Java básico", 60, "Educativo",
                "Programación", "Básico");

        assertEquals("Java básico", clase.getTitulo());
        assertEquals(60, clase.getDuracionEnMinutos());
        assertEquals("Educativo", clase.getGenero());
        assertEquals("Programación", clase.getMateria());
        assertEquals("Básico", clase.getNivel());
    }

    @Test
    void rechazarMateriaYNivelVacios() {
        ClaseVirtual clase = new ClaseVirtual(
                "Java básico", 60, "Educativo",
                "Programación", "Básico");

        assertThrows(IllegalArgumentException.class,
                () -> clase.setMateria(" "));
        assertThrows(IllegalArgumentException.class,
                () -> clase.setNivel(null));
    }

    @Test
    void asignarYDesvincularInstructor() {
        ClaseVirtual clase = new ClaseVirtual(
                "Java básico", 60, "Educativo",
                "Programación", "Básico");
        Investigador instructor = new Investigador(
                "Carlos Ruiz", "Informática", "UPS");

        clase.asignarInstructor(instructor);
        assertSame(instructor, clase.getInstructor());

        clase.desvincularInstructor();
        assertNull(clase.getInstructor());
    }

    @Test
    void rechazarInstructorNulo() {
        ClaseVirtual clase = new ClaseVirtual(
                "Java básico", 60, "Educativo",
                "Programación", "Básico");

        assertThrows(IllegalArgumentException.class,
                () -> clase.asignarInstructor(null));
    }
}
