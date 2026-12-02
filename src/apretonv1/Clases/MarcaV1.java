
package apretonv1.Clases;

/**
 * Marca de un producto (tabla marca de la BDD).
 *
 * @author a_d_a_h
 */
public class MarcaV1 {

    /** ID de la marca en la BDD. */
    private Integer idMarca;
    /** Nombre de la marca. */
    private String nombre;

    /**
     * Crea una marca con su ID y nombre.
     *
     * @param idMarca ID de la marca
     * @param nombre nombre de la marca
     */
    public MarcaV1(Integer idMarca, String nombre) {
        this.idMarca = idMarca;
        this.nombre = nombre;
    }

    /**
     * Regresa el ID de la marca.
     *
     * @return ID de la marca
     */
    public Integer getIdMarca() {
        return idMarca;
    }

    /**
     * Cambia el ID de la marca.
     *
     * @param idMarca nuevo ID
     */
    public void setIdMarca(Integer idMarca) {
        this.idMarca = idMarca;
    }

    /**
     * Regresa el nombre de la marca.
     *
     * @return nombre de la marca
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Cambia el nombre de la marca.
     *
     * @param nombre nuevo nombre
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }


}
