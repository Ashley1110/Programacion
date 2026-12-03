/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package apretonv1.Vistas;

import apretonv1.Clases.DetalleVenta;
import apretonv1.Clases.ProductoV1;
import apretonv1.Clases.Usuario;
import apretonv1.Clases.Venta;
import apretonv1.DAOs.VentaDAO;
import apretonv1.DAOs.ProductoDAO;
import apretonv1.Estructuras.ABB;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;
import javax.swing.BorderFactory;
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
 * Modulo de ventas: busca productos en el ABB, los agrega al carrito
 * verificando la existencia y cobra la venta descontando el inventario.
 * @author hilce
 */
public class Ventas extends JFrame{
    private static final String[] COL_PRODUCTOS
            = {"Clave", "Nombre", "Existencia", "Precio"};
    private static final String[] COL_CARRITO
            = {"Clave", "Nombre", "Cantidad", "Precio", "Subtotal"};
    private static final DecimalFormat FORMATO_CLAVE
            = new DecimalFormat("000000000");
    private static final DecimalFormat FORMATO_DINERO
            = new DecimalFormat("$#,##0.00");

    private final Usuario usuario;
    private final ProductoDAO productoDAO = new ProductoDAO();
    private final ABB<ProductoV1> arbol = new ABB<>();
    private final DefaultTableModel modeloProductos
            = new DefaultTableModel(COL_PRODUCTOS, 0);
    private final DefaultTableModel modeloCarrito
            = new DefaultTableModel(COL_CARRITO, 0);
    private final JTable tablaProductos = new JTable(modeloProductos);
    private final JTable tablaCarrito = new JTable(modeloCarrito);
    private final JTextField txtBusqueda = new JTextField(18);
    private final JSpinner spnCantidad
            = new JSpinner(new SpinnerNumberModel(1, 1, 9999, 1));
    private final JLabel lblTotal = new JLabel("Total: $0.00");
    private List<ProductoV1> mostrados = new ArrayList<>();
    private Venta venta;
    
    /** 
     *  Construye la ventana de ventas y carga los productos en el ABB.
     * @param usuario usuario que realiza la venta 
     */
    public Ventas(Usuario usuario) {
        super("Ferretería - Ventas");
        this.usuario = usuario;
        this.venta = new Venta(usuario);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        tablaProductos.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tablaCarrito.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tablaProductos.setDefaultEditor(Object.class, null); // no editable
        tablaCarrito.setDefaultEditor(Object.class, null);
        // Parte de arriba: busqueda, tabla de productos y cantidad
        JPanel productos = new JPanel(new BorderLayout());
        productos.setBorder(BorderFactory.createTitledBorder("Buscar productos"));
        productos.add(crearPanelBusqueda(), BorderLayout.NORTH);
        productos.add(new JScrollPane(tablaProductos), BorderLayout.CENTER);
        productos.add(crearPanelAgregar(), BorderLayout.SOUTH);
        
        // Parte de abajo: carrito y botones de cobro
        JPanel carrito = new JPanel(new BorderLayout());
        carrito.setBorder(BorderFactory.createTitledBorder("Carrito de venta"));
        carrito.add(new JScrollPane(tablaCarrito), BorderLayout.CENTER);
        carrito.add(crearPanelCobro(), BorderLayout.SOUTH);
        
        carrito.setPreferredSize(new Dimension(0, 250));
        JPanel centro = new JPanel(new BorderLayout(0, 6));
        centro.setBorder(BorderFactory.createEmptyBorder(0, 10, 10, 10));
        centro.add(productos, BorderLayout.CENTER);
        centro.add(carrito, BorderLayout.SOUTH);
        
        // Encabezado: titulo centrado y boton Regresar a la derecha
        JLabel lblTitulo = new JLabel("Módulo de Ventas - "
                + usuario.getNombreUsuario(),
                SwingConstants.CENTER);
        
        JButton btnRegresar = new JButton("Regresar");
        btnRegresar.addActionListener(e -> {
            new MenuPrincipal(usuario).setVisible(true);
            dispose();
        });
        JPanel encabezado = new JPanel(new BorderLayout());
        encabezado.setBorder(BorderFactory.createEmptyBorder(8, 10, 4, 10));
        encabezado.add(lblTitulo, BorderLayout.CENTER);
        encabezado.add(btnRegresar, BorderLayout.EAST);

        
        add(encabezado, BorderLayout.NORTH);
        add(centro, BorderLayout.CENTER);

        cargarArbol();
        mostrar(arbol.inorden());
        setSize(900, 700);
        setLocationRelativeTo(null);
    }

