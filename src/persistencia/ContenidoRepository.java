package persistencia;

import java.io.IOException;
import java.util.List;

import uni1a.ContenidoAudiovisual;

/**
 * Contrato de persistencia para los contenidos audiovisuales.
 */
public interface ContenidoRepository {

    void guardar(List<ContenidoAudiovisual> contenidos) throws IOException;

    List<ContenidoAudiovisual> cargar() throws IOException;
}
