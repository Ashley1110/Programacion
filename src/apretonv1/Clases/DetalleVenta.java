package apretonv1.Clases;

/**
 * Detalles de una venta con producto, cantidad y precio.
 *
 * @author a_d_a_h
 */
public class DetalleVenta {

    /** Producto que se vende. */
    private ProductoV1 producto;
    /** Nombre del producto (no se usa todavía). */
    private String nombre;
    /** Cuántas piezas se venden. */
    private Integer cantidad;
    /** Precio de venta por pieza. */
    private double precio; //precioVenta

    /**
     * Crea un renglón de la venta.
     *
     * @param producto producto que se vende
     * @param cantidad piezas vendidas
     * @param precio precio de venta por pieza
     */
    public DetalleVenta(ProductoV1 producto, Integer cantidad, double precio) {
        this.producto = producto;
        this.cantidad = cantidad;
        this.precio = precio;
    }

    /**
     * Calcula el subtotal: precio por cantidad.
     *
     * @return subtotal del renglón
     */
    public double getSubtotal() {
        return precio * cantidad;
    }

    /**
     * Regresa el producto vendido.
     *
     * @return producto
     */
    public ProductoV1 getProducto() {
        return producto;
    }

    /**
     * Regresa la cantidad vendida.
     *
     * @return cantidad de piezas
     */
    public Integer getCantidad() {
        return cantidad;
    }

    /**
     * Regresa el precio por pieza.
     *
     * @return precio de venta
     */
    public double getPrecio() {
        return precio;
    }
}