    /** Vacia el ABB y lo llena de nuevo con los productos de la BD. */
    private void cargarArbol() {
        arbol.vaciar();
        arbol.cargar(productoDAO.listaProductos());
    }
    
    /**
     * Crea el panel de busqueda: campo de texto y botones para buscar por
     * clave, por nombre o mostrar todos los productos.
     *
     * @return el panel ya armado
     */
    private JPanel crearPanelBusqueda() {
        JButton btnClave = new JButton("Buscar por clave");
        JButton btnNombre = new JButton("Buscar por nombre");
        JButton btnTodos = new JButton("Mostrar todo");
        btnClave.addActionListener(e -> buscarPorClave());
        txtBusqueda.addActionListener(e -> buscarPorClave());
        btnNombre.addActionListener(e -> buscarPorNombre());
        btnTodos.addActionListener(e -> {
            txtBusqueda.setText("");
            mostrar(arbol.inorden());
        });
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panel.add(new JLabel("Producto:"));
        panel.add(txtBusqueda);
        panel.add(btnClave);
        panel.add(btnNombre);
        panel.add(btnTodos);
        return panel;
    }
    
     /**
     * Crea el panel con la cantidad a vender y el boton para agregar el
     * producto seleccionado al carrito.
     *
     * @return el panel ya armado
     */
    private JPanel crearPanelAgregar() {
        JButton btnAgregar = new JButton("Agregar al carrito");
        btnAgregar.addActionListener(e -> agregarAlCarrito());
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        panel.add(new JLabel("Cantidad:"));
        panel.add(spnCantidad);
        panel.add(btnAgregar);
        return panel;
    }
    
    /**
     * Crea el panel del carrito con el total y los botones para quitar un
     * renglon o cobrar la venta.
     *
     * @return el panel ya armado
     */
    private JPanel crearPanelCobro() {
        JButton btnQuitar = new JButton("Quitar del carrito");
        JButton btnCobrar = new JButton("Cobrar venta");
        btnQuitar.addActionListener(e -> quitarDelCarrito());
        btnCobrar.addActionListener(e -> cobrarVenta());
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        panel.add(lblTotal);
        panel.add(btnQuitar);
        panel.add(btnCobrar);
        return panel;
    }
    
    /**
     * Llena la tabla de productos con la lista recibida.
     *
     * @param lista productos que se mostraran en la tabla
     */
    private void mostrar(List<ProductoV1> lista) {
        mostrados = lista;
        modeloProductos.setRowCount(0);
        for (ProductoV1 p : lista) {
            modeloProductos.addRow(new Object[]{
                FORMATO_CLAVE.format(p.getId_producto()),
                p.getNombre(),
                p.getStock_actual(),
                FORMATO_DINERO.format(p.getPrecio_venta())});        
        }    
    }
    
    /**
     * Busca un producto por su clave de 9 digitos usando el ABB. Muestra un
     * error si el texto esta vacio o no tiene el formato correcto.
     */
    private void buscarPorClave() {
        String texto = txtBusqueda.getText();
        if (Validacion.estaVacio(texto)) {
            mostrarError("Escribe la clave del producto.");
            return;
        }
        if (!texto.matches("\\d{9}")) {
            mostrarError("La clave debe tener exactamente 9 dígitos numéricos.");
            return;
        }
        // Producto "vacio" con solo la clave: el ABB compara por clave
        ProductoV1 llave = new ProductoV1(Integer.parseInt(texto), "", "",
                0, 0, "", 0, 0, null, null);
        ProductoV1 encontrado = arbol.buscar(llave);
        List<ProductoV1> resultados = new ArrayList<>();
        if (encontrado != null) {
            resultados.add(encontrado);
        }
        mostrarResultados(resultados);
    }
    
    /**
     * Busca los productos cuyo nombre contenga el texto escrito, recorriendo
     * el ABB en inorden. Muestra un error si el texto esta vacio.
     */
    private void buscarPorNombre() {
        String texto = txtBusqueda.getText();
        if (Validacion.estaVacio(texto)) {
            mostrarError("Escribe el nombre del producto a buscar.");
            return;
        }
        List<ProductoV1> resultados = new ArrayList<>();
        for (ProductoV1 p : arbol.inorden()) {
            if (contieneTexto(p.getNombre(), texto)) {
                resultados.add(p);
            }
        }
        mostrarResultados(resultados);
    }
    
