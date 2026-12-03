package apretonv1.Vistas;

import apretonv1.Clases.BitacoraEliminacion;
import apretonv1.DAOs.BitacoraDAO;
import apretonv1.Clases.CategoriaV1;
import apretonv1.Clases.MarcaV1;
import apretonv1.Clases.ProductoV1;
import apretonv1.Clases.Usuario;
import apretonv1.DAOs.CatalogoDAO;
import apretonv1.DAOs.ConexionBDD;
import apretonv1.DAOs.ProductoDAO;
import apretonv1.Estructuras.ABB;
import apretonv1.Ordenamientos.Ordenamiento;
import java.awt.*;
import java.awt.event.*;
import java.time.LocalDate;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.table.DefaultTableModel;

/**
 * Ventana gráfica del módulo de Inventario de la ferretería.
 * Permite administrar productos (alta, consulta, edición y baja),
 * realizar búsquedas mediante un Árbol Binario de Búsqueda (ABB)
 * y ordenar los registros con QuickSort y MergeSort.
 *
 * @author a_d_a_h
 */
public class Inventario extends JFrame {

    private Usuario usuarioActual;
    private ABB<ProductoV1> arbolInventario;
    private ProductoDAO productoDAO;
    private CatalogoDAO catalogoDAO;
    private ProductoV1 productoSeleccionado;
    private String rutaFotoSeleccionada;
    /** Carpeta (dentro del proyecto) donde se guardan las fotos de los productos. */
    private static final String CARPETA_IMAGENES = "imagenes";

    private DefaultTableModel modeloTabla;
    private JTable tablaProductos;
    private JLabel lblOrdenActual;

    private JTextField txtBuscar;
    private JTextField txtClave;
    private JTextField txtNombre;
    private JComboBox<CategoriaV1> cmbCategoria;
    private JComboBox<MarcaV1> cmbMarca;
    private JTextField txtDescripcion;
    private JTextField txtPrecioCompra;
    private JTextField txtPrecioVenta;
    private JTextField txtExistencia;
    private JTextField txtStockMinimo;
    private JLabel lblFotoPreview;

    /**
     * Construye la ventana del módulo de Inventario
     * e inicializa sus datos desde la base de datos.
     *
     * @param usuario Usuario con sesión activa que accede al módulo.
     */
    public Inventario(Usuario usuario) {
        if (usuario == null) {
            JOptionPane.showMessageDialog(
                    null,
                    "Debe iniciar sesión para acceder al inventario.",
                    "Sesión no iniciada",
                    JOptionPane.WARNING_MESSAGE
            );
            Login ventanaLogin = new Login();
            ventanaLogin.setVisible(true);
            this.dispose();
            return;
        }

        this.usuarioActual = usuario;
        this.productoDAO = new ProductoDAO();
        this.catalogoDAO = new CatalogoDAO();
        this.arbolInventario = new ABB<ProductoV1>();
        this.productoSeleccionado = null;
        this.rutaFotoSeleccionada = "sin_imagen.png";

        configurarVentana();
        inicializarComponentes();
        cargarCatalogos();
        recargarInventario();
    }

    /**
     * Configura las propiedades generales del
     * JFrame y el cierre seguro de la conexión.
     */
    private void configurarVentana() {
        this.setTitle("Módulo de Inventario - Ferretería El Apretón");
        this.setSize(1120, 670);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null);
        this.setResizable(false);
        this.setLayout(null);

