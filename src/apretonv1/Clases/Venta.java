
package apretonv1.Clases;

import java.util.ArrayList;
import java.time.LocalDate;

/**
 * Venta realizada por el usuario.
 * @author a_d_a_h
 */
public class Venta {
    
    private Integer idVenta;
    private LocalDate fechaVenta;
    private double totalVenta;
    private double utilidades;
    private Usuario usuario;
    private ArrayList<DetalleVenta> detalles;

    public Venta(Usuario usuario) {
        this.usuario = usuario;
        this.fechaVenta = LocalDate.now();
        this.totalVenta = 0;
        this.utilidades = 0;
        this.detalles = new ArrayList<>();
    }
    
    /* Si un producto ya se habia agregado para vendre y se le suma más (cantidad)
       el total se vuelve un solo resultado.
    */
    public void agregarDetalle(DetalleVenta detalle) {
        for (int i = 0; i < detalles.size(); i++) {
            DetalleVenta d = detalles.get(i);
            if (d.getProducto().getId_producto()
                    .equals(detalle.getProducto().getId_producto())) {
                detalles.set(i , new DetalleVenta(d.getProducto(),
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
    
    //Suma totales
    public double calcularTotal() {
        double total = 0;
        for (DetalleVenta d: detalles) {
            total += d.getSubtotal();
        }
        totalVenta = total;
        return totalVenta;
    }
    
    //Cálculo de ganancias (Precio venta - Precio compra)
    public double calcularUtilidades() {
        double ganancia = 0;
        for (DetalleVenta d: detalles) {
            ganancia += (d.getPrecio() - d.getProducto().getPrecio_compra()) *
               d.getCantidad();
        }
        utilidades = ganancia;
        return utilidades;
    }

    public Integer getIdVenta() {
        return idVenta;
    }
    
    public void setIdVenta (Integer idVenta) {
        this.idVenta = idVenta;
    }

    public LocalDate getFechaVenta() {
        return fechaVenta;
    }

    public double getTotalVenta() {
        return totalVenta;
    }

    public double getUtilidades() {
        return utilidades;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public ArrayList<DetalleVenta> getDetalles() {
        return detalles;
    } 
}
