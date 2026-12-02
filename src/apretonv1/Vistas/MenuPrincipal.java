package apretonv1.Vistas;

import apretonv1.Clases.Usuario;
import apretonv1.DAOs.ConexionBDD;
import java.awt.Font;
import java.awt.event.*;
import javax.swing.*;

/**
 * Ventana del menú principal del sistema de la ferretería.
 * Permite al usuario con sesión activa navegar hacia la ventana de inventario,
 * de ventas o cerrar sesión.
 *
 * @author a_d_a_h
 */
public class MenuPrincipal extends JFrame {

    private Usuario usuarioActual;
    private JButton btnInventario;
    private JButton btnVentas;
    private JButton btnCerrarSesion;

    /**
     * Construye la ventana del menú principal verificando
     * que exista una sesión activa.
     *
     * @param usuario Usuario autenticado que ingresó al sistema.
     */
    public MenuPrincipal(Usuario usuario) {
        if (usuario == null) {
            JOptionPane.showMessageDialog(
                    null,
                    "Debe iniciar sesión para acceder al sistema.",
                    "Sesión no iniciada",
                    JOptionPane.WARNING_MESSAGE
            );
            Login ventanaLogin = new Login();
            ventanaLogin.setVisible(true);
            this.dispose();
            return;
        }

        this.usuarioActual = usuario;

        configurarVentana();
        inicializarComponentes();
    }

    /**
     * Configura el título, tamaño, centrado y
     * cierre seguro de conexión de la ventana.
     */
    private void configurarVentana() {
        this.setTitle("Menú Principal - Ferretería El Apretón");
        this.setSize(560, 420);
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
     * Crea y distribuye los títulos y botones principales
     * de navegación en la interfaz.
     */
    private void inicializarComponentes() {
        JLabel lblTitulo = new JLabel("Menú Principal", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Dialog", Font.BOLD, 18));
        lblTitulo.setBounds(80, 25, 400, 30);
        this.add(lblTitulo);

        String nombreMayusculas = usuarioActual.getNombreUsuario().toUpperCase();
        JLabel lblUsuario = new JLabel("Usuario activo: " + nombreMayusculas, SwingConstants.CENTER);
        lblUsuario.setFont(new Font("Dialog", Font.BOLD, 13));
        lblUsuario.setBounds(80, 58, 400, 25);
        this.add(lblUsuario);

        btnInventario = new JButton("Módulo de Inventario");
        btnInventario.setFont(new Font("Dialog", Font.BOLD, 14));
        btnInventario.setBounds(140, 110, 280, 55);
        this.add(btnInventario);

        btnVentas = new JButton("Módulo de Ventas");
        btnVentas.setFont(new Font("Dialog", Font.BOLD, 14));
        btnVentas.setBounds(140, 185, 280, 55);
        this.add(btnVentas);

        btnCerrarSesion = new JButton("Cerrar Sesión");
        btnCerrarSesion.setFont(new Font("Dialog", Font.BOLD, 14));
        btnCerrarSesion.setBounds(140, 260, 280, 55);
        this.add(btnCerrarSesion);

        btnInventario.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Inventario();
            }
        });

        btnVentas.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Ventas();
            }
        });

        btnCerrarSesion.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cerrarSesion();
            }
        });
    }

    /**
     * Abre la ventana del módulo de Inventario transfiriendo la sesión del usuario actual.
     */
    private void Inventario() {
        Inventario ventanaInventario = new Inventario(usuarioActual);
        ventanaInventario.setVisible(true);
        this.dispose();
    }

    /**
     * Abre la ventana del módulo de Ventas transfiriendo la sesión del usuario actual.
     */
    private void Ventas() {
        Ventas ventanaVentas = new Ventas(usuarioActual);
        ventanaVentas.setVisible(true);
        this.dispose();
    }

    /**
     * Cierra la sesión del usuario actual y regresa a la pantalla de inicio de sesión.
     */
    private void cerrarSesion() {
        Login ventanaLogin = new Login();
        ventanaLogin.setVisible(true);
        this.dispose();
    }
}