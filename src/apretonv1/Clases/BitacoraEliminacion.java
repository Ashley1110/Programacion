package apretonv1.Clases;

import java.time.LocalDate;

/**
 * Registra en bitácora el producto eliminado, el usuario y cuándo.
 * @author a_d_a_h
 */
public class BitacoraEliminacion {
    
    private Integer idBitacora;
    private Integer idProducto;
    private Integer idUsuario;
    private String nombreProdcuto;
    private LocalDate fechaEliminacion;

    public BitacoraEliminacion(Integer idBitacora, Integer idProducto, 
                               Integer idUsuario, String nombreProdcuto,
                               LocalDate fechaEliminacion) {
        this.idBitacora = idBitacora;
        this.idProducto = idProducto;
        this.idUsuario = idUsuario;
        this.nombreProdcuto = nombreProdcuto;
        this.fechaEliminacion = fechaEliminacion;
    }

    public Integer getIdBitacora() {
        return idBitacora;
    }

    public Integer getIdProducto() {
        return idProducto;
    }

    public Integer getIdUsuario() {
        return idUsuario;
    }

    public String getNombreProdcuto() {
        return nombreProdcuto;
    }

    public LocalDate getFechaEliminacion() {
        return fechaEliminacion;
    }
}