     /** 
      * Revisa si el nombre contiene el texto, sin distinguir mayusculas. 
      */
    private boolean contieneTexto(String nombre, String texto) {
        for (int i = 0; i + texto.length() <= nombre.length(); i++) {
            String pedazo = nombre.substring(i, i + texto.length());
            if (pedazo.equalsIgnoreCase(texto)) {
                return true;
            }
        }
        return false;
    }
    
    /**
     * Muestra los resultados de una busqueda y avisa si no hubo ninguno.
     *
     * @param resultados productos encontrados
     */
    private void mostrarResultados(List<ProductoV1> resultados) {
        mostrar(resultados);
        if (resultados.isEmpty()) {
            avisar("No se encontraron resultados.");
        }
    }
    
    /**
     * Agrega al carrito el producto seleccionado con la cantidad elegida,
     * verificando que no se pase de la existencia.
     */
    private void agregarAlCarrito() {
        int fila = tablaProductos.getSelectedRow();
        if (fila < 0) {
            avisar("Selecciona un producto de la tabla.");
            return;
        }
        ProductoV1 producto = mostrados.get(fila);
        int cantidad = (int) spnCantidad.getValue();
        int yaEnCarrito = cantidadEnCarrito(producto);
        if (cantidad + yaEnCarrito > producto.getStock_actual()) {
            avisar("La cantidad excede la existencia. Disponible: "
                    + producto.getStock_actual());
            return;
        }
        venta.agregarDetalle(new DetalleVenta(producto, cantidad,
                producto.getPrecio_venta()));
        refrescarCarrito();
    }
    
    /**
     * Cuenta cuantas piezas de un producto ya estan en el carrito.
     *
     * @param producto producto que se consulta
     * @return piezas de ese producto que ya estan en el carrito
     */
    private int cantidadEnCarrito(ProductoV1 producto) {
        int total = 0;
        for (DetalleVenta d : venta.getDetalles()) {
            if (d.getProducto().compareTo(producto) == 0) {
                total += d.getCantidad();
            }
        }
        return total;
    }
    
    /** 
     * Quita del carrito el renglon seleccionado.
     */
    private void quitarDelCarrito() {
        int fila = tablaCarrito.getSelectedRow();
        if (fila < 0) {
            avisar("Selecciona un renglón del carrito.");
            return;
        }
        venta.getDetalles().remove(fila);
        refrescarCarrito();
    }
    
    /** 
     * Vuelve a llenar la tabla del carrito y actualiza el total. 
     */
    private void refrescarCarrito() {
        modeloCarrito.setRowCount(0);
        for (DetalleVenta d : venta.getDetalles()) {
            ProductoV1 producto = d.getProducto();
            modeloCarrito.addRow(new Object[]{
                FORMATO_CLAVE.format(producto.getId_producto()),
                producto.getNombre(),
                d.getCantidad(),
                FORMATO_DINERO.format(d.getPrecio()),
                FORMATO_DINERO.format(d.getSubtotal())});
        }
        lblTotal.setText("Total: " + FORMATO_DINERO.format(venta.calcularTotal()));
    }
    
     /**
     * Cobra la venta: descuenta de la base de datos la existencia de cada
     * producto vendido, vacia el carrito y recarga el ABB.
     */
    private void cobrarVenta() {
        if (venta.getDetalles().isEmpty()) {
            avisar("Agrega al menos un producto al carrito.");
            return;
        }

        VentaDAO ventaDAO = new VentaDAO();
        if (!ventaDAO.registrarVenta(venta)) {
            mostrarError("No se pudo registrar la venta en la base de datos.");
            return;
        }

        double total = venta.calcularTotal();
        boolean todoBien = true;
        for (DetalleVenta d : venta.getDetalles()) {
            // cantidad negativa = restar existencia
            boolean descontado = productoDAO.actualizarStock(
                    d.getProducto().getId_producto(), -d.getCantidad());
            if (!descontado) {
                todoBien = false;
            }
        }
        if (todoBien) {
            avisar("Venta registrada. Total: " + FORMATO_DINERO.format(total));
        } else {
            mostrarError("La venta se registró, pero algún producto no se pudo descontar.");
        }
        venta = new Venta(usuario);
        cargarArbol(); // el ABB queda con las existencias nuevas
        mostrar(arbol.inorden());
        refrescarCarrito();
    }
    
    /**
     * Muestra un mensaje informativo.
     *
     * @param mensaje texto que se muestra al usuario
     */
    private void avisar(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Ventas",
                JOptionPane.INFORMATION_MESSAGE);
    }
    
    /**
     * Muestra un mensaje de error.
     *
     * @param mensaje texto del error que se muestra al usuario
     */
    private void mostrarError(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Error",
                JOptionPane.ERROR_MESSAGE);
    }
}
