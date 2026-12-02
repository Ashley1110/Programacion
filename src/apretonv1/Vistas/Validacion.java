/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package apretonv1.Vistas;

import java.io.File;
import java.util.regex.Pattern;

/**
 *
 * @author hilce
 */
public class Validacion {
    private static final Pattern Clave = Pattern.compile("\\d{9}");
    private static final Pattern Entero = Pattern.compile("\\d{1,7}");
    private static final Pattern Precio = Pattern.compile("\\d{1,7}"
            + "(\\.\\d{1,2})?");
    private static final long tamMAX_Foto = 2L * 1024 * 1024;
    
    private Validacion() {
    }
    
    /**
     * @param texto clave capturada
     * @return error si no son exactamente 9 dígitos; null si es válida
     */
    public static String validarClave(String texto) {
        if (!Clave.matcher(texto.trim()).matches()) {
            return "La clave debe tener exactamente 9 dígitos numéricos.";
        }
        return null;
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
    
    /**
     * @param ruta ruta de la foto (vacía = sin foto)
     * @return error si el archivo no existe, no es jpg/png/gif o pesa más de
     * 2 MB; null si es válida
     */
    public static String validarFoto(String ruta) {
        if (ruta == null || ruta.isBlank()) {
            return null;
        }
        File archivo = new File(ruta);
        String nombre = archivo.getName().toLowerCase();
        if (!archivo.isFile()) {
            return "El archivo de la foto no existe.";
        }
        if (!nombre.matches(".+\\.(jpg|jpeg|png|gif)")) {
            return "La foto debe ser jpg, png o gif.";
        }
        if (archivo.length() > tamMAX_Foto) {
            return "La foto no puede pesar más de 2 MB.";
        }
        return null;
    }
    
    /**
     * @param texto número capturado
     * @param campo nombre del campo, para el mensaje
     * @return error si no es un entero de 0 a 9,999,999; null si es válido
     */
    public static String validarEntero(String texto, String campo) {
        if (!Entero.matcher(texto.trim()).matches()) {
            return campo + " debe ser un número entero mayor o igual a 0.";
        }
        return null;
    }
    
    /**
     * @param texto precio capturado
     * @param campo nombre del campo, para el mensaje
     * @return error si no es un número mayor a 0 con máximo 2 decimales;
     * null si es válido
     */
    public static String validarPrecio(String texto, String campo) {
        String limpio = texto.trim();
        if (!Precio.matcher(limpio).matches()
                || Double.parseDouble(limpio) <= 0) {
            return campo + " debe ser un número mayor a 0 (máximo 2 decimales).";
        }
        return null;
    }
}
