package servicio;

import java.util.ArrayList;
import modelo.Producto;

public class InventarioService {

    private ArrayList<Producto> listaProductos;

    // Constructor
    public InventarioService() {
        listaProductos = new ArrayList<>();
    }

    // Registrar producto
    public void registrarProducto(Producto producto) {

        if (buscarProducto(producto.getCodigo()) == null) {
            listaProductos.add(producto);
            System.out.println("Producto registrado correctamente.");
        } else {
            System.out.println("Ya existe un producto con ese código.");
        }
    }

    // Buscar producto
    public Producto buscarProducto(String codigo) {

        for (Producto p : listaProductos) {

            if (p.getCodigo().equalsIgnoreCase(codigo)) {
                return p;
            }

        }

        return null;
    }

    // Eliminar producto
    public boolean eliminarProducto(String codigo) {

        Producto p = buscarProducto(codigo);

        if (p != null) {
            listaProductos.remove(p);
            return true;
        }

        return false;
    }

    // Listar productos
    public void listarProductos() {

        if (listaProductos.isEmpty()) {
            System.out.println("\nNo existen productos registrados.");
            return;
        }

        System.out.println("\n====== LISTA DE PRODUCTOS ======");

        for (Producto p : listaProductos) {
            System.out.println(p);
        }

    }

    // Modificar precio
    public boolean modificarPrecio(String codigo, double nuevoPrecio) {

        Producto p = buscarProducto(codigo);

        if (p != null) {
            p.setPrecio(nuevoPrecio);
            return true;
        }

        return false;
    }

    // Entrada de stock
    public boolean registrarEntrada(String codigo, int cantidad) {

        Producto p = buscarProducto(codigo);

        if (p != null) {
            p.aumentarStock(cantidad);
            return true;
        }

        return false;
    }

    // Salida de stock
    public boolean registrarSalida(String codigo, int cantidad) {

        Producto p = buscarProducto(codigo);

        if (p != null) {
            return p.disminuirStock(cantidad);
        }

        return false;
    }

    // Mostrar productos con poco stock
    public void productosAgotados() {

        System.out.println("\n====== PRODUCTOS CON STOCK BAJO ======");

        for (Producto p : listaProductos) {

            if (p.getStock() <= 5) {
                System.out.println(p);
            }

        }

    }

}