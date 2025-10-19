// Archivo Transaccion.java
package modelo;

public class Transaccion {
    public boolean ejecutarPago(DatosDeTarjeta tarjeta, double total) {
        // Ahora getNumero() funciona correctamente
        // Usamos substring para mostrar solo los últimos 4 dígitos.
        String ultimosDigitos = tarjeta.getNumero().substring(tarjeta.getNumero().length() - 4);

        System.out.println("Procesando pago de $" + total + " con tarjeta terminada en **" + ultimosDigitos);
        
        // Lógica de validación
        return true; // Éxito simulado
    }
    // ...
}