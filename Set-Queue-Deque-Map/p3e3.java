public static Scanner sc = new Scanner(System.in);
public static Deque <String > pila;

void main() {

    try {
    pila = new ArrayDeque<>();
    menu();
    } catch (Exception e) {
        System.out.println("Algo ha salido mal: " + e.getMessage());
    }
}

public static void menu() {
    int eleccion;

    do {
        System.out.println("""
                ===== PILA DE LIBROS =====
                1) Añadir libro
                2) Consultar libro sup.
                3) Retirar libro sup.
                4) Mostrar todos
                5) Verificar si esta vacia
                6) Salir
                ===== ==== === ==== =====
                """);
        eleccion = sc.nextInt();
        sc.nextLine();

        switch (eleccion) {
            case 1:
                añadirLibro();
                break;
            case 2:
                consultarLibro();
                break;
            case 3:
                retirarLibro();
                break;
            case 4:
                mostrarLibros();
                break;
            case 5:
                verificarCant();
                break;
        }
    } while (eleccion != 6);
}

public static void añadirLibro() {

    System.out.println("Introduce el nombre del libro:");
    String nombre = sc.nextLine();
    if (pila.contains(nombre)) {
        System.out.println("Este libro ya esta en la pila");
    } else {
        pila.addLast(nombre);
    }

}

public static void consultarLibro() {

    if (!pila.isEmpty()) {
        System.out.println(pila.peekLast());
    } else {
        System.out.println("Introduce algo a la pila primero.");
    }
}

public static void retirarLibro() {

    if (!pila.isEmpty()) {
        pila.removeLast();
        System.out.println("Libro retirado");
    } else {
        System.out.println("Introduce algo a la pila primero.");
    }
}

public static void mostrarLibros() {

    System.out.println(pila);
}

public static void verificarCant() {

    if (pila.isEmpty()) {
        System.out.println("Pila vacia");
    } else {
        System.out.println("La pila NO esta vacia");
    }
}