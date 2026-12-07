package cr.ac.ucenfotec.dl.daos;

import cr.ac.ucenfotec.dl.Connector;

import java.sql.ResultSet;
import java.sql.SQLException;

public class DaoEstadisticas {
    private static String statement;
    private static String query;
    private static ResultSet resultado;


    public static String crearEstadisticasIniciales(int idJugador) throws SQLException, Exception {
        statement = "INSERT INTO estadisticas (idJugador, partidasJugadas, partidasGanadas, partidasPerdidas) " +
                "VALUES (" + idJugador + ", 0, 0, 0);";
        Connector.getConnection().ejecutarStatement(statement);
        return "Estadísticas iniciales creadas para el jugador.";
    }


    public static int[] obtenerEstadisticas(int idJugador) throws SQLException, Exception {
        query = "SELECT partidasJugadas, partidasGanadas, partidasPerdidas FROM estadisticas WHERE idJugador = " + idJugador + ";";
        resultado = Connector.getConnection().ejecutarQuery(query);

        if (resultado.next()) {
            return new int[] {
                    resultado.getInt("partidasJugadas"),
                    resultado.getInt("partidasGanadas"),
                    resultado.getInt("partidasPerdidas")
            };
        }
        return new int[] {0, 0, 0};
    }


    public static String incrementarPartidasJugadas(int idJugador) throws SQLException, Exception {
        statement = "UPDATE estadisticas SET partidasJugadas = partidasJugadas + 1 WHERE idJugador = " + idJugador + ";";
        Connector.getConnection().ejecutarStatement(statement);
        return "Partidas jugadas actualizada.";
    }

    public static String incrementarPartidasGanadas(int idJugador) throws SQLException, Exception {
        statement = "UPDATE estadisticas SET partidasGanadas = partidasGanadas + 1 WHERE idJugador = " + idJugador + ";";
        Connector.getConnection().ejecutarStatement(statement);
        return "Partidas ganadas actualizada.";
    }

    public static String incrementarPartidasPerdidas(int idJugador) throws SQLException, Exception {
        statement = "UPDATE estadisticas SET partidasPerdidas = partidasPerdidas + 1 WHERE idJugador = " + idJugador + ";";
        Connector.getConnection().ejecutarStatement(statement);
        return "Partidas perdidas actualizada.";
    }

    public static String eliminarEstadisticas(int idJugador) throws SQLException, Exception {
        statement = "DELETE FROM estadisticas WHERE idJugador = " + idJugador + ";";
        Connector.getConnection().ejecutarStatement(statement);
        return "Estadísticas eliminadas.";
    }
}
