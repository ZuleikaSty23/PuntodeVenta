import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Usuario usuario = new Usuario();
        boolean sesionActiva = false;
        boolean ejecutando = true;


        System.out.println("........................... ");



        while (ejecutando) {
            if (!sesionActiva) {
                //   Menu 1
                int opcion = Usuario.menuUsuario(sc);
                switch (opcion) {
                    case 1: // Registrar usuario
                        System.out.print("Nombre de usuario: ");
                        String nombre = sc.nextLine().trim();
                        System.out.print("Contraseña: ");
                        String pass = sc.nextLine().trim();
                        usuario.registrar(nombre, pass);
                        break;

                    case 2: // Iniciar sesión
                        System.out.print("Nombre de usuario: ");
                        String n = sc.nextLine().trim();
                        System.out.print("Contraeña: ");
                        String p = sc.nextLine().trim();
                        sesionActiva = usuario.iniciarSesion(n, p);
                        break;

                    case 3: // Salir
                        System.out.println(" ¡chaito!");
                        ejecutando = false;
                        break;

                    default:
                        System.out.println("Opción no válida.");
                }

            } else {
                //  Menu 2
                int opcion = Producto.menuProducto(sc);
                switch (opcion) {
                    case 1: // Agregar producto
                        Producto.agregarProducto(sc);
                        break;

                    case 2: // Eliminar producto
                        Producto.eliminarProducto(sc);
                        break;

                    case 3: // Comprar producto
                        Cesta.comprarProducto(sc);
                        break;

                    case 4: // Ver catálogo
                        Producto.mostrarCatalogo();
                        break;

                    case 5: // Ver carrito
                        Cesta.mostrarCarrito();
                        break;

                    case 6: // Generar factura
                        Factura.generarFactura(usuario.getNombre());
                        break;

                    case 7: // Cerrar sesión
                        sesionActiva = false;
                        System.out.println("Sesión cerrada.");
                        break;

                    default:
                        System.out.println("Opción no válida.");
                }
            }
        }

        sc.close();
    }
}
