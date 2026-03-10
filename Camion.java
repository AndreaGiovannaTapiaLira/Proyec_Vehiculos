public class Camion extends Vehiculo {

    // Atributos protected.
    protected int capacidadCarga; // En kg.
    protected int numeroEjes;

    // Constructor con parámetros.
    public Camion(String marca, String modelo, int anio, double precio, int capacidadCarga, int numeroEjes) {
        super(marca, modelo, anio, precio);
        this.capacidadCarga = capacidadCarga;
        this.numeroEjes = numeroEjes;
    }
}