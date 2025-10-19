package modelo;

public class ItemDeCompra {
    private final Producto producto;
    private final int cantidad;

    // EL CONSTRUCTOR CORRECTO (ESTO DEBE REEMPLAZAR LA LÍNEA QUE DA ERROR)
    public ItemDeCompra(Producto producto, int cantidad) {
        // Inicializa los atributos de la instancia con los valores pasados.
        this.producto = producto; 
        this.cantidad = cantidad; 
    }
    
    // ... el resto de la clase, como calcularSubtotal(), debe estar debajo.
    public double calcularSubtotal() {
        return producto.getCosto() * cantidad;
    }
    
    // Y los getters si los estás usando
    public Producto getProducto() {
        return producto;
    }

    public int getCantidad() {
        return cantidad;
    }
}