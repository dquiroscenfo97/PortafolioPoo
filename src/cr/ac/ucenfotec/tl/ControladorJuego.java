package cr.ac.ucenfotec.tl;

import cr.ac.ucenfotec.bl.entities.ConfiguracionJuego;
import cr.ac.ucenfotec.bl.entities.Juego;
import cr.ac.ucenfotec.bl.entities.Jugador;
import cr.ac.ucenfotec.bl.exceptions.CeldaNoDisponibleException;
import cr.ac.ucenfotec.bl.exceptions.CoordenadaInvalidaException;
import cr.ac.ucenfotec.bl.exceptions.ConfiguracionInvalidaException;
import cr.ac.ucenfotec.bl.exceptions.PartidaNoIniciadaException;
import cr.ac.ucenfotec.bl.logic.GestorJugador;
import cr.ac.ucenfotec.ui.CLI.VistaCLI;

public class ControladorJuego {

    private static Juego juegoActual = null;
    private static Jugador jugadorActual = null;

    // Método para que VistaCLI verifique si hay partida activa
    public static boolean esPartidaActiva() {
        return juegoActual != null && !juegoActual.esJuegoTerminado();
    }

    public static void procesarMenuPrincipal(int opcion) throws Exception {
        switch (opcion) {
            case 1:
                VistaCLI.menuNuevaPartida();
                break;
            case 2:
                mostrarEstadisticas();
                break;
            case 0:
                VistaCLI.mostrarMensaje("¡Gracias por jugar Buscaminas! Hasta pronto.");
                break;
            default:
                VistaCLI.mostrarMensaje("✗ Opción no válida.");
                break;
        }
    }

    public static void procesarNuevaPartida(int opcion) throws Exception {
        if (opcion == 1) {
            iniciarNuevaPartida();
        }
    }

    private static void iniciarNuevaPartida() {
        try {
            VistaCLI.mostrarMensaje("\n--- CONFIGURACIÓN DE PARTIDA ---");
            String nombre = VistaCLI.leerTextoConMensaje("Nombre del jugador: ");
            int filas = VistaCLI.leerEntero("Número de filas: ");
            int columnas = VistaCLI.leerEntero("Número de columnas: ");
            int minas = VistaCLI.leerEntero("Número de minas: ");

            try {
                GestorJugador.registrarJugador(nombre);
                VistaCLI.mostrarMensaje("✓ Jugador registrado en el sistema.");
            } catch (IllegalArgumentException e) {
                VistaCLI.mostrarMensaje("✓ Jugador ya registrado, continuando...");
            }

            ConfiguracionJuego config = new ConfiguracionJuego(nombre, filas, columnas, minas);
            jugadorActual = new Jugador(config.getNombreJugador());
            juegoActual = new Juego(jugadorActual, config);

            juegoActual.iniciar();
            VistaCLI.mostrarMensaje("✓ Partida iniciada correctamente.");
            VistaCLI.menuJugar();

        } catch (ConfiguracionInvalidaException e) {
            VistaCLI.mostrarMensaje("✗ Error de configuración: " + e.getMessage());
        } catch (Exception e) {
            VistaCLI.mostrarMensaje("✗ Error inesperado: " + e.getMessage());
        }
    }

    public static void procesarJugar(int opcion) throws Exception {
        if (juegoActual == null) {
            VistaCLI.mostrarMensaje("✗ No hay partida activa.");
            return;
        }

        switch (opcion) {
            case 1:
                revelarCelda();
                break;
            case 2:
                marcarBandera();
                break;
            case 0:
                VistaCLI.mostrarMensaje("Partida abandonada.");
                juegoActual = null;
                jugadorActual = null;
                break;
            default:
                VistaCLI.mostrarMensaje("✗ Opción no válida.");
                break;
        }
    }

