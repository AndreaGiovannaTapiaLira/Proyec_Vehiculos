public class Auto extends Vehiculo {

    // Atributos protected.
    protected int numeroPuertas;
    protected String tipoCombustible;

    // Constructor con parámetros
    public Auto(String marca, String modelo, int anio, double precio, int numeroPuertas, String tipoCombustible) {
        super(marca, modelo, anio, precio);
        this.numeroPuertas = numeroPuertas;
        this.tipoCombustible = tipoCombustible;
    }

    // Métodos específicos.
    public void tocarClaxon() {
        System.out.println("El auto " + getMarca() + " toca el claxon: ¡BEEP BEEP!");
    }
    public void mostrarPuertas() {
        System.out.println("Número de puertas: " + this.numeroPuertas);
    }

    // Getters y Setters.
    public int getNumeroPuertas() {
        return numeroPuertas;
    }
    public void setNumeroPuertas(int numeroPuertas) {
        this.numeroPuertas = numeroPuertas;
    }

    public String getTipoCombustible() {
        return tipoCombustible;
    }
    public void setTipoCombustible(String tipoCombustible) {
        this.tipoCombustible = tipoCombustible;
    }
}