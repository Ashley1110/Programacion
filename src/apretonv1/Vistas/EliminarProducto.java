/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package apretonv1.Vistas;

import apretonv1.Clases.ProductoV1;
import java.awt.Component;
import javax.swing.JOptionPane;

/**
 *Pasos previos a eliminar un producto: confirmación y motivo obligatorio
 * (el motivo se guarda en la bitácora).
 * @author a_d_a_h
 */
public class EliminarProducto {
    private static final int MAX_Motivo =255;
    
    /**
     * El metodo pide confirmación y luego el motivo de la eliminación.
     *
     * @param padre ventana sobre la que se muestran los diálogos
     * @param producto producto que se va a eliminar
     * @return el motivo capturado, o null si el usuario canceló
     */
    public static String pedirMotivo(Component padre, ProductoV1 producto) {
        int confirmar = JOptionPane.showConfirmDialog(padre,
                "¿Eliminar el producto " + producto + "?", "Confirmar",
                JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
        if (confirmar != JOptionPane.YES_OPTION) {
            return null;
        }
        while (true) {
            String motivo = JOptionPane.showInputDialog(padre,
                    "Motivo de la eliminación de \"" + producto.getNombre()
                    + "\":", "Motivo", JOptionPane.QUESTION_MESSAGE);
            if (motivo == null) {
                return null;
            }
            String error = Validacion.validarTexto(motivo, "El motivo",
                    MAX_Motivo);
            if (error == null) {
                return motivo.trim();
            }
            JOptionPane.showMessageDialog(padre, error, "Falta motivo",
                    JOptionPane.WARNING_MESSAGE);
        }
    }
    
    
}
