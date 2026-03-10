public class Vehiculo {

    // Atributos encapsulados.
    private String marca;
    private String modelo;
    private int anio;
    private double precio;

    // Variable static para contar vehículos.
    public static int totalVehiculos = 0;

    // Constructor vacío.
    public Vehiculo() {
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

    // Métodos.
    public void mostrarInfo() {
        System.out.println("\n--- DATOS DEL VEHÍCULO ---");
        System.out.println("Marca: " + this.marca);
        System.out.println("Modelo: " + this.modelo);
        System.out.println("Año: " + this.anio);
        System.out.println("Precio: $" + this.precio);
    }
    public void encender() {
        System.out.println("\nEl vehículo " + this.marca + " ha sido encendido correctamente.");
    }
    public void aplicarDescuento() {
        this.precio *= 0.9;
        System.out.println("¡Descuento del 10% aplicado! Nuevo precio: $" + this.precio);
    }

    // Getters y Setters.
    public String getMarca() {
        return marca;
    }
    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }
    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public int getAnio() {
        return anio;
    }
    public void setAnio(int anio) {
        this.anio = anio;
    }

    public double getPrecio() {
        return precio;
    }
    public void setPrecio(double precio) {
        this.precio = precio;
    }
}