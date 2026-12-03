
package apretonv1.DAOs;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import apretonv1.Clases.DetalleVenta;
import apretonv1.Clases.Venta;

/**
 * Registro de ventas en la BDD. Guarda la venta, sus detalles y descuenta
 * el stock en una sola transacción.
 * @author a_d_a_h
 */
public class VentaDAO {
    
    /** Resta stock solo si alcanza. */
    private static final String DESCONTAR_STOCK
            = "UPDATE producto SET Stock_actual = Stock_actual - ? "
            + "WHERE id_producto = ? AND Stock_actual >= ?";
    
  /** Inserta la venta. */
    private static final String INSERTAR_VENTA
            = "INSERT INTO venta (id_usuario, precio, cantidad, total_Venta, "
            + "utilidades) VALUES (?, ?, ?, ?, ?)";
    
    /** Inserta un detalle de la venta. */
    private static final String INSERTAR_DETALLE
            = "INSERT INTO detalle_venta (id_venta, id_producto, "
            + "nombre_producto, Cantidad, Precio) VALUES (?, ?, ?, ?, ?)";
    
    /**
     * Registra la venta y descuenta el stock. Si un producto no tiene stock
     * suficiente o algo falla, se deshace todo (rollback). Si sale bien,
     * también actualiza el ID de la venta y el stock de los objetos en memoria.
     *
     * @param venta venta con sus detalles
     * @return true si se guardó, false si estaba vacía, faltó stock o hubo error
     */
    public boolean registrarVenta(Venta venta) {
        if (venta == null || venta.getDetalles().isEmpty()) {
            return false;
        }
        
        Connection con = null;
        try {
            con = ConexionBDD.buildConnection();
            con.setAutoCommit(false);
           
       try (PreparedStatement ps = con.prepareStatement(DESCONTAR_STOCK)) {
           for (DetalleVenta d : venta.getDetalles()) {
               ps.setInt(1, d.getCantidad());
               ps.setInt(2, d.getProducto().getId_producto());
               ps.setInt(3, d.getCantidad());
               
               if(ps.executeUpdate() == 0) {
                   con.rollback();
                   System.err.println("Stock de producto insuficiente: "
                                      + d.getProducto().getNombre());
                   return false;
               }
           }
        }
        
       //Crear venta y recuperar el nuevo ID de la BDD
        int idVenta;
        int totalPiezas = 0;
        for (DetalleVenta d : venta.getDetalles()) {
            totalPiezas += d.getCantidad();
        }
            try (PreparedStatement ps = con.prepareStatement(INSERTAR_VENTA,
                                        Statement.RETURN_GENERATED_KEYS)) {
                
                ps.setInt(1, venta.getUsuario().getIdUsuario());
                ps.setString(2, String.valueOf(venta.calcularTotal()));
                ps.setString(3, String.valueOf(totalPiezas));
                ps.setDouble(4, venta.calcularTotal());
                ps.setDouble(5, venta.calcularUtilidades());
                ps.executeUpdate();
 
                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (!rs.next()) {
                        con.rollback();
                        return false;
                    }
                    idVenta = rs.getInt(1);
           }
       }
       
       //Detalles de venta
       try (PreparedStatement ps = con.prepareStatement(INSERTAR_DETALLE)) {
           for (DetalleVenta d : venta.getDetalles()) {
               ps.setInt(1, idVenta);
               ps.setInt(2, d.getProducto().getId_producto());
               ps.setString(3, d.getProducto().getNombre());
               ps.setInt(4, d.getCantidad());
               ps.setDouble(5, d.getPrecio());
               ps.addBatch();
           }
           ps.executeBatch();
       }
       
       con.commit();
       
       // Sincroniza lista con ABB
       venta.setIdVenta(idVenta);
       for (DetalleVenta d: venta.getDetalles()) {
           d.getProducto().setStock_actual(d.getProducto().getStock_actual() -
                                           d.getCantidad());
       }
       return true;
       
        } catch (SQLException e) {
            System.err.println("Error al registrar la venta: " + e.getMessage());
            if (con != null) {
                try{
                    con.rollback();
                } catch (SQLException ex) {
                    System.err.println("Error al dehacer la venta "
                                        + ex.getMessage());
                }
            }
            return false;
            
        } finally {
            if (con != null) {
                try {
                    con.setAutoCommit(true);
                } catch (SQLException ex) {
                    System.err.println("Error al restaurar autocommit: " 
                                        + ex.getMessage());
                }
            }
        }
    }
        
       
       
    
}
