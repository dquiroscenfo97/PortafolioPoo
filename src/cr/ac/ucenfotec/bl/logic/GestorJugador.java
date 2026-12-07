package cr.ac.ucenfotec.bl.logic;

import cr.ac.ucenfotec.bl.entities.Jugador;
import cr.ac.ucenfotec.dl.daos.DaoEstadisticas;
import cr.ac.ucenfotec.dl.daos.DaoJugador;

import java.util.ArrayList;

public class GestorJugador {


    public static String registrarJugador(String nombre) throws Exception {

        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del jugador no puede estar vacío.");
        }

        Jugador existente = DaoJugador.buscarPorNombre(nombre);
        if (existente != null) {
            throw new IllegalArgumentException("Ya existe un jugador con el nombre '" + nombre + "'.");
        }

        Jugador nuevoJugador = new Jugador(nombre);
        String mensaje = DaoJugador.insertarJugador(nuevoJugador);

        int idJugador = DaoJugador.obtenerIdPorNombre(nombre);
        if (idJugador != -1) {
            DaoEstadisticas.crearEstadisticasIniciales(idJugador);
        }

        return mensaje;
    }


    public static ArrayList<Jugador> listarJugadores() throws Exception {
        return DaoJugador.obtenerTodos();
    }

    public static Jugador buscarJugador(String nombre) throws Exception {
        return DaoJugador.buscarPorNombre(nombre);
    }


    public static String obtenerEstadisticasFormateadas(String nombreJugador) throws Exception {
        int idJugador = DaoJugador.obtenerIdPorNombre(nombreJugador);
        if (idJugador == -1) {
            throw new IllegalArgumentException("No se encontró el jugador '" + nombreJugador + "'.");
        }

        int[] stats = DaoEstadisticas.obtenerEstadisticas(idJugador);

        StringBuilder sb = new StringBuilder();
        sb.append("\n========================================\n");
        sb.append("   ESTADÍSTICAS DE ").append(nombreJugador.toUpperCase()).append("\n");
        sb.append("========================================\n");
        sb.append("Partidas jugadas: ").append(stats[0]).append("\n");
        sb.append("Partidas ganadas: ").append(stats[1]).append("\n");
        sb.append("Partidas perdidas: ").append(stats[2]).append("\n");

        if (stats[0] > 0) {
            double porcentaje = (stats[1] * 100.0) / stats[0];
            sb.append("Porcentaje de victoria: ").append(String.format("%.2f", porcentaje)).append("%\n");
        }

        sb.append("========================================\n");

        return sb.toString();
    }


    public static void registrarVictoria(String nombreJugador) throws Exception {
        int idJugador = DaoJugador.obtenerIdPorNombre(nombreJugador);
        if (idJugador != -1) {
            DaoEstadisticas.incrementarPartidasJugadas(idJugador);
            DaoEstadisticas.incrementarPartidasGanadas(idJugador);
        }
    }

    public static void registrarDerrota(String nombreJugador) throws Exception {
        int idJugador = DaoJugador.obtenerIdPorNombre(nombreJugador);
        if (idJugador != -1) {
            DaoEstadisticas.incrementarPartidasJugadas(idJugador);
            DaoEstadisticas.incrementarPartidasPerdidas(idJugador);
        }
    }


    public static String eliminarJugador(String nombre) throws Exception {
        int idJugador = DaoJugador.obtenerIdPorNombre(nombre);
        if (idJugador == -1) {
            throw new IllegalArgumentException("No se encontró el jugador '" + nombre + "'.");
        }
        return DaoJugador.eliminarJugador(idJugador);
    }
}