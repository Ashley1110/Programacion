/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package apretonv1.Vistas;

import apretonv1.Clases.ProductoV1;
import apretonv1.Clases.Usuario;
import apretonv1.Clases.Venta;
import apretonv1.DAOs.VentaDAO;
import java.awt.GraphicsConfiguration;
import java.awt.HeadlessException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JSpinner;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SpinnerNumberModel;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author hilce
 */
public class Ventas extends JFrame{
    private static final String[] columProductos
            = {"Clave", "Nombre", "Existencia", "Precio"};
    private static final String[] columCarrito
            = {"Clave", "Nombre", "Cantidad", "Precio", "Subtotal"};
    
    private final Usuario usuario = null;
    private final VentaDAO ventaDAO = new VentaDAO();
    private final DefaultTableModel modeloProductos = crearModelo(columProductos);
    private final DefaultTableModel modeloCarrito = crearModelo(columCarrito);
    private final JTable tablaProductos = new JTable(modeloProductos);
    private final JTable tablaCarrito = new JTable(modeloCarrito);
    private final JTextField txtBusqueda = new JTextField(18);
    private final JSpinner spnCantidad
            = new JSpinner(new SpinnerNumberModel(1, 1, 9999, 1));
    private final JLabel lblTotal = new JLabel("Total: $0.00");    
    private List<ProductoV1> mostrados = new ArrayList<>();
    private Venta venta;

    public Ventas() {
    }

    
    
    private DefaultTableModel crearModelo(String[] columProductos) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
}
