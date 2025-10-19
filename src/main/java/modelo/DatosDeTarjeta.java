package modelo;


public class DatosDeTarjeta {
    private final String numero;
    private final String bancoEmisor;
    private final String ciudad;

    // Constructor necesario para crear objetos
    public DatosDeTarjeta(String numero, String bancoEmisor, String ciudad) {
        this.numero = numero;
        this.bancoEmisor = bancoEmisor;
        this.ciudad = ciudad;
    }

    // *** EL MÉTODO REQUERIDO PARA SOLUCIONAR EL ERROR ***
    public String getNumero() {
        return numero;
    }
    
    // Estos también son necesarios para el ticket/vista
    public String getBancoEmisor() {
        return bancoEmisor;
    }

    public String getCiudad() {
        return ciudad;
    }
}