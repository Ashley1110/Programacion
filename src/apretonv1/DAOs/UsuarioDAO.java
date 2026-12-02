
package apretonv1.DAOs;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import apretonv1.Clases.Usuario;

/**
 * Acceso a Usuario para iniciar sesión.
 * @author a_d_a_h
 */
public class UsuarioDAO {
    
    /**
     * Revisa usuario y contraseña para iniciar sesión.
     *
     * @param nombreUsuario nombre de usuario escrito
     * @param contrasena contraseña escrita
     * @return el usuario (sin contraseña) si los datos son correctos, o null
     *         si no existe o la contraseña no coincide
     * @throws SQLException si falla la consulta
     */
    public Usuario autenticar(String nombreUsuario, String contrasena)
            throws SQLException {
    
    String query = "SELECT id_usuario, nombre_usuario, contrasena "
                 + "FROM usuario WHERE nombre_usuario = ?";
    
    Connection con = ConexionBDD.buildConnection();
    
    try (PreparedStatement ps = con.prepareStatement(query)) {
        ps.setString(1, nombreUsuario);
        
        // Usuario no existe
        try (ResultSet rs = ps.executeQuery()) {
            if (!rs.next()) {
                return null;
            }
            // Contraseña no coincide
            if (!rs.getString("contrasena").equals(contrasena)) {
                return null;
            }
            return new Usuario(rs.getInt("id_Usuario"),
                               rs.getString("nombre_usuario"), null);
        }
    }
 }
    
}
