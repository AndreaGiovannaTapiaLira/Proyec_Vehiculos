public class Vehiculo {
    // Atributos encapsulados.
    private String marca;
    private String modelo;
    private int anio;
    private double precio;

     // Variable static para contar vehículos.
    public static int totalVehiculos = 0;

    // Constructor vacío.
    public Vehiculo(){
        totalVehiculos++;
    }
    // Constructor con parámetros.
    public Vehiculo(String marca, String modelo, int anio, double precio) {
        this.marca = marca;
        this.modelo = modelo;
        this.anio = anio;
        this.precio = precio;
        totalVehiculos++;
    }
    // Métodos
    public void mostrarInfo() {
        System.out.println("\n--- DATOS DEL VEHÍCULO ---");
        System.out.println("Marca: " + this.marca);
        System.out.println("Modelo: " + this.modelo);
        System.out.println("Año: " + this.anio);
        System.out.println("Precio: $" + this.precio);
    }
}
