package modelo;

// Archivo CarritoDeCompra.java
import java.util.ArrayList;
import java.util.List;

public class CarritoDeCompra {
    private final List<ItemDeCompra> items = new ArrayList<>();

    public void agregarItem(Producto p, int cantidad) {
        // Lógica para agregar o actualizar item
        items.add(new ItemDeCompra(p, cantidad));
    }

    public double calcularTotal() {
        return items.stream().mapToDouble(ItemDeCompra::calcularSubtotal).sum();
    }
    // ... otros métodos
}