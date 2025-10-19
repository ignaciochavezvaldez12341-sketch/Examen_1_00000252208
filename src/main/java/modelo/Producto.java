package modelo;

public class Producto {
    private final String nombre;
    private final double costo;

    // Constructor (Asegúrate de que este constructor esté presente)
    public Producto(String nombre, double costo) {
        this.nombre = nombre;
        this.costo = costo;
    }
    
    // CORRECCIÓN: Este método DEBE retornar el nombre.
    public String getNombre() {
        return nombre; // Debe retornar el atributo 'nombre'
    }
    
    // Y este DEBE retornar el costo.
    public double getCosto() {
        return costo; // Debe retornar el atributo 'costo'
    }
}