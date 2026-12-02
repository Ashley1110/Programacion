package apretonv1.DAOs;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Conecta la BDD a MySQL (Singleton). Todos los DAOs usan la misma conexión.
 *
 * @author a_d_a_h
 */
public class ConexionBDD {

    /** Dirección de la BDD en MySQL. */
    private static final String URL = "jdbc:mysql://localhost:3306/elapreton_db?"
                                    + "useSSL=false&allowPublicKeyRetrieval=true"
                                    + "&serverTimeZone=America/Mexico_City";
    /** Usuario de MySQL. */
    private static final String USUARIO = "root";
    /** Contraseña de MySQL. */
    private static final String PASSWORD = "mysql";

    /** Única conexión que se comparte en todo el programa. */
    private static Connection conexion;

    /**
     * Privado para que no se creen objetos de esta clase.
     */
    private ConexionBDD() {
    }

    /**
     * Regresa la conexión a la BDD. Si no existe o está cerrada, la abre.
     *
     * @return conexión activa a MySQL
     * @throws SQLException si no se puede conectar
     */
    public static Connection buildConnection() throws SQLException {
        if (conexion == null || conexion.isClosed()) {
            conexion = DriverManager.getConnection(URL, USUARIO, PASSWORD);
        }
        return conexion;
    }

    /**
     * Cierra la conexión si está abierta.
     */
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
