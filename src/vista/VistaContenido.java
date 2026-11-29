package vista;

/**
 * Contrato de la vista: solo define las operaciones de interacción con el usuario.
 */
public interface VistaContenido {

    void mostrarMenuPrincipal();

    int leerOpcion();

    String leerTexto(String mensaje);

    int leerEntero(String mensaje);

    void mostrarMensaje(String mensaje);

    void mostrarError(String mensaje);
}
