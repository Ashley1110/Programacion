package apretonv1.Clases;

/**
 * Detalles de una venta con producto, cantidad y precio.
 * @author a_d_a_h
 */
public class DetalleVenta {
    
    private ProductoV1 producto;
    private String nombre;
    private Integer cantidad;
    private double precio; //precioVenta

    public DetalleVenta(ProductoV1 producto, Integer cantidad, double precio) {
        this.producto = producto;
        this.cantidad = cantidad;
        this.precio = precio;
    }
    
    //Precio por cantidad
    public double getSubtotal() {
        return precio * cantidad;
    }

    public ProductoV1 getProducto() {
        return producto;
    }

    public Integer getCantidad() {
        return cantidad;
    }

    public double getPrecio() {
        return precio;
    }
}
