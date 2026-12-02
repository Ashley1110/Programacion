package apretonv1.Vistas;

import apretonv1.Clases.Usuario;
import apretonv1.DAOs.ConexionBDD;
import apretonv1.DAOs.UsuarioDAO;
import java.awt.Font;
import java.awt.event.*;
import java.sql.SQLException;
import javax.swing.*;
/**
 * Ventana de inicio de sesión del sistema de inventario y ventas.
 * Valida las credenciales del empleado contra la base de
 * datos mediante UsuarioDAO y da acceso al menú principal.
 *
 * @author a_d_a_h
 */
public class Login extends JFrame {

    private UsuarioDAO usuarioDAO;
    private JTextField txtUsuario;
    private JPasswordField txtContrasena;
    private JButton btnIngresar;

    /**
     * Construye la ventana de inicio de sesión e
     * inicializa sus componentes gráficos.
     */
    public Login() {
        this.usuarioDAO = new UsuarioDAO();

        configurarVentana();
        inicializarComponentes();
    }

    /**
     *Configura las dimensiones, título, centrado y cierre seguro de la ventana.
     */
    private void configurarVentana() {
        this.setTitle("Iniciar Sesión - Ferretería El Apretón");
        this.setSize(500, 340);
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
     * Crea y posiciona las etiquetas, campos de texto y botones en la interfaz.
     */
    private void inicializarComponentes() {
        JLabel lblTitulo = new JLabel("Inventario y Ventas - Ferretería",
                SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Dialog", Font.BOLD, 16));
        lblTitulo.setBounds(50, 28, 400, 28);
        this.add(lblTitulo);

        JLabel lblSubtitulo = new JLabel("Inicia sesión para continuar",
                SwingConstants.CENTER);
        lblSubtitulo.setFont(new Font("Dialog", Font.BOLD, 13));
        lblSubtitulo.setBounds(50, 58, 400, 24);
        this.add(lblSubtitulo);

        JLabel lblUsuario = new JLabel("Usuario:");
        lblUsuario.setFont(new Font("Dialog", Font.BOLD, 12));
        lblUsuario.setBounds(115, 110, 90, 25);
        this.add(lblUsuario);

        txtUsuario = new JTextField();
        txtUsuario.setBounds(210, 110, 175, 25);
        this.add(txtUsuario);

        JLabel lblContrasena = new JLabel("Contraseña:");
        lblContrasena.setFont(new Font("Dialog", Font.BOLD, 12));
        lblContrasena.setBounds(115, 150, 90, 25);
        this.add(lblContrasena);

        txtContrasena = new JPasswordField();
        txtContrasena.setBounds(210, 150, 175, 25);
        this.add(txtContrasena);

        btnIngresar = new JButton("Ingresar");
        btnIngresar.setFont(new Font("Dialog", Font.BOLD, 12));
        btnIngresar.setBounds(180, 215, 140, 35);
        this.add(btnIngresar);

        btnIngresar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                iniciarSesion();
            }
        });

        txtContrasena.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                iniciarSesion();
            }
        });
    }

    /**
     * Verifica que los campos no estén vacíos y autentica al
     * usuario en la base de datos. Si las credenciales son válidas
     * abre el menú principal, sino muestra un aviso.
     */
    private void iniciarSesion() {
        String nombreUsuario = txtUsuario.getText().trim();
        String contrasena = new String(txtContrasena.getPassword());

        if (nombreUsuario.isEmpty() || contrasena.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Ingrese su usuario y contraseña.",
                    "Campos vacíos",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        try {
            Usuario usuarioAutenticado = usuarioDAO.autenticar(nombreUsuario, contrasena);

            if (usuarioAutenticado != null) {
                MenuPrincipal menu = new MenuPrincipal(usuarioAutenticado);
                menu.setVisible(true);
                this.dispose();
            } else {
                JOptionPane.showMessageDialog(
                        this,
                        "Usuario o contraseña incorrectos.",
                        "Error de acceso",
                        JOptionPane.ERROR_MESSAGE
                );
                txtContrasena.setText("");
                txtUsuario.requestFocus();
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "No se pudo conectar con la base de datos:\n" + ex.getMessage(),
                    "Error de conexión",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
}