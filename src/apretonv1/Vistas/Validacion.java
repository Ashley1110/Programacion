package apretonv1.Vistas;

import apretonv1.Clases.CategoriaV1;
import apretonv1.Clases.MarcaV1;
import java.math.BigDecimal;

/**
 * Validación de datos que el usuario escribe para los formularios del programa
 * @author hilce
 */
public class Validacion {

    public static final int USUARIO_MIN = 4;
    public static final int USUARIO_MAX = 20;
    public static final int CONTRASENA_MIN = 8;
    public static final int CONTRASENA_MAX = 25;

    public static final int NOMBRE_PRODUCTO_MAX = 50;
    public static final int DESCRIPCION_MAX = 100;
    public static final BigDecimal PRECIO_MAX = new BigDecimal("9999.99");

    public static final int MOTIVO_MIN = 15;
    public static final int MOTIVO_MAX = 100;

    private Validacion() {
        // solo métodos estáticos, no se crean objetos
    }

    // Usuarios
    public static String validarNombreUsuario(String nombreUsuario) {
        if (estaVacio(nombreUsuario)) {
            return "Nombre de usuario obligatorio.";
        }
        if (nombreUsuario.length() < USUARIO_MIN
                || nombreUsuario.length() > USUARIO_MAX) {
            return "El nombre de usuario debe tener entre " + USUARIO_MIN
                    + " y " + USUARIO_MAX + " caracteres.";
        }
        if (nombreUsuario.contains(" ")) {
            return "El nombre de usuario no puede tener espacios.";
        }
        if (!Character.isLetter(nombreUsuario.charAt(0))) {
            return "El nombre de usuario debe empezar con una letra.";
        }
        if (!nombreUsuario.matches("[A-Za-z0-9._]+")) {
            return "El nombre de usuario solo puede tener letras sin acento, "
                    + "números, puntos (.) y guiones bajos (_).";
        }
        return null;
    }

    public static String validarContrasena(String contrasena) {
        if (contrasena == null || contrasena.isEmpty()) {
            return "La contraseña es obligatoria.";
        }
        if (contrasena.length() < CONTRASENA_MIN
                || contrasena.length() > CONTRASENA_MAX) {
            return "La contraseña debe tener entre " + CONTRASENA_MIN
                    + " y " + CONTRASENA_MAX + " caracteres.";
        }
        if (contrasena.contains(" ")) {
            return "La contraseña no puede tener espacios.";
        }
        if (!contrasena.matches(".*[A-ZÁÉÍÓÚÑ].*")) {
            return "La contraseña debe tener al menos una letra mayúscula.";
        }
        if (!contrasena.matches(".*[a-záéíóúñ].*")) {
            return "La contraseña debe tener al menos una letra minúscula.";
        }
        if (!contrasena.matches(".*[0-9].*")) {
            return "La contraseña debe tener al menos un número.";
        }
        return null;
    }

    public static String validarNuevoUsuario(String nombreUsuario,
            String contrasena, String confirmacion) {
        String error = validarNombreUsuario(nombreUsuario);
        if (error != null) {
            return error;
        }
        error = validarContrasena(contrasena);
        if (error != null) {
            return error;
        }
        if (!contrasena.equals(confirmacion)) {
            return "Las contraseñas no coinciden.";
        }
        return null;
    }

