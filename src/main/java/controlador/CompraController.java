// Archivo CompraController.java
package controlador;

import java.util.ArrayList;
import java.util.List;
import modelo.CarritoDeCompra; // Asegúrate de la importación
import modelo.DatosDeTarjeta; // Asegúrate de la importación
import modelo.Producto;     // Asegúrate de la importación
import modelo.Ticket;        // Asegúrate de la importación
import modelo.Transaccion;   // Asegúrate de la importación

public class CompraController {
    // 1. HACER PRIVADO EL CARRITO (O ESTAR SEGURO QUE ES PRIVADO)
    private final CarritoDeCompra carrito = new CarritoDeCompra(); 
    private final Transaccion transaccion = new Transaccion();

    public List<Producto> obtenerProductosDisponibles() {
        // Simulación de carga de productos
        List<Producto> productos = new ArrayList<>();
        productos.add(new Producto("Laptop", 1500.00));
        productos.add(new Producto("Mouse", 25.00));
        return productos;
    }

    public void agregarProductoACarrito(Producto p, int cantidad) {
        carrito.agregarItem(p, cantidad);
    }
    
    // 2. NUEVO MÉTODO PARA QUE LA VISTA OBTENGA EL TOTAL
    public double obtenerTotalCarrito() {
        return carrito.calcularTotal();
    }

    public DatosDeTarjeta simularValidacionTarjeta(String numeroTarjeta) {
        // Lógica de simulación para obtener Banco y Ciudad a partir del número
        return new DatosDeTarjeta(numeroTarjeta, "XYZ Bank", "Navojoa");
    }

    public String procesarPago(DatosDeTarjeta datosTarjeta) {
        double total = carrito.calcularTotal();
        boolean exito = transaccion.ejecutarPago(datosTarjeta, total);

        if (exito) {
            Ticket ticket = new Ticket(carrito, datosTarjeta, total);
            return ticket.generarTicket();
        } else {
            return "Pago Fallido.";
        }
    }
}