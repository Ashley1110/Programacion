
package apretonv1.Clases;

/**
 *
 * @author a_d_a_h
 */
public class ProductoV1 implements Comparable<ProductoV1> {
    
    private Integer id_producto;
    private String nombre;
    private String descripcion;
    private String Foto;
    private Integer Stock_actual;
    private Integer Stock_minimo;
    private double precio_venta;
    private double precio_compra;
    private CategoriaV1 categoria;
    private MarcaV1 marca;
    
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

    public Integer getId_producto() {
        return id_producto;
    }

    public void setId_producto(Integer id_producto) {
        this.id_producto = id_producto;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getFoto() {
        return Foto;
    }

    public void setFoto(String Foto) {
        this.Foto = Foto;
    }

    public Integer getStock_actual() {
        return Stock_actual;
    }

    public void setStock_actual(Integer Stock_actual) {
        this.Stock_actual = Stock_actual;
    }

    public Integer getStock_minimo() {
        return Stock_minimo;
    }

    public void setStock_minimo(Integer Stock_minimo) {
        this.Stock_minimo = Stock_minimo;
    }

    public double getPrecio_venta() {
        return precio_venta;
    }

    public void setPrecio_venta(double precio_venta) {
        this.precio_venta = precio_venta;
    }

    public double getPrecio_compra() {
        return precio_compra;
    }

    public void setPrecio_compra(double precio_compra) {
        this.precio_compra = precio_compra;
    }

    public CategoriaV1 getCategoria() {
        return categoria;
    }

    public void setCategoria(CategoriaV1 categoria) {
        this.categoria = categoria;
    }

    public MarcaV1 getMarca() {
        return marca;
    }

    public void setMarca(MarcaV1 marca) {
        this.marca = marca;
    }
    
    /**
     * 
     * @param p
     * @return 
     */
    @Override
    public int compareTo(ProductoV1 p) {
        return Integer.compare(this.id_producto, p.getId_producto());
    }
    
    @Override
    public String toString() {
        return id_producto + " - " + nombre;
    }
    
    
}
