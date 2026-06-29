package modelo;

public class Producto {

    private String codigo;
    private String nombre;
    private Categoria categoria;
    private Proveedor proveedor;
    private double precio;
    private int stock;

    // Constructor vacío
    public Producto() {
    }

    // Constructor con parámetros
    public Producto(String codigo, String nombre, Categoria categoria,
                    Proveedor proveedor, double precio, int stock) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.categoria = categoria;
        this.proveedor = proveedor;
        this.precio = precio;
        this.stock = stock;
    }

    // Getters y Setters
    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    public Proveedor getProveedor() {
        return proveedor;
    }

    public void setProveedor(Proveedor proveedor) {
        this.proveedor = proveedor;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    // Métodos
    public void aumentarStock(int cantidad) {
        stock += cantidad;
    }

    public boolean disminuirStock(int cantidad) {
        if (cantidad <= stock) {
            stock -= cantidad;
            return true;
        }
        return false;
    }

    @Override
    public String toString() {
        return "Producto [Código=" + codigo +
                ", Nombre=" + nombre +
                ", Categoría=" + categoria.getNombre() +
                ", Proveedor=" + proveedor.getNombre() +
                ", Precio=S/ " + precio +
                ", Stock=" + stock + "]";
    }
}
