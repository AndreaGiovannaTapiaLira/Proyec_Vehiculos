import java.util.Scanner;
public class PedirDatos{
    private final Scanner sc;

    public PedirDatos(){
        this.sc = new Scanner(System.in);
    }
    public PedirDatos(Scanner sc){
        this.sc = sc;
    }

    // Método para textos o cadenas
    public String pedirCadena(String mensaje){
        while (true){
            System.out.println(mensaje + "");
            String cadenaTemporal = sc.nextLine().trim();
            if (!cadenaTemporal.isEmpty()){
                return cadenaTemporal;
            }
            System.out.println("¡ERROR! El campo no puede estar vacio...");
        }
    }

    // Método para números enteros
    public int pedirEntero(String mensaje){
        return pedirEntero(mensaje, 1, Integer.MAX_VALUE);
    }
    public int pedirEntero(String mensaje, int min, int max){
        while(true){
            System.out.println(mensaje + "");
            try{
                int numeroTemporal = Integer.parseInt(sc.nextLine().trim());
                if (numeroTemporal >= min && numeroTemporal <= max){
                    return numeroTemporal;
                }
                System.out.println("¡ERROR! El número debe estar entre " + min + " y " + max);
            }catch (NumberFormatException e){
                System.out.println("¡ERROR! Ingrese un número entero...");
            }
        }
    }

    // Método para números decimales
    public double pedirDecimal(String mensaje){
        return pedirDecimal(mensaje, 0.01, Double.MAX_VALUE);
    }
    public double pedirDecimal(String mensaje, double min, double max){
        while(true){
            System.err.println(mensaje + "");
            try{
                double numeroTemporal = Double.parseDouble(sc.nextLine().replace(",", ": "));
                if (numeroTemporal >= min && numeroTemporal <= max){
                    return numeroTemporal;
                }
                System.out.println("¡ERROR! El número debe estar entre " + min + " y " + max);
            }catch (NumberFormatException e){
                System.out.println("¡ERROR! Ingrese un número entero...");
            }
        }
    }
    // Método para capturar un solo carácter
    public char pedirChar(String mensaje) {
       while (true) {
        System.out.println(mensaje + "");
        String entrada = sc.nextLine().trim();
        if (entrada.length() == 1) {
            return entrada.charAt(0);
        }
        System.out.println("¡ERROR! Ingresa solo un carácter.");
      }
    }
    // Método para respuestas Booleanas
    public boolean pedirConfirmacion(String mensaje) {
       while (true) {
        System.out.println(mensaje + " (T/F): ");
        String entrada = sc.nextLine().trim().toUpperCase();
        if (entrada.equals("T")) {
            return true;
        } else if (entrada.equals("F")) {
            return false;
        }
        System.out.println("¡ERROR! Ingresa 'T' para sí o 'F' para no.");
      }
    }
}