    // Productos
    public static String validarProducto(String nombre, String descripcion,
            String precioCompra, String precioVenta,
            String stockActual, String stockMinimo,
            CategoriaV1 categoria, MarcaV1 marca) {

        // Nombre
        if (estaVacio(nombre)) {
            return "El nombre del producto es obligatorio.";
        }
        if (nombre.trim().length() > NOMBRE_PRODUCTO_MAX) {
            return "El nombre del producto puede tener máximo "
                    + NOMBRE_PRODUCTO_MAX + " caracteres.";
        }

        // Descripción (opcional)
        if (descripcion != null && descripcion.trim().length() > DESCRIPCION_MAX) {
            return "La descripción puede tener máximo "
                    + DESCRIPCION_MAX + " caracteres.";
        }

        // Categoría y marca
        if (categoria == null) {
            return "Selecciona una categoría.";
        }
        if (marca == null) {
            return "Selecciona una marca.";
        }

        // Precios
        String error = validarPrecioCompra(precioCompra);
        if (error != null) {
            return error;
        }
        error = validarPrecioVenta(precioVenta);
        if (error != null) {
            return error;
        }
        BigDecimal compra = new BigDecimal(precioCompra.trim());
        BigDecimal venta = new BigDecimal(precioVenta.trim());
        if (venta.compareTo(compra) < 0) {
            return "El precio de venta no puede ser menor que el precio de compra.";
        }

        // Stock
        error = validarStockActual(stockActual);
        if (error != null) {
            return error;
        }
        error = validarStockMinimo(stockMinimo);
        if (error != null) {
            return error;
        }
        return null;
    }

    private static String validarPrecioCompra(String texto) {
        if (estaVacio(texto)) {
            return "El precio de compra es obligatorio.";
        }
        BigDecimal valor;
        try {
            valor = new BigDecimal(texto.trim());
        } catch (NumberFormatException e) {
            return "El precio de compra debe ser un número (ejemplo 120.50).";
        }
        if (valor.compareTo(BigDecimal.ZERO) <= 0) {
            return "El precio de compra debe ser mayor a 0.";
        }
        if (valor.compareTo(PRECIO_MAX) > 0) {
            return "El precio de compra no puede ser mayor a " + PRECIO_MAX + ".";
        }
        return null;
    }

    private static String validarPrecioVenta(String texto) {
        if (estaVacio(texto)) {
            return "El precio de venta es obligatorio.";
        }
        BigDecimal valor;
        try {
            valor = new BigDecimal(texto.trim());
        } catch (NumberFormatException e) {
            return "El precio de venta debe ser un número (ejemplo 120.50).";
        }
        if (valor.compareTo(BigDecimal.ZERO) <= 0) {
            return "El precio de venta debe ser mayor a 0.";
        }
        if (valor.compareTo(PRECIO_MAX) > 0) {
            return "El precio de venta no puede ser mayor a " + PRECIO_MAX + ".";
        }
        return null;
    }

    private static String validarStockActual(String texto) {
        if (estaVacio(texto)) {
            return "El stock actual es obligatorio.";
        }
        int valor;
        try {
            valor = Integer.parseInt(texto.trim());
        } catch (NumberFormatException e) {
            return "El stock actual debe ser un número entero.";
        }
        if (valor < 0) {
            return "El stock actual no puede ser negativo.";
        }
        return null;
    }

    private static String validarStockMinimo(String texto) {
        if (estaVacio(texto)) {
            return "El stock mínimo es obligatorio.";
        }
        int valor;
        try {
            valor = Integer.parseInt(texto.trim());
        } catch (NumberFormatException e) {
            return "El stock mínimo debe ser un número entero.";
        }
        if (valor < 0) {
            return "El stock mínimo no puede ser negativo.";
        }
        return null;
    }

    // Bitácora de eliminación

    public static String validarMotivoEliminacion(String motivo, int MOTIVO_MAX) {
        if (estaVacio(motivo)) {
            return "Escribe el motivo de la eliminación.";
        }
        if (motivo.trim().length() < MOTIVO_MIN) {
            return "El motivo debe tener al menos " + MOTIVO_MIN + " caracteres.";
        }
        if (motivo.trim().length() > MOTIVO_MAX) {
            return "El motivo puede tener máximo " + MOTIVO_MAX + " caracteres.";
        }
        return null;
    }

    // Método para verificar si un campo está vacío.

    public static boolean estaVacio(String texto) {
        return texto == null || texto.trim().isEmpty();
    }
}
