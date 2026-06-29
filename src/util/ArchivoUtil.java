package util;

import java.io.*;
import java.util.ArrayList;
import modelo.Producto;

public class ArchivoUtil {

    private static final String ARCHIVO = "productos.dat";

    // Guardar productos
    public static void guardar(ArrayList<Producto> productos) {

        try {

            ObjectOutputStream salida =
                    new ObjectOutputStream(new FileOutputStream(ARCHIVO));

            salida.writeObject(productos);

            salida.close();

        } catch (IOException e) {

            System.out.println("Error al guardar datos.");

        }

    }

    // Cargar productos
    @SuppressWarnings("unchecked")
    public static ArrayList<Producto> cargar() {

        ArrayList<Producto> productos = new ArrayList<>();

        try {

            ObjectInputStream entrada =
                    new ObjectInputStream(new FileInputStream(ARCHIVO));

            productos = (ArrayList<Producto>) entrada.readObject();

            entrada.close();

        } catch (Exception e) {

            // Si es la primera vez que ejecuta el programa,
            // simplemente devuelve una lista vacía.

        }

        return productos;

    }

}