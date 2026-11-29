package persistencia;

import static org.junit.jupiter.api.Assertions.*;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class GestorArchivosCSVTest {

    @TempDir
    Path tempDir;

    private final GestorArchivosCSV gestor = new GestorArchivosCSV();

    @Test
    void escribirYLeerConservaLosDatos() throws IOException {

        List<List<String>> datos = List.of(
            List.of("ID", "Nombre"),
            List.of("1", "Joseph"),
            List.of("2", "Maria")
        );

        Path archivo = tempDir.resolve("datos.csv");

        gestor.escribir(archivo, datos);

        assertEquals(datos, gestor.leer(archivo));
    }

    @Test
    void leerArchivoInexistenteDevuelveListaVacia() throws IOException {

        Path archivo = tempDir.resolve("no-existe.csv");

        assertTrue(gestor.leer(archivo).isEmpty());
    }

    @Test
    void escribirCreaCarpetasAutomaticamente() throws IOException {

        Path archivo = tempDir.resolve("carpeta/nueva/datos.csv");

        List<List<String>> datos = List.of(
            List.of("1", "Prueba")
        );

        gestor.escribir(archivo, datos);

        assertTrue(Files.exists(archivo));
        assertEquals(datos, gestor.leer(archivo));
    }

    @Test
    void escribirYLeerCaracteresEspeciales() throws IOException {

        List<List<String>> datos = List.of(
            List.of("1", "Ciencia, arte"),
            List.of("2", "Dijo \"hola\""),
            List.of("3", "Primera linea\nSegunda linea")
        );

        Path archivo = tempDir.resolve("especiales.csv");

        gestor.escribir(archivo, datos);

        assertEquals(datos, gestor.leer(archivo));
    }

    @Test
    void leerCSVInvalidoLanzaExcepcion() throws IOException {

        Path archivo = tempDir.resolve("invalido.csv");

        Files.writeString(
            archivo,
            "\"texto sin cerrar",
            StandardCharsets.UTF_8
        );

        assertThrows(
            IOException.class,
            () -> gestor.leer(archivo)
        );
    }

    @Test
    void rechazarComillasMalUbicadas() throws IOException {

        Path archivo = tempDir.resolve("comillas-mal.csv");

        Files.writeString(
            archivo,
            "Ana\"Maria,2",
            StandardCharsets.UTF_8
        );

        assertThrows(
            IOException.class,
            () -> gestor.leer(archivo)
        );
    }
}