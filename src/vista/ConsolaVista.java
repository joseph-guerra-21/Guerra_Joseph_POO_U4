package vista;

import java.util.Scanner;

public class ConsolaVista implements VistaContenido {

    private final Scanner entrada;

    public ConsolaVista() {
        entrada = new Scanner(System.in);
    }

    // Muestra el menú principal del sistema.
    @Override
    public void mostrarMenuPrincipal() {

        System.out.println("\n==================================");
        System.out.println("   SISTEMA DE CONTENIDO AUDIOVISUAL");
        System.out.println("==================================");
        System.out.println("1. Registrar película");
        System.out.println("2. Registrar serie de televisión");
        System.out.println("3. Registrar documental");
        System.out.println("4. Registrar podcast educativo");
        System.out.println("5. Registrar clase virtual");
        System.out.println("6. Mostrar contenidos");
        System.out.println("7. Guardar contenidos en CSV");
        System.out.println("8. Cargar contenidos desde CSV");
        System.out.println("0. Salir");
        System.out.println("==================================");
    }

    // Solicita una opción al usuario.
    @Override
    public int leerOpcion() {
        return leerEntero("Seleccione una opción: ");
    }

    // Solicita un texto al usuario.
    @Override
    public String leerTexto(String mensaje) {

        System.out.print(mensaje);
        return entrada.nextLine().trim();
    }

    // Solicita un número entero y controla entradas incorrectas.
    @Override
    public int leerEntero(String mensaje) {

        while (true) {

            System.out.print(mensaje);
            String valor = entrada.nextLine().trim();

            try {
                return Integer.parseInt(valor);

            } catch (NumberFormatException e) {

                mostrarError("Debe ingresar un número entero válido.");
            }
        }
    }

    // Muestra mensajes informativos.
    @Override
    public void mostrarMensaje(String mensaje) {
        System.out.println("\n" + mensaje);
    }

    // Muestra mensajes de error.
    @Override
    public void mostrarError(String mensaje) {
        System.out.println("ERROR: " + mensaje);
    }

    // Muestra una línea separadora.
    public void mostrarSeparador() {
        System.out.println("----------------------------------");
    }
}