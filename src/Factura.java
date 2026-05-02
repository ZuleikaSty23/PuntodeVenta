public class Factura extends Cesta {
    private static double IVA = 0.16;

    public Factura(String nombre, String desc, double precio) {
        super(nombre, desc, precio);
    }

    public static void generarFactura(String nombreUsuario) {
        if (Cesta.getCarrito().isEmpty()) {
            System.out.println("No hay productos en el carrito para facturar.");
            return;
        }

        double total = Cesta.calcularTotal();
        double totalConIva = total + (total * IVA);
        int cantProductos = Cesta.totalProductosComprados();

        System.out.println("\n::::::::::: FACTURA ::::::::::");
        System.out.println("Cliente : " + nombreUsuario);
        System.out.println("_____________________________________");

        for (int i = 0; i < Cesta.getCarrito().size(); i++) {
            Producto p = Cesta.getCarrito().get(i);
            int cant = Cesta.getCantidades().get(i);
            double sub = p.getPrecioUnitario() * cant;
            System.out.println("Producto : " + p.getNombreProducto());
            System.out.println("Cantidad : " + cant);
            System.out.println("Subtotal : $" + String.format("%.2f", sub));
            System.out.println("_____________________________________");
        }

        System.out.println("Total productos :  " + cantProductos);
        System.out.println("Usuario         : " + nombreUsuario);
        System.out.println("Subtotal        : $" + String.format("%.2f", total));
        System.out.println("IVA (16%)       : $" + String.format("%.2f", total * IVA));
        System.out.println("TOTAL CON IVA   : $" + String.format("%.2f", totalConIva));
        System.out.println("_____________________________________");
        System.out.println("¡Gracias por su compra !");

        Cesta.vaciarCarrito();
    }
}