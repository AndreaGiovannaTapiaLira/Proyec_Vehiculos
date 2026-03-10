public class Main {
    public static void main(String [] args) {

        // Crear objeto de la clase PedirDatos.
        PedirDatos pd = new PedirDatos();
        int opcion;

        do {
            // Menú principal.
            System.out.println("--- SISTEMA DE VEHÍCULOS ---");
            System.out.println("===============================");
            System.out.println("1. Crear Auto");
            System.out.println("2. Crear Camión");
            System.out.println("3. Mostrar total de vehículos");
            System.out.println("4. Salir");
            System.out.println("===============================");

            // Pedir opción con rango válido
            opcion = pd.pedirEntero("Seleccione una opción del menú", 1, 4);

            switch (opcion) {
                case 1:
                    // Crear Auto usando métodos de PedirDatos
        }while (opci
    }
}
