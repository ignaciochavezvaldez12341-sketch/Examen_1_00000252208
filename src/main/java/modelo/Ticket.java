package modelo;
public class Ticket {
    private final CarritoDeCompra carrito;
    private final DatosDeTarjeta tarjetaUsada;
    private final double totalPagado;

    public Ticket(CarritoDeCompra carrito, DatosDeTarjeta tarjeta, double total) {
        this.carrito = carrito;
        this.tarjetaUsada = tarjeta;
        this.totalPagado = total;
    }

    public String generarTicket() {
        StringBuilder sb = new StringBuilder();
        sb.append("--- TICKET DE PAGO ---\n");
        sb.append("Total: $").append(totalPagado).append("\n");
        sb.append("Productos: [Detalle del Carrito]\n");
        sb.append("Pago con Tarjeta: " + tarjetaUsada.getNumero().substring(15) + "\n");
        sb.append("Banco Emisor: ").append(tarjetaUsada.getBancoEmisor()).append("\n");
        sb.append("Ciudad: ").append(tarjetaUsada.getCiudad()).append("\n");
        sb.append("----------------------\n");
        return sb.toString();
    }
}