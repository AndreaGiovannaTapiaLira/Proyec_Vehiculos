public class Auto extends Vehiculo {

    // Atributos protected
    protected int numeroPuertas;
    protected String tipoCombustible;

    // Constructor con parámetros
    public Auto(String marca, String modelo, int anio, double precio, int numeroPuertas, String tipoCombustible) {
        super(marca, modelo, anio, precio);
        this.numeroPuertas = numeroPuertas;
        this.tipoCombustible = tipoCombustible;
    }
}
