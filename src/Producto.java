import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class Producto extends Usuario {
    private String nombreProducto;
    private String descripcion;
    private double precioUnitario;
    private int id;
    private int stock;

    private static ArrayList<Producto> catalogo = new ArrayList<>();
    private static int contadorId = 1;

    public Producto(String nombre, String descripcion, double precio) {
        this.nombreProducto = nombre;
        this.descripcion = descripcion;
        this.precioUnitario = precio;
        this.id = contadorId++;
        Random rand = new Random();
        this.stock = rand.nextInt(10) + 1;
    }

    // Agregar producto al catálogo
    public static void agregarProducto(Scanner sc) {
        System.out.println("\n:::::::::::::::::: Agregar Producto ::::::::::::::");
        System.out.print("Nombre del producto: ");
        String nombre = sc.nextLine().trim();
        System.out.print("Descripción: ");
        String desc = sc.nextLine().trim();
        System.out.print("Precio unitario: ");
        double precio = 0;
        try {
            precio = Double.parseDouble(sc.nextLine().trim());
            if (precio <= 0) {
                System.out.println("El precio debe ser mayor a 0.");
                return;
            }
        } catch (NumberFormatException e) {
            System.out.println("Precio inválido.");
            return;
        }
        Producto p = new Producto(nombre, desc, precio);
        catalogo.add(p);
        System.out.println("Producto agregado ID: " + p.getId() + " , Stock: " + p.getStock());
    }

    // Eliminar producto
    public static void eliminarProducto(Scanner sc) {
        if (catalogo.isEmpty()) {
            System.out.println("No hay productos en el catálogo.");
            return;
        }
        mostrarCatalogo();
        System.out.print("Ingrese el ID del producto a eliminar: ");
        try {
            int id = Integer.parseInt(sc.nextLine().trim());
            Producto encontrado = buscarPorId(id);
            if (encontrado != null) {
                catalogo.remove(encontrado);
                System.out.println("Producto '" + encontrado.getNombreProducto() + "' eliminado.");
            } else {
                System.out.println("No se encontró producto con ID " + id);
            }
        } catch (NumberFormatException e) {
            System.out.println("ID inválido.");
        }
    }

    // Mostrar catálogo (formato simple)
    public static void mostrarCatalogo() {
        if (catalogo.isEmpty()) {
            System.out.println("El catálogo está vacío.");
            return;
        }
        System.out.println("\n::::::::: CATÁLOGO DE PRODUCTOS ::::::::::::");
        for (Producto p : catalogo) {
            System.out.println("_____________________________________");
            System.out.println("ID      : " + p.getId());
            System.out.println("Nombre  : " + p.getNombreProducto());
            System.out.println("Desc    : " + p.getDescripcion());
            System.out.println("Precio  : $" + String.format("%.2f", p.getPrecioUnitario()));
            System.out.println("Stock   : " + p.getStock());
        }
        System.out.println("_____________________________________");
    }

    public static Producto buscarPorId(int id) {
        for (Producto p : catalogo) {
            if (p.getId() == id) return p;
        }
        return null;
    }

    public static int menuProducto(Scanner sc) {
        System.out.println("::::::::::     MENÚ PRODUCTOS  ::::::::::::");
        System.out.println("  1. Agregar producto      ");
        System.out.println("  2. Eliminar producto     ");
        System.out.println("  3. Comprar producto      ");
        System.out.println("  4. Ver catálogo          ");
        System.out.println("  5. Ver carrito           ");
        System.out.println("  6. Ver factura           ");
        System.out.println("  7. Cerrar sesión         ");
        System.out.println("_____________________________________");
        System.out.print("Opción: ");
        try {
            return Integer.parseInt(sc.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    public static ArrayList<Producto> getCatalogo() { return catalogo; }
    public String getNombreProducto() { return nombreProducto; }
    public String getDescripcion() { return descripcion; }
    public double getPrecioUnitario() { return precioUnitario; }
    public int getId() { return id; }
    public int getStock() { return stock; }
    public void setStock(int stock) { this.stock = stock; }
}