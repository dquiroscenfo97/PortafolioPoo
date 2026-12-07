package cr.ac.ucenfotec;

import cr.ac.ucenfotec.bl.entities.Jugador;
import cr.ac.ucenfotec.bl.logic.GestorJugador;
import cr.ac.ucenfotec.dl.Connector;
import cr.ac.ucenfotec.dl.DBAccess;

import java.util.ArrayList;

public class PruebaPersistencia {

    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("   PRUEBA DE CONEXIÓN Y PERSISTENCIA    ");
        System.out.println("========================================\n");

        try {
            // 1. PROBAR CONEXIÓN
            System.out.println("1. Intentando conectar a la base de datos...");
            DBAccess conexion = Connector.getConnection();
            if (conexion != null) {
                System.out.println("   ✓ Conexión establecida exitosamente.\n");
            } else {
                System.out.println("   ✗ Error: No se pudo establecer la conexión.\n");
                return;
            }

            // 2. PROBAR REGISTRO DE JUGADOR (CREATE)
            System.out.println("2. Intentando registrar un jugador de prueba...");
            String nombrePrueba = "JugadorPrueba_" + System.currentTimeMillis(); // Nombre único para evitar duplicados
            try {
                String mensajeRegistro = GestorJugador.registrarJugador(nombrePrueba);
                System.out.println("   ✓ " + mensajeRegistro);
            } catch (IllegalArgumentException e) {
                System.out.println("   ⚠ El jugador ya existía (esto es normal si corriste la prueba antes): " + e.getMessage());
            }

            // 3. PROBAR LECTURA DE JUGADORES (READ)
            System.out.println("\n3. Intentando listar todos los jugadores registrados...");
            ArrayList<Jugador> jugadores = GestorJugador.listarJugadores();

            if (jugadores.isEmpty()) {
                System.out.println("   ⚠ No hay jugadores registrados en la base de datos.");
            } else {
                System.out.println("   ✓ Jugadores encontrados: " + jugadores.size());
                for (Jugador j : jugadores) {
                    System.out.println("     - " + j.getNombre());
                }
            }

            // 4. PROBAR LECTURA DE ESTADÍSTICAS (READ)
            System.out.println("\n4. Intentando obtener estadísticas del jugador de prueba...");
            try {
                String stats = GestorJugador.obtenerEstadisticasFormateadas(nombrePrueba);
                System.out.println(stats);
            } catch (IllegalArgumentException e) {
                System.out.println("   ✗ Error al obtener estadísticas: " + e.getMessage());
            }

            System.out.println("========================================");
            System.out.println("   ¡PRUEBA FINALIZADA CON ÉXITO!      ");
            System.out.println("========================================");

        } catch (Exception e) {
            System.out.println("\n========================================");
            System.out.println("   ✗ ERROR CRÍTICO EN LA PRUEBA:        ");
            System.out.println("   " + e.getMessage());
            System.out.println("========================================");
            e.printStackTrace(); // Aquí sí imprimimos el stack trace porque es una prueba de desarrollo
        }
    }
}
