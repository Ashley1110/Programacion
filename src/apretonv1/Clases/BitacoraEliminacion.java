package apretonv1.Clases;

import java.time.LocalDate;

/**
 * Registra en bitácora el producto eliminado, el usuario y cuándo.
 *
 * @author a_d_a_h
 */
public class BitacoraEliminacion {

    /** ID del registro en la bitácora. */
    private Integer idBitacora;
    /** ID del producto que se eliminó. */
    private Integer idProducto;
    /** ID del usuario que lo eliminó. */
    private Integer idUsuario;
    /** Nombre del producto (se guarda porque el producto ya no existe). */
    private String nombreProducto;
    /** Motivo que dio el usuario para eliminarlo. */
    private String motivoEliminacion;
    /** Fecha en que se eliminó. */
    private LocalDate fechaEliminacion;

    /**
     * Crea un registro de bitácora con todos sus datos.
     *
     * @param idBitacora ID del registro (null si todavía no está en la BDD)
     * @param idProducto ID del producto eliminado
     * @param idUsuario ID del usuario que eliminó
     * @param nombreProducto nombre del producto eliminado
     * @param motivo_eliminacion motivo de la eliminación
     * @param fechaEliminacion fecha de la eliminación
     */
    public BitacoraEliminacion(Integer idBitacora, Integer idProducto,
                               Integer idUsuario, String nombreProducto,
                               String motivo_eliminacion,
                               LocalDate fechaEliminacion) {
        this.idBitacora = idBitacora;
        this.idProducto = idProducto;
        this.idUsuario = idUsuario;
        this.nombreProducto = nombreProducto;
        this.motivoEliminacion = motivo_eliminacion;
        this.fechaEliminacion = fechaEliminacion;
    }

    /**
     * Regresa el ID del registro.
     *
     * @return ID de la bitácora
     */
    public Integer getIdBitacora() {
        return idBitacora;
    }

    /**
     * Regresa el ID del producto eliminado.
     *
     * @return ID del producto
     */
    public Integer getIdProducto() {
        return idProducto;
    }

    /**
     * Regresa el ID del usuario que eliminó.
     *
     * @return ID del usuario
     */
    public Integer getIdUsuario() {
        return idUsuario;
    }

    /**
     * Regresa el nombre del producto eliminado.
     *
     * @return nombre del producto
     */
    public String getNombreProducto() {
        return nombreProducto;
    }

    /**
     * Regresa el motivo de la eliminación.
     *
     * @return motivo
     */
    public String getMotivoEliminacion() {
        return motivoEliminacion;
    }

    /**
     * Regresa la fecha de la eliminación.
     *
     * @return fecha de eliminación
     */
    public LocalDate getFechaEliminacion() {
        return fechaEliminacion;
    }
}
