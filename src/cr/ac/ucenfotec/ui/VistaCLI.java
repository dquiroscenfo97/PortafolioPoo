package cr.ac.ucenfotec.ui.CLI;

import cr.ac.ucenfotec.bl.entities.EstadoCelda;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class VistaCLI {
    private static final BufferedReader entrada = new BufferedReader(new InputStreamReader(System.in));

    // ========================================================================
    // LECTURA DE DATOS
    // ========================================================================

    public static String leerTexto() throws IOException {
        return entrada.readLine().trim();
    }

    public static String leerTextoConMensaje(String mensaje) throws IOException {
        System.out.print(mensaje);
        return leerTexto();
    }

    public static int leerEntero(String mensaje) throws IOException {
        System.out.print(mensaje);
        while (true) {
            try {
                return Integer.parseInt(leerTexto());
            } catch (NumberFormatException e) {
                System.out.print("✗ Error: Ingrese un número entero válido. " + mensaje);
            }
        }
    }

    // ========================================================================
    // SALIDA DE DATOS
    // ========================================================================

    public static void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }

    public static void mostrarTablero(String dibujoTablero) {
        System.out.println("\n" + dibujoTablero);
    }

    // ========================================================================
    // FLUJO PRINCIPAL
    // ========================================================================

    public static void iniciar() throws Exception {
        menuPrincipal();
    }

    public static void menuPrincipal() throws Exception {
        int opcion = -1;
        while (opcion != 0) {
            mostrarMensaje("\n========================================");
            mostrarMensaje("         BUSCAMINAS - MENÚ PRINCIPAL    ");
            mostrarMensaje("========================================");
            mostrarMensaje("1. Nueva partida");
            mostrarMensaje("2. Cargar partida guardada");
            mostrarMensaje("3. Ver estadísticas de jugadores");
            mostrarMensaje("0. Salir");
            opcion = leerEntero("Seleccione una opción: ");

            if (opcion >= 0 && opcion <= 3) {
                cr.ac.ucenfotec.tl.ControladorJuego.procesarMenuPrincipal(opcion);
            } else {
                mostrarMensaje("✗ Error: Opción no válida.");
            }
        }
        mostrarMensaje("¡Gracias por jugar!");
    }

    public static void menuNuevaPartida() throws Exception {
        int opcion = -1;
        while (opcion != 0) {
            mostrarMensaje("\n========================================");
            mostrarMensaje("         NUEVA PARTIDA                  ");
            mostrarMensaje("========================================");
            mostrarMensaje("1. Iniciar partida con configuración personalizada");
            mostrarMensaje("0. Volver al menú principal");
            opcion = leerEntero("Seleccione una opción: ");

            if (opcion >= 0 && opcion <= 1) {
                cr.ac.ucenfotec.tl.ControladorJuego.procesarNuevaPartida(opcion);
            } else {
                mostrarMensaje("✗ Error: Opción no válida.");
            }
        }
    }

    public static void menuJugar() throws Exception {
        int opcion = -1;
        while (opcion != 0 && cr.ac.ucenfotec.tl.ControladorJuego.esPartidaActiva()) {
            mostrarMensaje("\n========================================");
            mostrarMensaje("         EN JUEGO                       ");
            mostrarMensaje("========================================");
            mostrarMensaje("1. Revelar celda");
            mostrarMensaje("2. Marcar/Desmarcar bandera");
            mostrarMensaje("0. Abandonar partida");
            opcion = leerEntero("Seleccione una opción: ");

            if (opcion >= 0 && opcion <= 2) {
                cr.ac.ucenfotec.tl.ControladorJuego.procesarJugar(opcion);
            } else {
                mostrarMensaje("✗ Error: Opción no válida.");
            }
        }
    }
}