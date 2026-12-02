
package apretonv1.Clases;

import java.util.ArrayList;
import java.time.LocalDate;

/**
 * Venta realizada por el usuario.
 * Guarda los productos vendidos (detalles), el total y la ganancia.
 *
 * @author a_d_a_h
 */
public class Venta {

    /** ID de la venta en la BDD (se asigna al guardarla). */
    private Integer idVenta;
    /** Fecha de la venta. */
    private LocalDate fechaVenta;
    /** Total a cobrar. */
    private double totalVenta;
    /** Ganancia de la venta. */
    private double utilidades;
    /** Usuario que hizo la venta. */
    private Usuario usuario;
    /** Productos de la venta. */
    private ArrayList<DetalleVenta> detalles;

    /**
     * Crea una venta vacía con la fecha de hoy.
     *
     * @param usuario usuario que hace la venta
     */
    public Venta(Usuario usuario) {
        this.usuario = usuario;
        this.fechaVenta = LocalDate.now();
        this.totalVenta = 0;
        this.utilidades = 0;
        this.detalles = new ArrayList<>();
    }

    /**
     * Agrega un producto a la venta. Si el producto ya estaba, solo le suma
     * la cantidad en lugar de repetirlo. Después recalcula total y ganancia.
     *
     * @param detalle producto y cantidad a agregar
     */
    public void agregarDetalle(DetalleVenta detalle) {
        for (int i = 0; i < detalles.size(); i++) {
            DetalleVenta d = detalles.get(i);
            if (d.getProducto().getId_producto()
                    .equals(detalle.getProducto().getId_producto())) {
                detalles.set(i, new DetalleVenta(d.getProducto(),
                        d.getCantidad() + detalle.getCantidad(), d.getPrecio()));
                calcularTotal();
                calcularUtilidades();
                return;
            }
        }
        detalles.add(detalle);
        calcularTotal();
        calcularUtilidades();

    }

    /**
     * Suma los subtotales de todos los productos.
     *
     * @return total de la venta
     */
    public double calcularTotal() {
        double total = 0;
        for (DetalleVenta d : detalles) {
            total += d.getSubtotal();
        }
        totalVenta = total;
        return totalVenta;
    }

    /**
     * Calcula la ganancia: (precio venta - precio compra) por cantidad.
     *
     * @return ganancia total de la venta
     */
    public double calcularUtilidades() {
        double ganancia = 0;
        for (DetalleVenta d : detalles) {
            ganancia += (d.getPrecio() - d.getProducto().getPrecio_compra()) *
                    d.getCantidad();
        }
        utilidades = ganancia;
        return utilidades;
    }

    /**
     * Regresa el ID de la venta.
     *
     * @return ID de la venta, o null si aún no se guarda
     */
    public Integer getIdVenta() {
        return idVenta;
    }

    /**
     * Cambia el ID de la venta (se usa con el ID que genera la BDD).
     *
     * @param idVenta nuevo ID
     */
    public void setIdVenta(Integer idVenta) {
        this.idVenta = idVenta;
    }

    /**
     * Regresa la fecha de la venta.
     *
     * @return fecha de la venta
     */
    public LocalDate getFechaVenta() {
        return fechaVenta;
    }

    /**
     * Regresa el último total calculado.
     *
     * @return total de la venta
     */
    public double getTotalVenta() {
        return totalVenta;
    }

    /**
     * Regresa la última ganancia calculada.
     *
     * @return utilidades de la venta
     */
    public double getUtilidades() {
        return utilidades;
    }

    /**
     * Regresa el usuario que hizo la venta.
     *
     * @return usuario
     */
    public Usuario getUsuario() {
        return usuario;
    }

    /**
     * Regresa la lista de productos de la venta.
     *
     * @return detalles de la venta
     */
    public ArrayList<DetalleVenta> getDetalles() {
        return detalles;
    }
}