    private static void revelarCelda() {
        while (true) {
            try {
                VistaCLI.mostrarMensaje("\n--- REVELAR CELDA ---");
                VistaCLI.mostrarTablero(juegoActual.obtenerDibujoTablero());

                int fila = VistaCLI.leerEntero("Fila: ");
                int columna = VistaCLI.leerEntero("Columna: ");

                juegoActual.procesarTurno(fila, columna);

                if (juegoActual.esJuegoTerminado()) {
                    mostrarResultadoPartida();
                    return; // Sale del método inmediatamente
                }

                break;

            } catch (CoordenadaInvalidaException e) {
                VistaCLI.mostrarMensaje("✗ " + e.getMessage());
            } catch (CeldaNoDisponibleException e) {
                VistaCLI.mostrarMensaje("✗ " + e.getMessage());
            } catch (PartidaNoIniciadaException e) {
                VistaCLI.mostrarMensaje("✗ " + e.getMessage());
                break;
            } catch (Exception e) {
                VistaCLI.mostrarMensaje("✗ Error inesperado: " + e.getMessage());
                break;
            }
        }
    }

    private static void marcarBandera() {
        while (true) {
            try {
                VistaCLI.mostrarMensaje("\n--- MARCAR BANDERA ---");
                VistaCLI.mostrarTablero(juegoActual.obtenerDibujoTablero());

                int fila = VistaCLI.leerEntero("Fila: ");
                int columna = VistaCLI.leerEntero("Columna: ");

                juegoActual.marcarBandera(fila, columna);
                VistaCLI.mostrarMensaje("✓ Bandera actualizada correctamente.");

                break;

            } catch (CoordenadaInvalidaException e) {
                VistaCLI.mostrarMensaje("✗ " + e.getMessage());
            } catch (CeldaNoDisponibleException e) {
                VistaCLI.mostrarMensaje("✗ " + e.getMessage());
            } catch (PartidaNoIniciadaException e) {
                VistaCLI.mostrarMensaje("✗ " + e.getMessage());
                break;
            } catch (Exception e) {
                VistaCLI.mostrarMensaje("✗ Error inesperado: " + e.getMessage());
                break;
            }
        }
    }

    private static void mostrarEstadisticas() {
        try {
            VistaCLI.mostrarMensaje("\n--- ESTADÍSTICAS DE JUGADORES ---");
            String nombre = VistaCLI.leerTextoConMensaje("Nombre del jugador (o presione Enter para listar todos): ");

            if (nombre.isEmpty()) {
                var jugadores = GestorJugador.listarJugadores();
                if (jugadores.isEmpty()) {
                    VistaCLI.mostrarMensaje("No hay jugadores registrados.");
                } else {
                    VistaCLI.mostrarMensaje("\nJugadores registrados:");
                    for (var jugador : jugadores) {
                        VistaCLI.mostrarMensaje("- " + jugador.getNombre());
                    }
                }
            } else {
                String stats = GestorJugador.obtenerEstadisticasFormateadas(nombre);
                VistaCLI.mostrarMensaje(stats);
            }
        } catch (Exception e) {
            VistaCLI.mostrarMensaje("✗ Error: " + e.getMessage());
        }
    }

    private static void mostrarResultadoPartida() {
        VistaCLI.mostrarTablero(juegoActual.obtenerDibujoTablero());

        try {
            if (juegoActual.esVictoria()) {
                VistaCLI.mostrarMensaje("¡Felicidades! El jugador " + jugadorActual.getNombre() + " ha ganado.");
                GestorJugador.registrarVictoria(jugadorActual.getNombre());
            } else {
                VistaCLI.mostrarMensaje("¡Boom! El jugador " + jugadorActual.getNombre() + " pisó una mina.");
                GestorJugador.registrarDerrota(jugadorActual.getNombre());
            }
        } catch (Exception e) {
            VistaCLI.mostrarMensaje("⚠ No se pudieron actualizar las estadísticas: " + e.getMessage());
        }

        juegoActual = null;
        jugadorActual = null;
    }
}