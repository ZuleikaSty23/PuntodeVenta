import java.util.Scanner;

    public class Usuario {
        protected String nombre;
        protected String contrasenia;
        protected boolean registrado;

        public Usuario() {
            this.nombre = "";
            this.contrasenia = "";
            this.registrado = false;
        }

        public boolean registrar(String nombre, String contrasenia) {
            if (nombre == null || nombre.trim().isEmpty()) {
                System.out.println("Escriba un nombre");
                return false;
            }
            if (contrasenia == null || contrasenia.length() < 3) {
                System.out.println("La contraseña debe tener al menos 3 caracteres.");
                return false;
            }
            this.nombre = nombre.trim();
            this.contrasenia = contrasenia;
            this.registrado = true;
            System.out.println(".........................");
            System.out.println(" Usuario " + this.nombre + " registrado correctamente.");
            System.out.println(".........................");
            return true;
        }

        public boolean iniciarSesion(String nombre, String contrasenia) {
            if (!registrado) {
                System.out.println(" No hay usuario registrado.");
                return false;
            }
            if (this.nombre.equals(nombre) && this.contrasenia.equals(contrasenia)) {
                System.out.println("Bienvenide, " + this.nombre + "!");
                return true;
            } else {
                System.out.println("Nombre o contraseña incorrectos.");
                return false;
            }
        }

        public String getNombre() {
            return nombre;
        }

        public boolean usuarioRegistrado() {
            return registrado;
        }

        public static int menuUsuario(Scanner sc) {

            System.out.println("   PUNTO DE VENTA     ");
            System.out.println("...........................");
            System.out.println("  1. Registrarse           ");
            System.out.println("  2. Iniciar Sesión        ");
            System.out.println("  3. Salir                 ");

            System.out.print("Opción: ");
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                return -1;
            }
        }
    }


