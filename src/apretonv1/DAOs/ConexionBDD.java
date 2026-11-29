package apretonv1.DAOs;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Conecta la BDD a MySQL (Singleton)
 *
 * @author a_d_a_h
 */
public class ConexionBDD {

    private static final String URL = "jdbc:mysql://localhost:3306/elapreton_db?"
                                    + "useSSL=false&allowPublicKeyRetrieval=true"
                                    + "&serverTimeZone=America/Mexico_City";
    private static final String USUARIO = "root";
    private static final String PASSWORD = "mysql";

    private static Connection conexion;

    private ConexionBDD() {
    }

    public static Connection buildConnection() throws SQLException {
        if (conexion == null || conexion.isClosed()) {
            conexion = DriverManager.getConnection(URL, USUARIO, PASSWORD);
        }
        return conexion;
    }

    public static void cerrar() {
        try {
            if (conexion != null && !conexion.isClosed()) {
                conexion.close();
            }
        } catch (SQLException e) {
            System.err.println("Error al cerrar la conexion: " + e.getMessage());
        }
    }
}
