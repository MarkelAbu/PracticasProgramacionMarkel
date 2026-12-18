public static Scanner sc = new Scanner(System.in);
public static Map<String, Integer> contactos = new HashMap<>();

void main() {
    menu();
}

public static void menu() {
    int ans = 0;
    do {
        try {
            System.out.println("""
                ===== MENU =====
                1) Añadir nuevo numero
                2) Borrar numero
                3) Buscar numero
                4) Borrar por nombre
                5) Buscar por nombre
                6) Salir
                """);
            ans = sc.nextInt();
            sc.nextLine();

            switch (ans) {
                case 1: añadirNumero();  break;
                case 2: borrarNumero(); break;
                case 3: buscarNumero(); break;
                case 4: borrarPorNombre(); break;
                case 5: buscarPorNombre(); break;
            }
        } catch (Exception e) {
            System.out.println("Valor incorrecto: " + e.getMessage());
        }

    } while (ans != 6);
}

public static void añadirNumero() {
    try {
        System.out.println("Introduce el nombre:");
        String nombre = sc.nextLine();
        System.out.println("Introduce el numero:");
        int numero = sc.nextInt();
        sc.nextLine();

        contactos.put(nombre, numero);
    } catch (Exception e) {}
}

public static void borrarNumero() {
    try {
        System.out.println("Introduce un numero de esta lista:");
        System.out.println(contactos.values());
        int num = sc.nextInt();
        sc.nextLine();

        if (contactos.containsValue(num)) {
            contactos.remove(num);
            if (!contactos.containsValue(num)) {
                System.out.println("Contacto suprimido correctamente");
            }
        } else {
            System.out.println("Numero no encontrado");
        }
    } catch (Exception e) {}
}

public static void buscarNumero() {}

public static void borrarPorNombre() {}

public static void buscarPorNombre() {}