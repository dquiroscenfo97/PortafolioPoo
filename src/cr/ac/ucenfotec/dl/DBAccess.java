package cr.ac.ucenfotec.dl;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class DBAccess {
    private final Connection connection;
    private Statement statement = null;
    private PreparedStatement preparedStatement = null;

    public DBAccess(String direccion, String usuario, String contrasenia)
            throws ClassNotFoundException, SQLException {
        Class.forName("com.mysql.cj.jdbc.Driver");
        connection = DriverManager.getConnection(direccion, usuario, contrasenia);
    }

    public void ejecutarStatement(String pStatement) throws SQLException {
        statement = connection.createStatement();
        statement.executeUpdate(pStatement);
    }

    public void ejecutarStatement(String pStatement, Object... pValores) throws SQLException {
        preparedStatement = connection.prepareStatement(pStatement);
        for (int i = 0; i < pValores.length; i++) {
            if (pValores[i] instanceof Double) {
                preparedStatement.setDouble(i + 1, (Double) pValores[i]);
            } else if (pValores[i] instanceof Integer) {
                preparedStatement.setInt(i + 1, (Integer) pValores[i]);
            } else if (pValores[i] instanceof String) {
                preparedStatement.setString(i + 1, (String) pValores[i]);
            }
        }
        preparedStatement.executeUpdate();
    }

    public ResultSet ejecutarQuery(String pQuery) throws SQLException {
        ResultSet resultado;
        statement = connection.createStatement();
        resultado = statement.executeQuery(pQuery);
        return resultado;
    }
}