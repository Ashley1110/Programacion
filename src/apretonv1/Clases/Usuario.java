
package apretonv1.Clases;

/**
 * Usuario que entra al sistema y hace ventas o elimina productos.
 *
 * @author a_d_a_h
 */
public class Usuario {

    /** ID del usuario en la BDD. */
    private Integer idUsuario;
    /** Nombre con el que inicia sesión. */
    private String nombreUsuario;
    /** Contraseña del usuario. */
    private String contraseña;

    /**
     * Crea un usuario con sus datos.
     *
     * @param idUsuario ID del usuario
     * @param nombreUsuario nombre para iniciar sesión
     * @param contraseña contraseña (puede ir en null si no se necesita)
     */
    public Usuario(Integer idUsuario, String nombreUsuario, String contraseña) {
        this.idUsuario = idUsuario;
        this.nombreUsuario = nombreUsuario;
        this.contraseña = contraseña;
    }

    /**
     * Regresa el ID del usuario.
     *
     * @return ID del usuario
     */
    public Integer getIdUsuario() {
        return idUsuario;
    }

    /**
     * Cambia el ID del usuario.
     *
     * @param idUsuario nuevo ID
     */
    public void setIdUsuario(Integer idUsuario) {
        this.idUsuario = idUsuario;
    }

    /**
     * Regresa el nombre de usuario.
     *
     * @return nombre de usuario
     */
    public String getNombreUsuario() {
        return nombreUsuario;
    }

    /**
     * Cambia el nombre de usuario.
     *
     * @param nombreUsuario nuevo nombre de usuario
     */
    public void setNombreUsuario(String nombreUsuario) {
        this.nombreUsuario = nombreUsuario;
    }

    /**
     * Regresa la contraseña.
     *
     * @return contraseña del usuario
     */
    public String getContraseña() {
        return contraseña;
    }

    /**
     * Cambia la contraseña.
     *
     * @param contraseña nueva contraseña
     */
    public void setContraseña(String contraseña) {
        this.contraseña = contraseña;
    }

}
