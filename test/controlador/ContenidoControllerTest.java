package controlador;

import static org.junit.jupiter.api.Assertions.*;

import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

import org.junit.jupiter.api.Test;

import persistencia.ContenidoRepository;
import uni1a.ContenidoAudiovisual;
import uni1a.Pelicula;
import vista.VistaContenido;

class ContenidoControllerTest {

    @Test
    void registrarPeliculaYGuardarMedianteRepositorio() {
        VistaFalsa vista = new VistaFalsa(
                List.of(1, 7, 0),
                List.of("Película de prueba", "Drama", "Estudio Norte"),
                List.of(90, 0));

        RepositorioFalso repositorio = new RepositorioFalso();

        ContenidoController controlador =
                new ContenidoController(vista, repositorio);

        controlador.iniciar();

        assertEquals(1, repositorio.guardados.size());
        assertInstanceOf(Pelicula.class, repositorio.guardados.get(0));

        Pelicula pelicula = (Pelicula) repositorio.guardados.get(0);
        assertEquals("Película de prueba", pelicula.getTitulo());
        assertEquals(90, pelicula.getDuracionEnMinutos());
        assertEquals("Drama", pelicula.getGenero());
        assertEquals("Estudio Norte", pelicula.getEstudio());
        assertTrue(vista.mensajes.stream()
                .anyMatch(m -> m.contains("guardó 1 contenido")));
    }

    private static class VistaFalsa implements VistaContenido {

        private final Queue<Integer> opciones;
        private final Queue<String> textos;
        private final Queue<Integer> enteros;
        private final List<String> mensajes = new ArrayList<>();

        VistaFalsa(
                List<Integer> opciones,
                List<String> textos,
                List<Integer> enteros) {
            this.opciones = new ArrayDeque<>(opciones);
            this.textos = new ArrayDeque<>(textos);
            this.enteros = new ArrayDeque<>(enteros);
        }

        @Override
        public void mostrarMenuPrincipal() {
            // No se necesita salida de consola en esta prueba.
        }

        @Override
        public int leerOpcion() {
            return opciones.remove();
        }

        @Override
        public String leerTexto(String mensaje) {
            return textos.remove();
        }

        @Override
        public int leerEntero(String mensaje) {
            return enteros.remove();
        }

        @Override
        public void mostrarMensaje(String mensaje) {
            mensajes.add(mensaje);
        }

        @Override
        public void mostrarError(String mensaje) {
            mensajes.add("ERROR: " + mensaje);
        }
    }

    private static class RepositorioFalso implements ContenidoRepository {

        private List<ContenidoAudiovisual> guardados = new ArrayList<>();

        @Override
        public void guardar(List<ContenidoAudiovisual> contenidos)
                throws IOException {
            guardados = new ArrayList<>(contenidos);
        }

        @Override
        public List<ContenidoAudiovisual> cargar() {
            return new ArrayList<>(guardados);
        }
    }
}
