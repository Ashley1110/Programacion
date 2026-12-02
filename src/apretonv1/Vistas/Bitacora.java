/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package apretonv1.Vistas;

import apretonv1.Clases.BitacoraEliminacion;
import apretonv1.DAOs.BitacoraDAO;
import apretonv1.DAOs.ConexionBDD;
import java.awt.BorderLayout;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableModel;

/**
 * Consulta de la bitacora de productos eliminados (solo lectura)
 * @author hilce
 */
public class Bitacora extends JFrame{
      private static final String[] COLUMNAS = {"Clave", "Producto",
        "Motivo de eliminación", "Fecha", "Usuario"};
      private static final DateTimeFormatter FORMATO
            = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
          private final Map<Integer, String> nombres = new HashMap<>();
      
      /** Construye la ventana y carga los registros. */
    public Bitacora() {
        super("Bitácora de Productos Eliminados");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        DefaultTableModel modelo = new DefaultTableModel(COLUMNAS, 0) {
            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };
        for (BitacoraEliminacion b : new BitacoraDAO().listarBitacora()) {
            modelo.addRow(new Object[]{
                String.format("%09d", b.getIdProducto()), b.getNombreProducto(),
                b.getMotivoEliminacion(),
                b.getFechaEliminacion().format(FORMATO),
                nombreDeUsuario(b.getIdUsuario())});
        }

        // Encabezado: título centrado y botón Regresar a la derecha
        JLabel lblTitulo = new JLabel("Bitácora de Productos Eliminados",
                SwingConstants.CENTER);
        JButton btnRegresar = new JButton("Regresar");
        btnRegresar.addActionListener(e -> dispose());
        JPanel encabezado = new JPanel(new BorderLayout());
        encabezado.setBorder(BorderFactory.createEmptyBorder(8, 10, 4, 10));
        encabezado.add(lblTitulo, BorderLayout.CENTER);
        encabezado.add(btnRegresar, BorderLayout.EAST);

        add(encabezado, BorderLayout.NORTH);
        add(new JScrollPane(new JTable(modelo)), BorderLayout.CENTER);
        setSize(850, 450);
        setLocationRelativeTo(null);
    }
    
    /**
     * Busca el nombre del usuario por su id (guarda los ya consultados para
     * no repetir la consulta).
     *
     * @param idUsuario id del usuario que eliminó el producto
     * @return el nombre, o "(desconocido)" si no existe
     */
    private String nombreDeUsuario(int idUsuario) {
        return nombres.computeIfAbsent(idUsuario, id -> {
            String query = "SELECT nombre_usuario FROM usuario "
                    + "WHERE id_usuario = ?";
            try (PreparedStatement ps = ConexionBDD.buildConnection()
                    .prepareStatement(query)) {
                ps.setInt(1, id);
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        return rs.getString("nombre_usuario");
                    }
                }
            } catch (SQLException e) {
                System.err.println("Error al buscar usuario: " + e.getMessage());
            }
            return "(desconocido)";
        });
    }
}
