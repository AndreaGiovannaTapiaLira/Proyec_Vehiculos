public class Main {
    public static void main(String [] args) {

        // Crear objeto de la clase PedirDatos.
        PedirDatos pd = new PedirDatos();
        int opcion;

        do {
            // Menú principal.
            System.out.println("--- SISTEMA DE VEHÍCULOS ---");
            System.out.println("===============================");
            System.out.println("1. Crear Auto.");
            System.out.println("2. Crear Camión.");
            System.out.println("3. Mostrar total de vehículos.");
            System.out.println("4. Salir.");
            System.out.println("===============================");

            // Pedir opción con rango válido
            opcion = pd.pedirEntero("Seleccione una opción del menú: ", 1, 4);

            switch (opcion) {
                case 1:
                    // Crear Auto usando métodos de PedirDatos.
                    System.out.println("\n--- REGISTRO DE AUTO ---");
                    String marcaAuto = pd.pedirCadena("Ingrese la marca del auto: ");
                    String modeloAuto = pd.pedirCadena("Ingrese el modelo del auto: ");
                    int anioAuto = pd.pedirEntero("Ingrese el año del auto: ", 1886, 2026);
                    double precioAuto = pd.pedirDecimal("Ingrese el precio del auto: $");
                    int puertasAuto = pd.pedirEntero("Ingrese el número de puertas: ", 2, 5);
                    String combustibleAuto = pd.pedirCadena("Ingrese el tipo de combustible (ej: Gasolina, Eléctrico): ");

                    // Crear objeto Auto.
                    Auto auto = new Auto(marcaAuto, modeloAuto, anioAuto, precioAuto, puertasAuto, combustibleAuto);
                    
                    // Ejecutar métodos.
                    auto.mostrarInfo();
                    auto.encender();
                    auto.tocarClaxon();
                    auto.mostrarPuertas();
                    
                    // Preguntar si aplicar descuento.
                    boolean aplicarDescAuto = pd.pedirConfirmacion("¿Desea aplicar el descuento del 10%?");
                    if (aplicarDescAuto) {
                        auto.aplicarDescuento();
                    }
                    break;
                case 2:
                    // Crear Camión usando métodos de PedirDatos.
                    System.out.println("\n--- REGISTRO DE CAMIÓN ---");
                    String marcaCamion = pd.pedirCadena("Ingrese la marca del camión: ");
                    String modeloCamion = pd.pedirCadena("Ingrese el modelo del camión: ");
                    int anioCamion = pd.pedirEntero("Ingrese el año del camión: ", 1886, 2026);
                    double precioCamion = pd.pedirDecimal("Ingrese el precio del camión: $");
                    int cargaCamion = pd.pedirEntero("Ingrese la capacidad de carga (kg): ", 100, 75500);
                    int ejesCamion = pd.pedirEntero("Ingrese el número de ejes: ", 2, 10);
                    
                    // Crear objeto Camion.
                    Camion camion = new Camion(marcaCamion, modeloCamion, anioCamion, precioCamion, cargaCamion, ejesCamion);
                    
                    // Ejecutar métodos.
                    camion.mostrarInfo();
                    camion.encender();
                    camion.cargarMercancia();
                    camion.mostrarCapacidad();
                    
                    // Preguntar si aplicar descuento.
                    boolean aplicarDescCamion = pd.pedirConfirmacion("¿Desea aplicar el descuento del 10%?");
                    if (aplicarDescCamion) {
                        camion.aplicarDescuento();
                    }
                    break;
                case 3:
                    // Mostrar total de vehículos.
                    System.out.println("\n=====================================");
                    System.out.println("Total de vehículos creados: " + Vehiculo.totalVehiculos);
                    System.out.println("=====================================");
                    break;
                case 4:
                    System.out.println("\n¡Chau! :)");
                    break;       
                }
        }while (opcion != 4);
    }
}