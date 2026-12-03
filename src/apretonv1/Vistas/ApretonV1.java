package apretonv1.Vistas;


import javax.swing.SwingUtilities;

/**
 * Clase principal del sistema de inventario y ventas "El Apretón".
 *
 * @author a_d_a_h
 */
public class ApretonV1 {

    /**
     * Punto de entrada principal de la aplicación.
     *
     * @param args Argumentos de línea de comandos (no utilizados).
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                Login ventanaLogin = new Login();
                ventanaLogin.setVisible(true);
            }
        });
    }
}