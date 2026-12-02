
package apretonv1.Clases;

/**
 * Producto del inventario con su stock, precios, categoría y marca.
 * Se compara por ID para poder guardarlo en el ABB.
 *
 * @author a_d_a_h
 */
public class ProductoV1 implements Comparable<ProductoV1> {

    /** ID del producto en la BDD. */
    private Integer id_producto;
    /** Nombre del producto. */
    private String nombre;
    /** Descripción corta del producto. */
    private String descripcion;
    /** Ruta de la foto del producto. */
    private String Foto;
    /** Piezas que hay ahorita. */
    private Integer Stock_actual;
    /** Piezas mínimas antes de avisar que hay que surtir. */
    private Integer Stock_minimo;
    /** Precio al que se vende. */
    private double precio_venta;
    /** Precio al que se compró. */
    private double precio_compra;
    /** Categoría del producto. */
    private CategoriaV1 categoria;
    /** Marca del producto. */
    private MarcaV1 marca;

    /**
     * Crea un producto con todos sus datos.
     *
     * @param id_Producto ID del producto
     * @param nombre nombre del producto
     * @param foto ruta de la foto
     * @param StockActual piezas disponibles
     * @param StockMinimo piezas mínimas
     * @param descripcion descripción del producto
     * @param precioVenta precio de venta
     * @param precioCompra precio de compra
     * @param categoria categoría del producto
     * @param marca marca del producto
     */
    public ProductoV1(int id_Producto, String nombre, String foto,
                      int StockActual, int StockMinimo, String descripcion,
                      double precioVenta, double precioCompra,
                      CategoriaV1 categoria, MarcaV1 marca) {
        this.id_producto = id_Producto;
        this.nombre = nombre;
        this.Foto = foto;
        this.Stock_actual = StockActual;
        this.Stock_minimo = StockMinimo;
        this.descripcion = descripcion;
        this.precio_venta = precioVenta;
        this.precio_compra = precioCompra;
        this.categoria = categoria;
        this.marca = marca;

    }

    /**
     * Regresa el ID del producto.
     *
     * @return ID del producto
     */
    public Integer getId_producto() {
        return id_producto;
    }

    /**
     * Cambia el ID del producto (se usa al recibir el ID que genera la BDD).
     *
     * @param id_producto nuevo ID
     */
    public void setId_producto(Integer id_producto) {
        this.id_producto = id_producto;
    }

    /**
     * Regresa el nombre del producto.
     *
     * @return nombre
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Cambia el nombre del producto.
     *
     * @param nombre nuevo nombre
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Regresa la descripción del producto.
     *
     * @return descripción
     */
    public String getDescripcion() {
        return descripcion;
    }

    /**
     * Cambia la descripción del producto.
     *
     * @param descripcion nueva descripción
     */
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    /**
     * Regresa la ruta de la foto.
     *
     * @return ruta de la foto
     */
    public String getFoto() {
        return Foto;
    }

    /**
     * Cambia la ruta de la foto.
     *
     * @param Foto nueva ruta
     */
    public void setFoto(String Foto) {
        this.Foto = Foto;
    }

    /**
     * Regresa las piezas disponibles.
     *
     * @return stock actual
     */
    public Integer getStock_actual() {
        return Stock_actual;
    }

    /**
     * Cambia las piezas disponibles.
     *
     * @param Stock_actual nuevo stock
     */
    public void setStock_actual(Integer Stock_actual) {
        this.Stock_actual = Stock_actual;
    }

    /**
     * Regresa el stock mínimo.
     *
     * @return stock mínimo
     */
    public Integer getStock_minimo() {
        return Stock_minimo;
    }

    /**
     * Cambia el stock mínimo.
     *
     * @param Stock_minimo nuevo stock mínimo
     */
    public void setStock_minimo(Integer Stock_minimo) {
        this.Stock_minimo = Stock_minimo;
    }

    /**
     * Regresa el precio de venta.
     *
     * @return precio de venta
     */
    public double getPrecio_venta() {
        return precio_venta;
    }

    /**
     * Cambia el precio de venta.
     *
     * @param precio_venta nuevo precio de venta
     */
    public void setPrecio_venta(double precio_venta) {
        this.precio_venta = precio_venta;
    }

    /**
     * Regresa el precio de compra.
     *
     * @return precio de compra
     */
    public double getPrecio_compra() {
        return precio_compra;
    }

    /**
     * Cambia el precio de compra.
     *
     * @param precio_compra nuevo precio de compra
     */
    public void setPrecio_compra(double precio_compra) {
        this.precio_compra = precio_compra;
    }

    /**
     * Regresa la categoría del producto.
     *
     * @return categoría
     */
    public CategoriaV1 getCategoria() {
        return categoria;
    }

    /**
     * Cambia la categoría del producto.
     *
     * @param categoria nueva categoría
     */
    public void setCategoria(CategoriaV1 categoria) {
        this.categoria = categoria;
    }

    /**
     * Regresa la marca del producto.
     *
     * @return marca
     */
    public MarcaV1 getMarca() {
        return marca;
    }

    /**
     * Cambia la marca del producto.
     *
     * @param marca nueva marca
     */
    public void setMarca(MarcaV1 marca) {
        this.marca = marca;
    }

    /**
     * Compara dos productos por su ID. Es lo que usa el ABB para acomodarlos.
     *
     * @param p producto con el que se compara
     * @return negativo si este ID es menor, 0 si son iguales, positivo si es
     *         mayor
     */
    @Override
    public int compareTo(ProductoV1 p) {
        return Integer.compare(this.id_producto, p.getId_producto());
    }

    /**
     * Muestra el producto como "ID - nombre".
     *
     * @return texto con ID y nombre
     */
    @Override
    public String toString() {
        return id_producto + " - " + nombre;
    }


}
