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

    // Métodos específicos.
    public void cargarMercancia() {
        System.out.println("El camión " + getMarca() + " está cargando mercancía correctamente.");
    }
    public void mostrarCapacidad() {
        System.out.println("Capacidad de carga: " + this.capacidadCarga + " kg.");
    }

    // Getters y Setters.
    public int getCapacidaddeCarga() {
        return capacidadCarga;
    }
    public void setCapacidaddeCarga(int capacidadCarga) {
        this.capacidadCarga = capacidadCarga;
    }

    public int getNumerodeEjes() {
        return numeroEjes;
    }
    public void setNumerodeEjes(int numeroEjes) {
        this.numeroEjes = numeroEjes;
    }
}