
package apretonv1.DAOs;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import apretonv1.Clases.CategoriaV1;
import apretonv1.Clases.MarcaV1;

/**
 * Consulta los catálogos de categorías y marcas en la BDD.
 * Se usan para llenar los combos al registrar o editar un producto.
 *
 * @author a_d_a_h
 */
public class CatalogoDAO {
    
    /**
     * Trae las categorías ordenadas por nombre, para llenar el formulario de
     * registro o edición de producto.
     *
     * @return lista de categorías (vacía si hubo error)
     */
    public ArrayList<CategoriaV1> listarCategorias() {
        ArrayList<CategoriaV1> lista = new ArrayList<>();
        String query = "SELECT id_categoria, "
                     + "nombre FROM categoria ORDER BY nombre";
        
        try {
            Connection con = ConexionBDD.buildConnection();
            try (PreparedStatement ps = con.prepareStatement(query);
                 ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(new CategoriaV1(rs.getInt("id_categoria"),
                                              rs.getString("nombre")));
                }
            }
        } catch (SQLException e) {
            System.err.println("Error al cargar la lista de categorias "
                                + e.getErrorCode());
        }
        return lista;
    }
    
    /**
     * Trae las marcas ordenadas por nombre.
     *
     * @return lista de marcas (vacía si hubo error)
     */
    public ArrayList<MarcaV1> listarMarcas() {
        ArrayList<MarcaV1> lista = new ArrayList<>();
        String query = "SELECT id_marca, nombre FROM marca ORDER BY nombre";

        try {
            Connection con = ConexionBDD.buildConnection();
            try (PreparedStatement ps = con.prepareStatement(query);
                 ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(new MarcaV1(rs.getInt("id_marca"),
                                          rs.getString("nombre")));
                }
            }
        } catch (SQLException e) {
            System.err.println("Error al listar marcas: " + e.getMessage());
        }
        return lista;
    }
}
