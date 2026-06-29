package principal;

import java.util.Scanner;

import modelo.Categoria;
import modelo.Producto;
import modelo.Proveedor;
import servicio.InventarioService;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        InventarioService inventario = new InventarioService();

        int opcion;

        do {

            System.out.println("\n======================================");
            System.out.println(" SISTEMA DE GESTIÓN DE INVENTARIO");
            System.out.println("======================================");
            System.out.println("1. Registrar producto");
            System.out.println("2. Listar productos");
            System.out.println("3. Buscar producto");
            System.out.println("4. Eliminar producto");
            System.out.println("5. Registrar entrada de stock");
            System.out.println("6. Registrar salida de stock");
            System.out.println("7. Modificar precio");
            System.out.println("8. Productos con stock bajo");
            System.out.println("9. Salir");
            System.out.print("Seleccione una opción: ");

            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {

            case 1:

                System.out.print("Código: ");
                String codigo = sc.nextLine();

                System.out.print("Nombre: ");
                String nombre = sc.nextLine();

                System.out.print("Categoría: ");
                String nomCategoria = sc.nextLine();

                System.out.print("Proveedor: ");
                String nomProveedor = sc.nextLine();

                System.out.print("Precio: ");
                double precio = sc.nextDouble();

                System.out.print("Stock: ");
                int stock = sc.nextInt();
                sc.nextLine();

                Categoria categoria = new Categoria(1, nomCategoria);
                Proveedor proveedor = new Proveedor(1, nomProveedor, "", "");

                Producto producto = new Producto(
                        codigo,
                        nombre,
                        categoria,
                        proveedor,
                        precio,
                        stock);

                inventario.registrarProducto(producto);

                break;

            case 2:

                inventario.listarProductos();

                break;

            case 3:

                System.out.print("Ingrese el código: ");
                codigo = sc.nextLine();

                Producto encontrado = inventario.buscarProducto(codigo);

                if (encontrado != null) {
                    System.out.println(encontrado);
                } else {
                    System.out.println("Producto no encontrado.");
                }

                break;

            case 4:

                System.out.print("Código a eliminar: ");
                codigo = sc.nextLine();

                if (inventario.eliminarProducto(codigo)) {
                    System.out.println("Producto eliminado.");
                } else {
                    System.out.println("Producto no existe.");
                }

                break;

            case 5:

                System.out.print("Código: ");
                codigo = sc.nextLine();

                System.out.print("Cantidad a ingresar: ");
                int entrada = sc.nextInt();
                sc.nextLine();

                if (inventario.registrarEntrada(codigo, entrada)) {
                    System.out.println("Stock actualizado.");
                } else {
                    System.out.println("Producto no encontrado.");
                }

                break;

            case 6:

                System.out.print("Código: ");
                codigo = sc.nextLine();

                System.out.print("Cantidad a retirar: ");
                int salida = sc.nextInt();
                sc.nextLine();

                if (inventario.registrarSalida(codigo, salida)) {
                    System.out.println("Salida registrada.");
                } else {
                    System.out.println("No hay suficiente stock o el producto no existe.");
                }

                break;

            case 7:

                System.out.print("Código: ");
                codigo = sc.nextLine();

                System.out.print("Nuevo precio: ");
                double nuevoPrecio = sc.nextDouble();
                sc.nextLine();

                if (inventario.modificarPrecio(codigo, nuevoPrecio)) {
                    System.out.println("Precio actualizado.");
                } else {
                    System.out.println("Producto no encontrado.");
                }

                break;

            case 8:

                inventario.productosAgotados();

                break;

            case 9:

                System.out.println("Gracias por utilizar el sistema.");

                break;

            default:

                System.out.println("Opción incorrecta.");

            }

        } while (opcion != 9);

        sc.close();

    }

}