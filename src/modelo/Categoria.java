package modelo;

public class Categoria implements java.io.Serializable {

    private int idCategoria;
    private String nombre;

    // Constructor vacío
    public Categoria() {
    }

    // Constructor con parámetros
    public Categoria(int idCategoria, String nombre) {
        this.idCategoria = idCategoria;
        this.nombre = nombre;
    }

    // Getters y Setters
    public int getIdCategoria() {
        return idCategoria;
    }

    public void setIdCategoria(int idCategoria) {
        this.idCategoria = idCategoria;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    // Método para mostrar la categoría
    @Override
    public String toString() {
        return "Categoria [ID=" + idCategoria +
               ", Nombre=" + nombre + "]";
    }
}
