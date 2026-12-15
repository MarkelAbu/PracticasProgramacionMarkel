public static Scanner sc = new Scanner(System.in);
public static Map<Integer, Alumno> agenda = new HashMap<>();

void main() {
    String ans = "";
    do {
        try {
            // Recoger datos
            System.out.println("Introduce el nombre del alumno:");
            String nombre = sc.nextLine();
            System.out.println("Codigo del alumno:");
            int cod = sc.nextInt();
            sc.nextLine();
            if (cod <= 0 || agenda.containsKey(cod)) {
                throw new CodigoError();
            }
            System.out.println("Direccion del alumno:");
            String direccion = sc.nextLine();
            System.out.println("Numero de telefono:");
            int telefono = sc.nextInt();
            sc.nextLine();

            // Crear alumno con sus datos
            Alumno al = new Alumno(cod, nombre, direccion, telefono);

            // Añadirlo a la agenda
            agenda.put(cod, al);

            // Posibilidad de añadir más alumnos o salir
            System.out.println("Añadir otro alumno? (si/no)");
            ans = sc.nextLine();

        } catch (CodigoError e) {
            System.out.println("Codigo inválido o ya en uso");
        } catch (Exception e) {
            System.out.println("El dato introducido es incorrecto: " + e.getMessage());
        }
    } while (!ans.equalsIgnoreCase("no"));

    menu();
}

public static void menu() {
    int num = 0;

    do {
        try {
            System.out.println("""
                    ===== REGISTRO DE ALUMNOS =====
                    1) Lista completa
                    2) Busqueda por codigo
                    3) Salir
                    """);
            num = sc.nextInt();
            sc.nextLine();

            switch (num) {
                case 1:
                    listaCodigos(); break;
                case 2:
                    busquedaCodigo(); break;
            }

        } catch (Exception e) {
        }
    } while (num != 3);
}

public static void listaCodigos() {
    System.out.println(agenda);
}

public static void busquedaCodigo() {
    try {
        System.out.println("Codigo del alumno:");
        int codigo = sc.nextInt();
        sc.nextLine();

        if (agenda.containsKey(codigo)) {
            System.out.println(agenda.get(codigo));
        } else {
            System.out.println("No existe o no se ha encontrado ningun alumno con el codigo " + codigo + " en la agenda.");
        }
    } catch (Exception e) {System.out.println("Dato introducido incorrecto");}
}