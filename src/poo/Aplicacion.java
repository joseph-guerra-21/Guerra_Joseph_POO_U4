package poo;

import java.nio.file.Path;

import controlador.ContenidoController;
import persistencia.CsvContenidoRepository;
import persistencia.GestorArchivosCSV;
import vista.ConsolaVista;

/**
 * Punto de entrada de la aplicación audiovisual.
 */
public class Aplicacion {

    public static void main(String[] args) {
        ConsolaVista vista = new ConsolaVista();

        CsvContenidoRepository repositorio =
                new CsvContenidoRepository(
                        new GestorArchivosCSV(),
                        Path.of("datos", "contenidos.csv"));

        ContenidoController controlador =
                new ContenidoController(vista, repositorio);

        controlador.iniciar();
    }
}
