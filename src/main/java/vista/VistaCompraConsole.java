package vista;

// Archivo VistaCompraConsole.java
import controlador.CompraController;
import java.util.List;
import java.util.Scanner;
import modelo.DatosDeTarjeta;
import modelo.Producto;

public class VistaCompraConsole {
    private final CompraController controller = new CompraController();
    private final Scanner scanner = new Scanner(System.in);
    
    public void iniciar() {
        // Nota: Se elimina el try-with-resources aquí para evitar cerrar System.in
        // hasta el final, o se coloca el scanner dentro del main. 
        // Dejamos el cierre explícito al final.
        try (scanner) {
            // Nota: Se elimina el try-with-resources aquí para evitar cerrar System.in
            // hasta el final, o se coloca el scanner dentro del main.
            // Dejamos el cierre explícito al final.
            
            List<Producto> disponibles = controller.obtenerProductosDisponibles();
            System.out.println("--- LISTA DE PRODUCTOS ---");
            for (int i = 0; i < disponibles.size(); i++) {
                System.out.println(i + ": " + disponibles.get(i).getNombre() + " - $" + disponibles.get(i).getCosto());
            }   // Simulación de selección múltiple (Coherencia: Selección de producto y cantidad)
            while (true) {
                System.out.println("\nSeleccione ID de producto y cantidad (ej: 0,1) o 'pagar':");
                String input = scanner.nextLine();
                if (input.equalsIgnoreCase("pagar")) break;
                
                try {
                    String[] partes = input.split(",");
                    int id = Integer.parseInt(partes[0].trim());
                    int cantidad = Integer.parseInt(partes[1].trim());
                    Producto p = disponibles.get(id);
                    controller.agregarProductoACarrito(p, cantidad);
                    
                    // CORRECCIÓN: Usar el método del controlador para obtener el total
                    System.out.println("Agregado. Total actual: $" + controller.obtenerTotalCarrito());
                    
                } catch (ArrayIndexOutOfBoundsException | NumberFormatException e) {
                    System.out.println("Entrada inválida. Formato esperado: ID,CANTIDAD");
                } catch (IndexOutOfBoundsException e) {
                    System.out.println("ID de producto no válido.");
                }
            }   // Proceso de Pago
            System.out.println("\n--- INICIANDO PAGO ---");
            System.out.print("Ingrese número de tarjeta (16 dígitos): ");
            String numTarjeta = scanner.nextLine();
            // Coherencia: Mostrar datos de la tarjeta
            DatosDeTarjeta datosTarjeta = controller.simularValidacionTarjeta(numTarjeta);
            // Mejorar el substring para evitar IndexOutOfBounds si la tarjeta es corta
            String ultimos4 = numTarjeta.length() >= 4 ? numTarjeta.substring(numTarjeta.length() - 4) : "####";
            System.out.println("Datos de Tarjeta: Banco: " + datosTarjeta.getBancoEmisor() + ", Ciudad: " + datosTarjeta.getCiudad() + ", Tarjeta: *" + ultimos4);
            System.out.println("Presione ENTER para PAGAR...");
            scanner.nextLine();
            // Coherencia: Mostrar ticket de pago
            String ticket = controller.procesarPago(datosTarjeta);
            System.out.println("\n--- TICKET GENERADO ---");
            System.out.println(ticket);
            // El scanner debe cerrarse. Ya que es un atributo de instancia, lo cerramos explícitamente.
        }
    }
    
    public static void main(String[] args) {
        new VistaCompraConsole().iniciar();
    }
}