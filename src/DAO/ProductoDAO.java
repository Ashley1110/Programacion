
package DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import apretonv1.Clases.CategoriaV1;
import apretonv1.Clases.MarcaV1;
import apretonv1.Clases.ProductoV1;
/**
 * CRUD para la BDD
 * @author a_d_a_h
 */
public class ProductoDAO {
    //Lama a los prodcutos con sus atributos
    public ArrayList<ProductoV1> listaProductos() {
        ArrayList<ProductoV1> lista = new ArrayList<>();
        String query = "SELECT p.idproducto, p.nombre, p.Foto, p.descripcion,"
                     + "p.precio_compra, p.precio_venta, p.Stock_minimo,"
                     + "p.Stock_actual, c.id_categoria, c.nombre AS categoria,"
                     + "m.id_marca, m.nombre AS marca FROM producto p "
                     + "JOIN categoria c ON p.id_categoria = c.id_categoria "
                     + "JOIN marca m ON p.id_marca = m.id_marca";
        
        try (Connection con = ConexionBD.getConexion();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()) {
            
            while (rs.next()) {
                CategoriaV1 categoria = new CategoriaV1 (rs.getInt("id_categoria"),
                rs.getString("categoria"));
                MarcaV1 marca = new MarcaV1(rs.getInt("id_marca"),
                rs.getString("marca"));
                ProductoV1 p = new ProductoV1(
                rs.getInt("id_producto"), rs.getString("nombre"),
                rs.getString("Foto"), rs.getInt("Stock_actual"),
                rs.getInt("Stock_minimo"), rs.getString("descripcion"),
                rs.getDouble("precio_venta"), rs.getDouble("precio_compra"),
                categoria, marca);
            lista.add(p);
            }
        } catch (SQLException e) {
            System.out.println("Error al cargar productos: " + e.getMessage());
        }
        return lista;
    }
    
}
