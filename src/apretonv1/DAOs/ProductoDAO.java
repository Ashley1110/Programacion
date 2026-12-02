
package apretonv1.DAOs;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import apretonv1.Clases.CategoriaV1;
import apretonv1.Clases.MarcaV1;
import apretonv1.Clases.ProductoV1;
/**
 * CRUD de productos en la BDD (listar, insertar, actualizar, eliminar y stock).
 * @author a_d_a_h
 */
public class ProductoDAO {
    /**
     * Trae todos los productos con su categoría y marca.
     *
     * @return lista de productos (vacía si hubo error)
     */
    public ArrayList<ProductoV1> listaProductos() {
        ArrayList<ProductoV1> lista = new ArrayList<>();
        String query = "SELECT p.id_producto, p.nombre, p.Foto, p.descripcion,"
                     + "p.precio_compra, p.precio_venta, p.Stock_minimo,"
                     + "p.Stock_actual, c.id_categoria, c.nombre AS categoria,"
                     + "m.id_marca, m.nombre AS marca FROM producto p "
                     + "JOIN categoria c ON p.id_categoria = c.id_categoria "
                     + "JOIN marca m ON p.id_marca = m.id_marca";
        
        try {
            Connection con = ConexionBDD.buildConnection();
        
        try (PreparedStatement ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery()) {
            
            while (rs.next()) {
                CategoriaV1 categoria = new CategoriaV1(
                rs.getInt("id_categoria"),
                rs.getString("categoria"));
                
                MarcaV1 marca = new MarcaV1(
                rs.getInt("id_marca"),
                rs.getString("marca"));
                
                ProductoV1 p = new ProductoV1(
                rs.getInt("id_producto"), rs.getString("nombre"),
                rs.getString("Foto"), rs.getInt("Stock_actual"),
                rs.getInt("Stock_minimo"), rs.getString("descripcion"),
                rs.getDouble("precio_venta"), rs.getDouble("precio_compra"),
                categoria, marca);
            lista.add(p);
            }
        }    
        
    } catch (SQLException e) {
            System.err.println("Error al cargar productos: " + e.getMessage());
        }
        return lista;
    }
    
    /**
     * Inserta un producto nuevo. Si sale bien, le pone al objeto el ID que
     * generó la BDD.
     *
     * @param p producto a insertar
     * @return true si se insertó, false si no
     */
    public boolean insertar (ProductoV1 p) {
        String query = "INSERT INTO producto (nombre, Foto, Stock_actual,"
                 + "Stock_minimo, descripcion, precio_venta, precio_compra, "
                 + "id_categoria, id_marca) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        
        try {
            Connection con = ConexionBDD.buildConnection();
        
        try (PreparedStatement ps = con.prepareStatement(query,
                                    Statement.RETURN_GENERATED_KEYS)) {
            
            ps.setString(1, p.getNombre());
            ps.setString(2, p.getFoto());
            ps.setInt(3, p.getStock_actual());
            ps.setInt(4, p.getStock_minimo());
            ps.setString(5, p.getDescripcion());
            ps.setDouble(6, p.getPrecio_venta());
            ps.setDouble(7, p.getPrecio_compra());
            ps.setInt(8, p.getCategoria().getIdCategoria());
            ps.setInt(9, p.getMarca().getIdMarca());
            
            if (ps.executeUpdate() == 0) {
                return false;
            }
            //El ID asignado por la BDD se le agrega al producto para el ABB
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    p.setId_producto(rs.getInt(1));
                    return true;
                }
            }
            return false;
        }
        
        } catch (SQLException e) {
            System.err.println("Error al insertar productos: " + e.getMessage());
        }
        return false;
    }
    
    /**
     * Actualiza todos los datos de un producto según su ID.
     *
     * @param p producto con los datos nuevos
     * @return true si se actualizó, false si no
     */
    public boolean actualizar (ProductoV1 p) {
        String query = "UPDATE producto SET nombre = ?, Foto = ?, "
                 + "Stock_actual = ?, Stock_minimo = ?, descripcion = ?,"
                 + "precio_venta = ?, precio_compra = ?, id_categoria = ?,"
                 + "id_marca = ? WHERE id_producto = ?";
        
        try {
            Connection con = ConexionBDD.buildConnection();
        
        try (PreparedStatement ps = con.prepareStatement(query)) {
            
            ps.setString(1, p.getNombre());
            ps.setString(2, p.getFoto());
            ps.setInt(3, p.getStock_actual());
            ps.setInt(4, p.getStock_minimo());
            ps.setString(5, p.getDescripcion());
            ps.setDouble(6, p.getPrecio_venta());
            ps.setDouble(7, p.getPrecio_compra());
            ps.setInt(8, p.getCategoria().getIdCategoria());
            ps.setInt(9, p.getMarca().getIdMarca());
            ps.setInt(10, p.getId_producto());
            return ps.executeUpdate() > 0;
        }
        } catch (SQLException e) {
            System.err.println("Error al actualizar productos: " + e.getMessage());
        }
        return false;
    }
    
    /**
     * Elimina un producto por su ID.
     *
     * @param id_producto ID del producto a eliminar
     * @return true si se eliminó, false si no existía o hubo error
     */
    public boolean eliminar (int id_producto) {
        String query = "DELETE FROM producto WHERE id_producto = ?";
         
        try {
            Connection con = ConexionBDD.buildConnection();
        
        try (PreparedStatement ps = con.prepareStatement(query)) {
            
            ps.setInt(1, id_producto);
            return ps.executeUpdate() > 0;
        }
        } catch (SQLException e) {
             System.err.println("Error al eliminar productos: " + e.getMessage());
             return false;
         }
    }
    
    /**
     * Suma (o resta si es negativo) piezas al stock. No deja que el stock
     * quede abajo de 0.
     *
     * @param id_producto ID del producto
     * @param cantidad piezas a sumar (negativo para restar)
     * @return true si se actualizó, false si no alcanzaba el stock o hubo error
     */
    public boolean actualizarStock(int id_producto, int cantidad) {
        String query = "UPDATE producto SET Stock_actual = Stock_actual + ? "
                + "WHERE id_producto = ? AND Stock_actual + ? >= 0";
        
        try {
            Connection con = ConexionBDD.buildConnection();
        
        try (PreparedStatement ps = con.prepareStatement(query)) {
            
            ps.setInt(1, cantidad);
            ps.setInt(2, id_producto);
            ps.setInt(3, cantidad);
            return ps.executeUpdate() > 0;
        }
        } catch (SQLException e) {
            System.err.println("Error al actualizar stock: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Revisa si ya existe un producto con ese ID, para avisar si se repite.
     *
     * @param id_producto ID a buscar
     * @return true si ya existe, false si no
     */
    public boolean existeID(int id_producto) {
        String query = "SELECT 1 FROM producto WHERE id_producto = ?";
        
        try {
            Connection con = ConexionBDD.buildConnection();
        
        try (PreparedStatement ps = con.prepareStatement(query)) {
            
            ps.setInt(1, id_producto);
            
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
        } catch (SQLException e) {
            System.err.println("Error al verificar clave: " + e.getMessage());
            return false;
        }
    }
}

    
