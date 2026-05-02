import java.util.ArrayList;
import java.util.Scanner;

public class Cesta extends Producto {
    private static ArrayList<Producto> carrito = new ArrayList<>();
    private static ArrayList<Integer> cantidades = new ArrayList<>();

    public Cesta(String nombre, String desc, double precio) {
        super(nombre, desc, precio);
    }

    public static void comprarProducto(Scanner sc) {
        Producto.mostrarCatalogo();
        if (Producto.getCatalogo().isEmpty()) return;

        System.out.print("Ingrese el ID del producto a comprar: ");
        try {
            int id = Integer.parseInt(sc.nextLine().trim());
            Producto p = Producto.buscarPorId(id);

            if (p == null) {
                System.out.println("No se encontró producto con ID " + id);
                return;
            }
            if (p.getStock() <= 0) {
                System.out.println("Producto sin stock disponible.");
                return;
            }

            System.out.print("¿Cuántas unidades? (disponibles: " + p.getStock() + "): ");
            int cant = Integer.parseInt(sc.nextLine().trim());

            if (cant <= 0) {
                System.out.println("Cantidad inválida.");
                return;
            }
            if (cant > p.getStock()) {
                System.out.println("No hay suficiente stock: " + p.getStock());
                return;
            }

            int idX = buscarEnCarrito(p.getId());
            if (idX >= 0) {
                cantidades.set(idX, cantidades.get(idX) + cant);
            } else {
                carrito.add(p);
                cantidades.add(cant);
            }

            p.setStock(p.getStock() - cant);
            System.out.println(p.getNombreProducto() + " x" + cant + " agregado al carrito.");
        } catch (NumberFormatException e) {
            System.out.println("Entrada inválida.");
        }
    }

    private static int buscarEnCarrito(int id) {
        for (int i = 0; i < carrito.size(); i++) {
            if (carrito.get(i).getId() == id) return i;
        }
        return -1;
    }

    public static void mostrarCarrito() {
        if (carrito.isEmpty()) {
            System.out.println("El carrito está vacío.");
            return;
        }

        System.out.println("\n::::::::::: CARRITO DE COMPRAS ::::::::::::");
        double total = 0;
        for (int i = 0; i < carrito.size(); i++) {
            Producto p = carrito.get(i);
            int cant = cantidades.get(i);
            double sub = p.getPrecioUnitario() * cant;
            total += sub;
            System.out.println("_____________________________________");
            System.out.println("Producto : " + p.getNombreProducto());
            System.out.println("Cantidad : " + cant);
            System.out.println("Subtotal : $" + String.format("%.2f", sub));
        }
        System.out.println("_____________________________________");
        System.out.println("TOTAL    : $" + String.format("%.2f", total));
        System.out.println("_____________________________________");
    }

    public static ArrayList<Producto> getCarrito() { return carrito; }
    public static ArrayList<Integer> getCantidades() { return cantidades; }

    public static double calcularTotal() {
        double total = 0;
        for (int i = 0; i < carrito.size(); i++) {
            total += carrito.get(i).getPrecioUnitario() * cantidades.get(i);
        }
        return total;
    }

    public static int totalProductosComprados() {
        int total = 0;
        for (int c : cantidades) total += c;
        return total;
    }

    public static void vaciarCarrito() {
        carrito.clear();
        cantidades.clear();
    }
}