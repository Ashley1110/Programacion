
package apretonv1.DAOs;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import apretonv1.Clases.DetalleVenta;
import apretonv1.Clases.Venta;

/**
 * Registro de ventas
 * @author a_d_a_h
 */
public class VentaDAO {
    
    
}
    
    public boolean registrarVenta(Venta venta) {
        if (venta.getDetalles().isEmpty()) {
            return false;
        }

        String descontarStock = "UPDATE producto SET Stock_actual = Stock_actual - ? "
                              + "WHERE id_producto = ? AND Stock_actual >= ?";
        String insertVenta = "INSERT INTO venta (total_venta, utilidades, id_usuario) "
                           + "VALUES (?, ?, ?)";
        String insertDetalle = "INSERT INTO detalle_venta "
                             + "(id_venta, id_producto, cantidad, precio) "
                             + "VALUES (?, ?, ?, ?)";
    
}
