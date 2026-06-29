package modelo;

import java.time.LocalDate;

public class Movimiento {

    private LocalDate fecha;
    private Producto producto;
    private String tipoMovimiento;
    private int cantidad;

    // Constructor vacío
    public Movimiento() {
    }

    // Constructor con parámetros
    public Movimiento(LocalDate fecha, Producto producto, String tipoMovimiento, int cantidad) {
        this.fecha = fecha;
        this.producto = producto;
        this.tipoMovimiento = tipoMovimiento;
        this.cantidad = cantidad;
    }

    // Getters y Setters
    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public Producto getProducto() {
        return producto;
    }

    public void setProducto(Producto producto) {
        this.producto = producto;
    }

    public String getTipoMovimiento() {
        return tipoMovimiento;
    }

    public void setTipoMovimiento(String tipoMovimiento) {
        this.tipoMovimiento = tipoMovimiento;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    @Override
    public String toString() {
        return "Movimiento [Fecha=" + fecha +
                ", Producto=" + producto.getNombre() +
                ", Tipo=" + tipoMovimiento +
                ", Cantidad=" + cantidad + "]";
    }
}
