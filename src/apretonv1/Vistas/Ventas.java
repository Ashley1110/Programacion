/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package apretonv1.Vistas;

import apretonv1.Clases.DetalleVenta;
import apretonv1.Clases.ProductoV1;
import apretonv1.Clases.Usuario;
import apretonv1.Clases.Venta;
import apretonv1.DAOs.ProductoDAO;
import apretonv1.DAOs.VentaDAO;
import apretonv1.Estructuras.ABB;
import java.awt.BorderLayout;
import java.awt.Component;
import java.util.ArrayList;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.SpinnerNumberModel;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableModel;


/**
 *
 * @author hilce
 */
public class Ventas extends JFrame{
    private static final String[] COL_PRODUCTOS
            = {"Clave", "Nombre", "Existencia", "Precio"};
    private static final String[] COL_CARRITO
            = {"Clave", "Nombre", "Cantidad", "Precio", "Subtotal"};

    private final Usuario usuario;
    private final ProductoDAO productoDAO = new ProductoDAO();
    private final VentaDAO ventaDAO = new VentaDAO();
    private final ABB<ProductoV1> arbol = new ABB<>();
    private final DefaultTableModel modeloProductos = crearModelo(COL_PRODUCTOS);
    private final DefaultTableModel modeloCarrito = crearModelo(COL_CARRITO);
    private final JTable tablaProductos = new JTable(modeloProductos);
    private final JTable tablaCarrito = new JTable(modeloCarrito);
    private final JTextField txtBusqueda = new JTextField(18);
    private final JSpinner spnCantidad
            = new JSpinner(new SpinnerNumberModel(1, 1, 9999, 1));
    private final JLabel lblTotal = new JLabel("Total: $0.00");
    private List<ProductoV1> mostrados = new ArrayList<>();
    private Venta venta;
    
    /** @param usuario usuario que realiza la venta */
    public Ventas(Usuario usuario) {
        super("Ferretería - Ventas");
        this.usuario = usuario;
        this.venta = new Venta(usuario);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        tablaProductos.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tablaCarrito.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tablaProductos.getSelectionModel().addListSelectionListener(e -> {
        });
        
        JPanel productos = new JPanel(new BorderLayout());
        productos.setBorder(BorderFactory.createTitledBorder("Buscar productos"));
        productos.add(crearPanelBusqueda(), BorderLayout.NORTH);
        productos.add(new JScrollPane(tablaProductos), BorderLayout.CENTER);
        productos.add(crearPanelAgregar(), BorderLayout.SOUTH);

        JPanel carrito = new JPanel(new BorderLayout());
        carrito.setBorder(BorderFactory.createTitledBorder("Carrito de venta"));
        carrito.add(new JScrollPane(tablaCarrito), BorderLayout.CENTER);
        carrito.add(crearPanelCobro(), BorderLayout.SOUTH);
        
        JPanel centro = new JPanel();
        centro.setLayout(new BoxLayout(centro, BoxLayout.Y_AXIS));
        centro.setBorder(BorderFactory.createEmptyBorder(0, 10, 10, 10));
        centro.add(productos);
        centro.add(carrito);
        
        JLabel lblTitulo = new JLabel("Módulo de Ventas - "
                + usuario.getNombreUsuario(),
                SwingConstants.CENTER);
        
        JButton btnRegresar = new JButton("Regresar");
        btnRegresar.addActionListener(e -> dispose());
        JPanel encabezado = new JPanel(new BorderLayout());
        encabezado.setBorder(BorderFactory.createEmptyBorder(8, 10, 4, 10));
        encabezado.add(lblTitulo, BorderLayout.CENTER);
        
        add(encabezado, BorderLayout.NORTH);
        add(centro, BorderLayout.CENTER);

        cargarArbol();
        mostrar(arbol.inorden());
        setSize(900, 700);
        setLocationRelativeTo(null);
    }
    
    private static DefaultTableModel crearModelo(String[] columnas) {
        return new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };
    }

    /** Vacía el ABB y lo llena de nuevo con los productos de la BD. */
    private void cargarArbol() {
        arbol.vaciar();
        arbol.cargar(productoDAO.listaProductos());
    }

    private Component crearPanelBusqueda() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private Component crearPanelAgregar() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private Component crearPanelCobro() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private void mostrar(List<ProductoV1> inorden) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    
}
