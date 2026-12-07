package cr.ac.ucenfotec.dl.daos;

import cr.ac.ucenfotec.bl.entities.Jugador;
import cr.ac.ucenfotec.dl.Connector;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class DaoJugador {
    private static String statement;
    private static String query;
    private static ResultSet resultado;



    public static String insertarJugador(Jugador jugador) throws SQLException, Exception {
        statement = "INSERT INTO jugadores (nombre) VALUES ('" + jugador.getNombre() + "');";
        Connector.getConnection().ejecutarStatement(statement);
        return "Jugador '" + jugador.getNombre() + "' registrado correctamente.";
    }


    public static Jugador buscarPorNombre(String nombre) throws SQLException, Exception {
        query = "SELECT * FROM jugadores WHERE nombre = '" + nombre + "';";
        resultado = Connector.getConnection().ejecutarQuery(query);

        if (resultado.next()) {
            return new Jugador(resultado.getString("nombre"));
        }
        return null;
    }

    public static ArrayList<Jugador> obtenerTodos() throws SQLException, Exception {
        query = "SELECT * FROM jugadores ORDER BY nombre;";
        resultado = Connector.getConnection().ejecutarQuery(query);
        ArrayList<Jugador> lista = new ArrayList<>();

        if (!resultado.next()) {
            return lista;
        }

        do {
            lista.add(new Jugador(resultado.getString("nombre")));
        } while (resultado.next());

        return lista;
    }

    public static int obtenerIdPorNombre(String nombre) throws SQLException, Exception {
        query = "SELECT ID FROM jugadores WHERE nombre = '" + nombre + "';";
        resultado = Connector.getConnection().ejecutarQuery(query);

        if (resultado.next()) {
            return resultado.getInt("ID");
        }
        return -1;
    }



    public static String modificarNombre(int id, String nuevoNombre) throws SQLException, Exception {
        statement = "UPDATE jugadores SET nombre = '" + nuevoNombre + "' WHERE ID = " + id + ";";
        Connector.getConnection().ejecutarStatement(statement);
        return "Nombre del jugador actualizado correctamente.";
    }


    public static String eliminarJugador(int id) throws SQLException, Exception {
        statement = "DELETE FROM estadisticas WHERE idJugador = " + id + ";";
        Connector.getConnection().ejecutarStatement(statement);

        statement = "DELETE FROM jugadores WHERE ID = " + id + ";";
        Connector.getConnection().ejecutarStatement(statement);

        return "Jugador eliminado correctamente.";
    }
}