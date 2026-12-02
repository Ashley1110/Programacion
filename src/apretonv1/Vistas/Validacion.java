/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package apretonv1.Vistas;

/**
 *
 * @author hilce
 */
public class Validacion {
    
    private Validacion() {
    }
    
    
    /**
     * @param texto texto capturado
     * @param campo nombre del campo, para el mensaje
     * @param maximo longitud máxima permitida
     * @return error si está vacío o es muy largo; null si es válido
     */
    public static String validarTexto(String texto, String campo, int maximo) {
        String limpio = texto.trim();
        if (limpio.isEmpty()) {
            return campo + " es obligatorio.";
        }
        if (limpio.length() > maximo) {
            return campo + " no puede pasar de " + maximo + " caracteres.";
        }
        return null;
    }

}
