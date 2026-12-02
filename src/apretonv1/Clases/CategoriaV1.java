
package apretonv1.Clases;

/**
 * Categoría a la que pertenece un producto (tabla categoria de la BDD).
 *
 * @author a_d_a_h
 */
public class CategoriaV1 {

    /** ID de la categoría en la BDD. */
    private Integer idCategoria;
    /** Nombre de la categoría. */
    private String nombre;

    /**
     * Crea una categoría con su ID y nombre.
     *
     * @param idCategoria ID de la categoría
     * @param nombre nombre de la categoría
     */
    public CategoriaV1(Integer idCategoria, String nombre) {
        this.idCategoria = idCategoria;
        this.nombre = nombre;
    }

    /**
     * Regresa el ID de la categoría.
     *
     * @return ID de la categoría
     */
    public Integer getIdCategoria() {
        return idCategoria;
    }

    /**
     * Cambia el ID de la categoría.
     *
     * @param idCategoria nuevo ID
     */
    public void setIdCategoria(int idCategoria) {
        this.idCategoria = idCategoria;
    }

    /**
     * Regresa el nombre de la categoría.
     *
     * @return nombre de la categoría
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Cambia el nombre de la categoría.
     *
     * @param nombre nuevo nombre
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Regresa solo el nombre, así se ve bien en combos y listas.
     *
     * @return nombre de la categoría
     */
    @Override
    public String toString() {
        return nombre;
    }
}
