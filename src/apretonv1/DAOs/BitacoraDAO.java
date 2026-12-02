
package apretonv1.DAOs;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import apretonv1.Clases.BitacoraEliminacion;
/**
 * Guardar y consultar bitácora de productos eliminados.
 * @author a_d_a_h
 */
public class BitacoraDAO {
    
    /**
     * Guarda en la bitácora un producto eliminado.
     *
     * @param b registro con el producto, usuario, motivo y fecha
     * @return true si se guardó, false si hubo error
     */
    public boolean registrar(BitacoraEliminacion b) {
        String query = "INSERT INTO bitacora "
                     + "(id_producto, id_usuario, nombre_producto, "
                     + "motivoEliminacion, fecha_eliminacion)"
                     + "VALUES (?, ?, ?, ?, ?)";
        
        try {
            Connection con = ConexionBDD.buildConnection();
        
        try (PreparedStatement ps = con.prepareStatement(query)) {
            
            ps.setInt(1, b.getIdProducto());
            ps.setInt(2, b.getIdUsuario());
            ps.setString(3, b.getNombreProducto());
            ps.setString(4, b.getMotivoEliminacion());
            ps.setDate(5, Date.valueOf(b.getFechaEliminacion()));
            return ps.executeUpdate() > 0;
        }
        } catch (SQLException e) {
            System.err.println("Error al registrar en bitácora: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Trae todos los registros de la bitácora, del más reciente al más viejo.
     *
     * @return lista de eliminaciones (vacía si no hay o si hubo error)
     */
    public ArrayList<BitacoraEliminacion> listarBitacora() {
        ArrayList<BitacoraEliminacion> lista = new ArrayList<>();
        String query = "SELECT id_bitacora, id_producto, id_usuario, "
                     + "nombre_producto, motivoEliminacion, fecha_eliminacion "
                     + "FROM bitacora_eliminacion ORDER BY "
                     + "fecha_eliminacion DESC";
        
        try {
            Connection con = ConexionBDD.buildConnection();
        
        try (PreparedStatement ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery()) {
            
            while (rs.next()) {
                lista.add(new BitacoraEliminacion(
                        rs.getInt("id_bitacora"),rs.getInt("id_producto"),
                        rs.getInt("id_usuario"),
                        rs.getString("nombre_producto"),
                        rs.getString("motivoEliminacion"),
                        rs.getDate("fecha_eliminacion").toLocalDate()));
            }
        }
        } catch (SQLException e) {
            System.err.println("Error al listar bitácora: " + e.getMessage());
        }
        return lista;
    }
}
