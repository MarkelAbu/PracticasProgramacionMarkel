public static ArrayList<Double> lista;
public static Scanner sc = new Scanner(System.in);
public static double sumaTotal;
public static double valorMaximo;
public static double valorMinimo;

void main() {

    lista = new ArrayList<>();
    llenarArray();
    menu();

}

public static void llenarArray() {

    String entrada = "";
    boolean activo = false;

    System.out.println("Introduce los numeros, teclea exit para salir.");

    do {
        try {
            System.out.println("Numero:");
            entrada = sc.nextLine();
            if (entrada.equals("exit")) {
                activo = true;
            } else {
                double entradaDouble = Double.parseDouble(entrada);
                if (activo == false) {
                    lista.add(entradaDouble);
                }
            }
        } catch (NullPointerException e) {
            System.out.println("Entrada vacia: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Formato de dato incorrecto: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("ERROR en el dato introducido: " + e.getMessage());
        }
    } while (activo != true);

}

public static void menu() {

    int seleccion = 0;

    do {
        try {
            System.out.println("""
                    ===== == MENU == =====
                    1) Visualizar valores max/min
                    2) Buscar numero
                    3) Buscar y borrar numero
                    4) De ArrayList a Array
                    5) Mostrar cantidad de elementos
                    6) Insertar elemento al final
                    7) Insertar nuevo elemento
                    8) Borrar elemento
                    9) Calcular suma y media aritmetica
                    10) Fin
                    ===== == ==== == =====
                    """);
            seleccion = sc.nextInt();
            sc.nextLine();

            switch (seleccion) {
                case 1 -> visualizarMinMax();
                case 2 -> buscarNum();
                case 3 -> buscarBorrarNum();
                case 4 -> transformarArray();
                case 5 -> mostrarCantidad();
                case 6 -> insertarAlFinal();
                case 7 -> insertarNuevoElemento();
                case 8 -> borrarElemento();
                case 9 -> calcularCosas();
                case 10 -> System.out.println("Agur!");
                default -> System.out.println("Seleccion no valida");
            }
        } catch (Exception e) {
            System.out.println("Error en el dato introducido " + e.getMessage());
        }
    } while (seleccion != 10);
}

public static void visualizarMinMax() {

    valorMaximo = lista.getFirst();
    valorMinimo = lista.getFirst();

    for (int i = 1; i < lista.size(); i++) {
        if (valorMaximo < lista.get(i)) {
            valorMaximo = lista.get(i);
        } else {
            if (lista.get(i) < valorMinimo) {
                valorMinimo = lista.get(i);
            }
        }
    }

    System.out.println("Valor mas alto: " + valorMaximo);
    System.out.println("Valor mas bajo: " + valorMinimo);

}

public static void buscarNum() {

    try {
        System.out.println("Introduce el numero que buscas:");
        double entrada = sc.nextDouble();
        sc.nextLine();
        if (lista.contains(entrada)) {
            System.out.println("Tu numero esta en la lista en la posición " + (lista.indexOf(entrada)+1));
        } else {
            System.out.println("Tu numero no esta en la lista");
        }
    } catch (NumberFormatException e) {

    }

}

public static void buscarBorrarNum() {

    try {
        System.out.println("Introduce el numero que buscas:");
        double entrada = sc.nextDouble();
        sc.nextLine();
        if (lista.contains(entrada)) {
            lista.remove(entrada);
        }
        System.out.println("Numero eliminado");
    } catch (NumberFormatException e) {

    }

}

public static void transformarArray() {
    Double[] arrayNuevo ;
    arrayNuevo = lista.toArray(new Double[lista.size()]);

    System.out.println("Se ha creado un array llamado 'arrayNuevo'");
}

public static void mostrarCantidad() {

    if (lista.size() != 0) {
        System.out.println("Cantidad de elementos: " + lista.size());
    }

}

public static void insertarAlFinal() {
    double entrada = 0;

    try {
        System.out.println("Introduce el elemento que quieres añadir:");
        entrada = sc.nextDouble();
        sc.nextLine();
        lista.add(entrada);
    } catch (Exception e) {
        System.out.println("Error en el dato introducido");
    }
    if (lista.contains(entrada)) {
        int posicion = lista.indexOf(entrada)+1;
        System.out.println("Elemento añadido correctamente en la última posición. Posición: " + posicion);
    } else {
        System.out.println("Elemento no añadido");
    }

}

public static void insertarNuevoElemento() {

    double entrada = 0;
    int posicion = 0;

    try {
        System.out.println("Introduce el elemento que quieres añadir:");
        entrada = sc.nextDouble();
        sc.nextLine();
        System.out.println("En que posición lo quieres añadir?");
        posicion = sc.nextInt();
        sc.nextLine();
        posicion = posicion-1;
    } catch (NumberFormatException e) {
        System.out.println("Formato incorrecto. Elemento no añadido.");
    }

    if (posicion <= lista.size()) {
        lista.add(posicion, entrada);
    }
    if (lista.contains(entrada)) {
        int posicionFinal = lista.indexOf(entrada)+1;
        System.out.println("Elemento añadido correctamente en la posición " + posicionFinal);
    } else {
        System.out.println("Elemento no añadido");
    }

}

public static void borrarElemento() {

    int seleccion = 0;

    try {
        System.out.println("Introduce la posición del elemento que quieres eliminar:");
        seleccion = sc.nextInt();
        sc.nextLine();
        seleccion = seleccion-1;
    } catch (NumberFormatException e) {
        System.out.println("Valor incorrecto: " + e.getMessage());
    }

    lista.remove(seleccion);
    System.out.println("Elemento eliminado correctamente");

}

public static void calcularCosas() {

    double suma = 0;

    for (int i = 0; i < lista.size(); i++) {
        suma = suma + lista.get(i);
    }

    System.out.println("Suma total: " + suma);

}