        this.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                ConexionBDD.cerrar();
            }
        });
    }

    /**
     * Crea, posiciona y asigna los eventos a todos 
     * los componentes visuales de la interfaz.
     */
    private void inicializarComponentes() {
        String nombreUsuario = usuarioActual.getNombreUsuario().toUpperCase();
        JLabel lblTitulo = new JLabel("Módulo de Inventario - " +
                nombreUsuario, SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Dialog", Font.BOLD, 16));
        lblTitulo.setBounds(310, 15, 450, 30);
        this.add(lblTitulo);

        JButton btnRegresar = new JButton("Regresar");
        btnRegresar.setBounds(990, 15, 100, 28);
        this.add(btnRegresar);

        btnRegresar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                regresarAlMenu();
            }
        });

        JLabel lblBuscar = new JLabel("Buscar:");
        lblBuscar.setFont(new Font("Dialog", Font.BOLD, 12));
        lblBuscar.setBounds(20, 58, 50, 25);
        this.add(lblBuscar);

        txtBuscar = new JTextField();
        txtBuscar.setBounds(70, 58, 165, 25);
        this.add(txtBuscar);

        JButton btnBuscarClave = new JButton("Buscar por clave");
        btnBuscarClave.setBounds(245, 58, 140, 26);
        this.add(btnBuscarClave);

        JButton btnBuscarNombre = new JButton("Buscar por nombre");
        btnBuscarNombre.setBounds(395, 58, 150, 26);
        this.add(btnBuscarNombre);

        JButton btnMostrarTodo = new JButton("Mostrar todo (INORDEN)");
        btnMostrarTodo.setBounds(555, 58, 180, 26);
        this.add(btnMostrarTodo);

        JButton btnOrdenNombre = new JButton("Ordenar por nombre (QuickSort)");
        btnOrdenNombre.setBounds(20, 92, 230, 26);
        this.add(btnOrdenNombre);

        JButton btnOrdenPrecio = new JButton("Ordenar por precio (MergeSort)");
        btnOrdenPrecio.setBounds(260, 92, 230, 26);
        this.add(btnOrdenPrecio);

        lblOrdenActual = new JLabel("Orden actual: clave (INORDEN del ABB)");
        lblOrdenActual.setFont(new Font("Dialog", Font.BOLD, 12));
        lblOrdenActual.setBounds(500, 92, 260, 25);
        this.add(lblOrdenActual);

        String[] columnas = {
            "Clave", "Nombre", "Categoría", "Marca",
            "Existencia", "Stock Mín.", "P. Compra", "P. Venta"
        };
        modeloTabla = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tablaProductos = new JTable(modeloTabla);
        tablaProductos.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tablaProductos.getTableHeader().setReorderingAllowed(false);
        tablaProductos.setRowHeight(22);

        JScrollPane scrollTabla = new JScrollPane(tablaProductos);
        scrollTabla.setBounds(20, 128, 735, 440);
        this.add(scrollTabla);

        JPanel panelDatos = new JPanel();
        panelDatos.setLayout(null);
        panelDatos.setBorder(BorderFactory.createTitledBorder
                ("Datos del producto"));
        panelDatos.setBounds(770, 55, 320, 513);
        this.add(panelDatos);

        JLabel lblClave = new JLabel("Clave (9 dígitos):");
        lblClave.setFont(new Font("Dialog", Font.BOLD, 12));
        lblClave.setBounds(15, 26, 115, 24);
        panelDatos.add(lblClave);

        txtClave = new JTextField();
        txtClave.setBounds(135, 26, 170, 24);
        panelDatos.add(txtClave);

        JLabel lblNombre = new JLabel("Nombre:");
        lblNombre.setFont(new Font("Dialog", Font.BOLD, 12));
        lblNombre.setBounds(15, 56, 115, 24);
        panelDatos.add(lblNombre);

        txtNombre = new JTextField();
        txtNombre.setBounds(135, 56, 170, 24);
        panelDatos.add(txtNombre);

        JLabel lblCategoria = new JLabel("Categoría:");
        lblCategoria.setFont(new Font("Dialog", Font.BOLD, 12));
        lblCategoria.setBounds(15, 86, 115, 24);
        panelDatos.add(lblCategoria);

        cmbCategoria = new JComboBox<CategoriaV1>();
        cmbCategoria.setBounds(135, 86, 170, 24);
        panelDatos.add(cmbCategoria);

        JLabel lblMarca = new JLabel("Marca:");
        lblMarca.setFont(new Font("Dialog", Font.BOLD, 12));
        lblMarca.setBounds(15, 116, 115, 24);
        panelDatos.add(lblMarca);

        cmbMarca = new JComboBox<MarcaV1>();
        cmbMarca.setBounds(135, 116, 170, 24);
        cmbMarca.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list,
                    Object value, int index, boolean isSelected,
                    boolean cellHasFocus) {
                super.getListCellRendererComponent(list, value, index,
                        isSelected, cellHasFocus);
                if (value instanceof MarcaV1) {
                    setText(((MarcaV1) value).getNombre());
                }
                return this;
            }
        });
        panelDatos.add(cmbMarca);

        JLabel lblDescripcion = new JLabel("Descripción:");
        lblDescripcion.setFont(new Font("Dialog", Font.BOLD, 12));
        lblDescripcion.setBounds(15, 146, 115, 24);
        panelDatos.add(lblDescripcion);

        txtDescripcion = new JTextField();
        txtDescripcion.setBounds(135, 146, 170, 24);
        panelDatos.add(txtDescripcion);

        JLabel lblPrecioCompra = new JLabel("Precio compra ($):");
        lblPrecioCompra.setFont(new Font("Dialog", Font.BOLD, 12));
        lblPrecioCompra.setBounds(15, 176, 115, 24);
        panelDatos.add(lblPrecioCompra);

        txtPrecioCompra = new JTextField();
        txtPrecioCompra.setBounds(135, 176, 170, 24);
        panelDatos.add(txtPrecioCompra);

        JLabel lblPrecioVenta = new JLabel("Precio venta ($):");
        lblPrecioVenta.setFont(new Font("Dialog", Font.BOLD, 12));
        lblPrecioVenta.setBounds(15, 206, 115, 24);
        panelDatos.add(lblPrecioVenta);

        txtPrecioVenta = new JTextField();
        txtPrecioVenta.setBounds(135, 206, 170, 24);
        panelDatos.add(txtPrecioVenta);

        JLabel lblExistencia = new JLabel("Existencia:");
        lblExistencia.setFont(new Font("Dialog", Font.BOLD, 12));
        lblExistencia.setBounds(15, 236, 115, 24);
        panelDatos.add(lblExistencia);

        txtExistencia = new JTextField();
        txtExistencia.setBounds(135, 236, 170, 24);
        panelDatos.add(txtExistencia);

        JLabel lblStockMin = new JLabel("Stock mínimo:");
        lblStockMin.setFont(new Font("Dialog", Font.BOLD, 12));
        lblStockMin.setBounds(15, 266, 115, 24);
        panelDatos.add(lblStockMin);

        txtStockMinimo = new JTextField();
        txtStockMinimo.setBounds(135, 266, 170, 24);
        panelDatos.add(txtStockMinimo);

        lblFotoPreview = new JLabel("Sin foto", SwingConstants.CENTER);
        lblFotoPreview.setFont(new Font("Dialog", Font.BOLD, 12));
        lblFotoPreview.setBorder(BorderFactory.createLineBorder
                (java.awt.Color.GRAY));
        lblFotoPreview.setBounds(80, 305, 160, 145);
        panelDatos.add(lblFotoPreview);

        JButton btnSeleccionarFoto = new JButton("Seleccionar foto...");
        btnSeleccionarFoto.setBounds(90, 462, 140, 28);
        panelDatos.add(btnSeleccionarFoto);

        JButton btnAgregar = new JButton("Agregar");
        btnAgregar.setBounds(243, 585, 105, 30);
        this.add(btnAgregar);

        JButton btnGuardarCambios = new JButton("Guardar cambios");
        btnGuardarCambios.setBounds(360, 585, 145, 30);
        this.add(btnGuardarCambios);

        JButton btnEliminar = new JButton("Eliminar");
        btnEliminar.setBounds(517, 585, 105, 30);
        this.add(btnEliminar);

        JButton btnLimpiar = new JButton("Limpiar");
        btnLimpiar.setBounds(634, 585, 105, 30);
        this.add(btnLimpiar);

        JButton btnVerBitacora = new JButton("Ver bitácora");
        btnVerBitacora.setBounds(751, 585, 125, 30);
        this.add(btnVerBitacora);

        tablaProductos.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                cargarProductoSeleccionado();
            }
        });

        btnSeleccionarFoto.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                seleccionarFoto();
            }
        });

        btnBuscarClave.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                buscarPorClave();
            }
        });

        btnBuscarNombre.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                buscarPorNombre();
            }
        });

        btnMostrarTodo.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                txtBuscar.setText("");
                llenarTabla(arbolInventario.inorden());
                lblOrdenActual.setText("Orden actual: clave (INORDEN del ABB)");
            }
        });

        btnOrdenNombre.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                ordenarPorNombre();
            }
        });

        btnOrdenPrecio.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                ordenarPorPrecio();
            }
        });

        btnAgregar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                agregarProducto();
            }
        });

        btnGuardarCambios.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                guardarCambiosProducto();
            }
        });

        btnEliminar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                EliminarProducto();
            }
        });

        btnLimpiar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                limpiarFormulario();
            }
        });

        btnVerBitacora.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Bitacora();
            }
        });
    }

    /**
     * Carga las categorías y marcas desde la base de datos hacia los JComboBox.
     */
    private void cargarCatalogos() {
        cmbCategoria.removeAllItems();
        ArrayList<CategoriaV1> categorias = catalogoDAO.listarCategorias();
        if (categorias != null) {
            for (int i = 0; i < categorias.size(); i++) {
                cmbCategoria.addItem(categorias.get(i));
            }
        }

        cmbMarca.removeAllItems();
        ArrayList<MarcaV1> marcas = catalogoDAO.listarMarcas();
        if (marcas != null) {
            for (int i = 0; i < marcas.size(); i++) {
                cmbMarca.addItem(marcas.get(i));
            }
        }
    }

    /**
     * Consulta los productos en la base de datos, reconstruye
     * el ABB y muestra el recorrido Inorden.
     */
    public void recargarInventario() {
        arbolInventario.vaciar();
        ArrayList<ProductoV1> lista = productoDAO.listaProductos();
        if (lista != null) {
            arbolInventario.cargar(lista);
        }
        llenarTabla(arbolInventario.inorden());
        lblOrdenActual.setText("Orden actual: clave (INORDEN del ABB)");
    }

    /**
     * Llena la tabla gráfica con la lista de productos recibida.
     *
     * @param lista Lista de productos a mostrar en la tabla.
     */
    public void llenarTabla(List<ProductoV1> lista) {
        modeloTabla.setRowCount(0);
        if (lista == null) {
            return;
        }

        for (int i = 0; i < lista.size(); i++) {
            ProductoV1 p = lista.get(i);
            String nombreCategoria = (p.getCategoria() != null) ?
                    p.getCategoria().getNombre() : "";
            String nombreMarca = (p.getMarca() != null) ?
                    p.getMarca().getNombre() : "";

            Object[] fila = {
                p.getId_producto(),
                p.getNombre(),
                nombreCategoria,
                nombreMarca,
                p.getStock_actual(),
                p.getStock_minimo(),
                String.format("$%.2f", p.getPrecio_compra()),
                String.format("$%.2f", p.getPrecio_venta())
            };
            modeloTabla.addRow(fila);
        }
    }

    /**
     * Carga los datos del producto seleccionado
     * en la tabla dentro del formulario derecho.
     */
    private void cargarProductoSeleccionado() {
        int fila = tablaProductos.getSelectedRow();
        if (fila < 0) {
            return;
        }

        int clave = Integer.parseInt(modeloTabla.getValueAt(fila, 0)
                .toString());
        ProductoV1 claveBusqueda = new ProductoV1
                (clave, "", "", 0, 0, "", 0.0, 0.0, null, null);
        ProductoV1 p = arbolInventario.buscar(claveBusqueda);

        if (p != null) {
            productoSeleccionado = p;
            txtClave.setText(String.valueOf(p.getId_producto()));
            txtClave.setEditable(false);
            txtNombre.setText(p.getNombre());
            txtDescripcion.setText(p.getDescripcion() != null ?
                    p.getDescripcion() : "");
            txtPrecioCompra.setText(String.valueOf(p.getPrecio_compra()));
            txtPrecioVenta.setText(String.valueOf(p.getPrecio_venta()));
            txtExistencia.setText(String.valueOf(p.getStock_actual()));
            txtStockMinimo.setText(String.valueOf(p.getStock_minimo()));

            if (p.getCategoria() != null) {
                for (int i = 0; i < cmbCategoria.getItemCount(); i++) {
                    if (cmbCategoria.getItemAt(i).getIdCategoria().equals
                            (p.getCategoria().getIdCategoria())) {
                        cmbCategoria.setSelectedIndex(i);
                        break;
                    }
                }
            }

            if (p.getMarca() != null) {
                for (int i = 0; i < cmbMarca.getItemCount(); i++) {
                    if (cmbMarca.getItemAt(i).getIdMarca().equals
                            (p.getMarca().getIdMarca())) {
                        cmbMarca.setSelectedIndex(i);
                        break;
                    }
                }
            }

            rutaFotoSeleccionada = (p.getFoto() != null &&
                    !p.getFoto().isEmpty()) ? p.getFoto() : "sin_imagen.png";
            mostrarImagen(rutaFotoSeleccionada);
        }
    }

    /**
     * Busca un producto en el ABB utilizando su clave numérica de 9 dígitos.
     */
    private void buscarPorClave() {
        String texto = txtBuscar.getText().trim();
        if (texto.isEmpty()) {
            JOptionPane.showMessageDialog(this,"Ingrese una clave para buscar.",
                    "Campo vacío", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            int clave = Integer.parseInt(texto);
            ProductoV1 claveBusqueda = new ProductoV1(clave, "", "", 0, 0, "",
                    0.0, 0.0, null, null);
            ProductoV1 encontrado = arbolInventario.buscar(claveBusqueda);

            if (encontrado != null) {
                List<ProductoV1> resultado = new ArrayList<ProductoV1>();
                resultado.add(encontrado);
                llenarTabla(resultado);
                lblOrdenActual.setText("Orden actual: búsqueda por clave");
            } else {
                JOptionPane.showMessageDialog(this,
                        "No se encontró ningún producto con esa clave.",
                        "Sin resultados", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "La clave debe ser un número entero.",
                    "Dato inválido", JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Busca productos en el ABB cuyo nombre contenga el texto ingresado.
     */
    private void buscarPorNombre() {
        String texto = txtBuscar.getText().trim();
        if (texto.isEmpty()) {
            JOptionPane.showMessageDialog(this,"Ingrese un nombre para buscar.",
                    "Campo vacío", JOptionPane.WARNING_MESSAGE);
            return;
        }

        List<ProductoV1> todos = arbolInventario.inorden();
        List<ProductoV1> coincidencias = new ArrayList<ProductoV1>();

        for (int i = 0; i < todos.size(); i++) {
            ProductoV1 p = todos.get(i);
            if (p.getNombre().toLowerCase().contains(texto.toLowerCase())) {
                coincidencias.add(p);
            }
        }

        if (coincidencias.size() > 0) {
            llenarTabla(coincidencias);
            lblOrdenActual.setText("Orden actual: búsqueda por nombre");
        } else {
            JOptionPane.showMessageDialog(this,
                    "No se encontraron coincidencias con ese nombre.",
                    "Sin resultados", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    /**
     * Ordena los productos del inventario alfabéticamente con QuickSort.
     */
    private void ordenarPorNombre() {
        List<ProductoV1> listaActual = arbolInventario.inorden();
        if (listaActual.isEmpty()) {
            return;
        }
        List<ProductoV1> listaOrdenada = Ordenamiento.ordenarQuickSort
                (listaActual, Ordenamiento.POR_NOMBRE);
        llenarTabla(listaOrdenada);
        lblOrdenActual.setText("Orden actual: nombre (QuickSort)");
    }

    /**
     * Ordena los productos del inventario de menor a mayor precio con MergeSort
     */
    private void ordenarPorPrecio() {
        List<ProductoV1> listaActual = arbolInventario.inorden();
        if (listaActual.isEmpty()) {
            return;
        }
        List<ProductoV1> listaOrdenada = Ordenamiento.ordenarMergeSort
                (listaActual, Ordenamiento.POR_PRECIO_VENTA);
        llenarTabla(listaOrdenada);
        lblOrdenActual.setText("Orden actual: precio (MergeSort)");
    }

    /**
     * Valida los datos del formulario y registra un
     * nuevo producto en la base de datos y el ABB.
     */
    private void agregarProducto() {
        if (productoSeleccionado != null) {
            JOptionPane.showMessageDialog(this,
                    "Presione Limpiar antes de registrar un producto nuevo.",
                    "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String claveStr = txtClave.getText().trim();
        String nombre = txtNombre.getText().trim();
        String descripcion = txtDescripcion.getText().trim();
        String pCompraStr = txtPrecioCompra.getText().trim();
        String pVentaStr = txtPrecioVenta.getText().trim();
        String existenciaStr = txtExistencia.getText().trim();
        String stockMinStr = txtStockMinimo.getText().trim();

        if (claveStr.isEmpty() || nombre.isEmpty() || pCompraStr.isEmpty()
                || pVentaStr.isEmpty() || existenciaStr.isEmpty() ||
                stockMinStr.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Complete todos los campos obligatorios.",
                    "Campos vacíos", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (claveStr.length() != 9) {
            JOptionPane.showMessageDialog(this,
                    "La clave debe tener exactamente 9 dígitos.",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (cmbCategoria.getSelectedItem() == null ||
                cmbMarca.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(this,
                    "Seleccione una categoría y una marca.",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            int clave = Integer.parseInt(claveStr);
            double precioCompra = Double.parseDouble(pCompraStr);
            double precioVenta = Double.parseDouble(pVentaStr);
            int existencia = Integer.parseInt(existenciaStr);
            int stockMinimo = Integer.parseInt(stockMinStr);

            if (clave <= 0 || precioCompra < 0 || precioVenta < 0 || existencia
                    < 0 || stockMinimo < 0) {
                JOptionPane.showMessageDialog(this,
                        "No se permiten valores negativos ni clave cero.",
                        "Dato inválido", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (productoDAO.existeID(clave)) {
                JOptionPane.showMessageDialog(this,
                        "Ya existe un producto registrado con esa clave.",
                        "Clave duplicada", JOptionPane.ERROR_MESSAGE);
                return;
            }

           CategoriaV1 categoria = (CategoriaV1) cmbCategoria.getSelectedItem();
            MarcaV1 marca = (MarcaV1) cmbMarca.getSelectedItem();

            ProductoV1 nuevoProducto = new ProductoV1(
                    clave,
                    nombre,
                    rutaFotoSeleccionada,
                    existencia,
                    stockMinimo,
                    descripcion,
                    precioVenta,
                    precioCompra,
                    categoria,
                    marca
            );

            if (productoDAO.insertar(nuevoProducto)) {
                recargarInventario();
                limpiarFormulario();
                JOptionPane.showMessageDialog(this,
                        "Producto agregado correctamente.");
            } else {
                JOptionPane.showMessageDialog(this,
                        "No se pudo guardar el producto en la base de datos.",
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException ex) {
           JOptionPane.showMessageDialog(this, "Verifique que la clave, precios"
                    + " y existencias sean numéricos.", "Dato inválido",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Valida las modificaciones realizadas sobre el producto
     * seleccionado y las guarda en la base de datos.
     */
    private void guardarCambiosProducto() {
        if (productoSeleccionado == null) {
            JOptionPane.showMessageDialog(this, "Seleccione un producto de la "
                    + "tabla para editar.", "Sin selección",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        String nombre = txtNombre.getText().trim();
        String descripcion = txtDescripcion.getText().trim();
        String pCompraStr = txtPrecioCompra.getText().trim();
        String pVentaStr = txtPrecioVenta.getText().trim();
        String existenciaStr = txtExistencia.getText().trim();
        String stockMinStr = txtStockMinimo.getText().trim();

        if (nombre.isEmpty() || pCompraStr.isEmpty() || pVentaStr.isEmpty()
                || existenciaStr.isEmpty() || stockMinStr.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "No deje campos obligatorios vacíos.", "Campos vacíos",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            double precioCompra = Double.parseDouble(pCompraStr);
            double precioVenta = Double.parseDouble(pVentaStr);
            int existencia = Integer.parseInt(existenciaStr);
            int stockMinimo = Integer.parseInt(stockMinStr);

            if (precioCompra < 0 || precioVenta < 0 || existencia < 0 ||
                    stockMinimo < 0) {
                JOptionPane.showMessageDialog(this,
                        "No se permiten valores negativos.",
                        "Dato inválido", JOptionPane.ERROR_MESSAGE);
                return;
            }

            CategoriaV1 categoria =(CategoriaV1) cmbCategoria.getSelectedItem();
            MarcaV1 marca = (MarcaV1) cmbMarca.getSelectedItem();

            ProductoV1 productoActualizado = new ProductoV1(
                    productoSeleccionado.getId_producto(),
                    nombre,
                    rutaFotoSeleccionada,
                    existencia,
                    stockMinimo,
                    descripcion,
                    precioVenta,
                    precioCompra,
                    categoria,
                    marca
            );

            if (productoDAO.actualizar(productoActualizado)) {
                recargarInventario();
                limpiarFormulario();
                JOptionPane.showMessageDialog(this,
                        "Cambios guardados correctamente.");
            } else {
                JOptionPane.showMessageDialog(this,
                        "Error al actualizar el producto en la base de datos.",
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,"Verifique que precios y "
                    + "existencias sean valores numericos validos.",
                    "Dato invalido", JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Abre un selector de archivos para elegir
     * la imagen ilustrativa del producto.
     */
    private void seleccionarFoto() {
        JFileChooser selector = new JFileChooser();
        FileNameExtensionFilter filtro = new FileNameExtensionFilter
                ("Imágenes (JPG, PNG, GIF)", "jpg", "jpeg", "png", "gif");
        selector.setFileFilter(filtro);

        int resultado = selector.showOpenDialog(this);
        if (resultado == JFileChooser.APPROVE_OPTION) {
            File archivo = selector.getSelectedFile();
            try {
                // Copia la imagen a la carpeta "imagenes" del proyecto y guarda
                // solo la ruta relativa, para que funcione en cualquier compu.
                File carpeta = new File(CARPETA_IMAGENES);
                if (!carpeta.exists()) {
                    carpeta.mkdirs();
                }
                File destino = new File(carpeta, archivo.getName());
                if (!destino.getCanonicalPath().equals(archivo.getCanonicalPath())) {
                    Files.copy(archivo.toPath(), destino.toPath(),
                            StandardCopyOption.REPLACE_EXISTING);
                }
                rutaFotoSeleccionada = CARPETA_IMAGENES + "/" + archivo.getName();
                mostrarImagen(rutaFotoSeleccionada);
            } catch (IOException e) {
                JOptionPane.showMessageDialog(this,
                        "No se pudo copiar la imagen: " + e.getMessage(),
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    /**
     * Busca el archivo de la imagen. Si la ruta guardada no existe
     * (por ejemplo, una ruta absoluta de otra compu), la busca
     * por su nombre dentro de la carpeta "imagenes".
     */
    private File resolverImagen(String ruta) {
        File archivo = new File(ruta);
        if (archivo.exists()) {
            return archivo;
        }
        String nombre = new File(ruta.replace('\\', '/')).getName();
        return new File(CARPETA_IMAGENES, nombre);
    }

    /**
     * Muestra la imagen escalada en el recuadro de vista previa del formulario.
     * (Con ruta me refiero al flujo del archivo, no ruta de autobus)
     */
    private void mostrarImagen(String ruta) {
        if (ruta == null || ruta.isEmpty() || ruta.equals("sin_imagen.png")) {
            lblFotoPreview.setIcon(null);
            lblFotoPreview.setText("Sin foto");
            return;
        }

        File archivo = resolverImagen(ruta);
        if (archivo.exists()) {
            ImageIcon iconoOriginal = new ImageIcon(archivo.getPath());
            Image imagenEscalada = iconoOriginal.getImage().getScaledInstance(
                    lblFotoPreview.getWidth(),
                    lblFotoPreview.getHeight(),
                    Image.SCALE_SMOOTH
            );
            lblFotoPreview.setText("");
            lblFotoPreview.setIcon(new ImageIcon(imagenEscalada));
        } else {
            lblFotoPreview.setIcon(null);
            lblFotoPreview.setText("Sin foto");
        }
    }

    /**
     * Restablece todos los campos del formulario
     * y deselecciona cualquier fila de la tabla.
     */
    public void limpiarFormulario() {
        productoSeleccionado = null;
        tablaProductos.clearSelection();
        txtClave.setText("");
        txtClave.setEditable(true);
        txtNombre.setText("");
        txtDescripcion.setText("");
        txtPrecioCompra.setText("");
        txtPrecioVenta.setText("");
        txtExistencia.setText("");
        txtStockMinimo.setText("");

        if (cmbCategoria.getItemCount() > 0) {
            cmbCategoria.setSelectedIndex(0);
        }
        if (cmbMarca.getItemCount() > 0) {
            cmbMarca.setSelectedIndex(0);
        }

        rutaFotoSeleccionada = "sin_imagen.png";
        lblFotoPreview.setIcon(null);
        lblFotoPreview.setText("Sin foto");
    }

    /**
     * Solicita confirmación y motivo de eliminación del producto seleccionado,
     * guarda el registro en bitácora y elimina el producto de la base de datos.
     */
    private void EliminarProducto() {
        if (productoSeleccionado == null) {
            JOptionPane.showMessageDialog(this,
                    "Seleccione un producto de la tabla para eliminar.",
                    "Sin selección", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String motivo =EliminarProducto.pedirMotivo(this, productoSeleccionado);
        if (motivo == null) {
            return;
        }

        BitacoraEliminacion registro = new BitacoraEliminacion(
                0,
                productoSeleccionado.getId_producto(),
                usuarioActual.getIdUsuario(),
                productoSeleccionado.getNombre(),
                motivo,
                LocalDate.now()
        );

        BitacoraDAO bitacoraDAO = new BitacoraDAO();
        if (bitacoraDAO.registrar(registro)) {
            if (productoDAO.eliminar(productoSeleccionado.getId_producto())) {
                recargarInventario();
                limpiarFormulario();
                JOptionPane.showMessageDialog(this,
                        "Producto eliminado correctamente.");
            } else {
                JOptionPane.showMessageDialog(this,
                        "No se pudo eliminar el producto de la base de datos.",
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        } else {
            JOptionPane.showMessageDialog(this,
                    "No se pudo registrar el motivo en la bitácora.",
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Abre la ventana de consulta de la bitácora de productos eliminados.
     */
    private void Bitacora() {
        Bitacora ventanaBitacora = new Bitacora();
        ventanaBitacora.setVisible(true);
    }

    /**
     * Cierra la ventana de inventario y regresa
     * al menú principal conservando la sesión.
     */
    private void regresarAlMenu() {
        MenuPrincipal menu = new MenuPrincipal(usuarioActual);
        menu.setVisible(true);
        this.dispose();
    }
}