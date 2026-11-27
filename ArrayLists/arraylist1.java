public static ArrayList<Double> lista = new ArrayList();
public static Scanner sc = new Scanner(System.in);

void main() {

    llenarArray();
    menu();

}

public static void llenarArray() {

    double entrada = 0;

    do {
        try {
            System.out.println("Introduce un numero (-1 para salir):");
            entrada = sc.nextDouble();
            sc.nextLine();
            lista.add(entrada);
        } catch (Exception e) {
            System.out.println("ERROR en el dato introducido " + e.getMessage());
        }
    } while (entrada != -1);

}

public static void menu() {

    int seleccion = 0;

    do {
        try {
            System.out.println("" +
                    "===== MENU =====\n" +
                    "1) Visualizar valores max/min\n" +
                    "2) Buscar numero\n" +
                    "3) Buscar y borrar numero\n" +
                    "4) De ArrayList a Array\n" +
                    "5) Mostrar cantidad de elementos\n" +
                    "6) Insertar elemento al final\n" +
                    "7) Insertar nuevo elemento\n" +
                    "8) Borrar elemento\n" +
                    "9) Calcular suma y media aritmetica\n" +
                    "10) Fin");
            seleccion = sc.nextInt();
            sc.nextLine();

            switch (seleccion) {
                //case 1 -> visualizarMinMax();
                //case 2 -> buscarNum();
                //case 3 -> buscarBorrarNum();
                //case 4 -> transformarArray();
                //case 5 -> mostrarCantidad();
                //case 6 -> insertarAlFinal();
                //case 7 -> insertarNuevoElemento();
                //case 8 -> borrarElemento();
                //case 9 -> calcularCosas();
                case 10 -> System.out.println("Agur!");
                default -> System.out.println("Seleccion no valida");
            }
        } catch (Exception e) {
            System.out.println("Error en el dato introducido " + e.getMessage());
        }
    } while (seleccion != 10);
}