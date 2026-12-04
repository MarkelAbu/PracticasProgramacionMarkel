import javax.swing.*;

public static Scanner sc = new Scanner(System.in);
public static Map<String, String> jugadores = new HashMap<>();


void main() {

    menu();

}

public static void menu() {
    int eleccion;

    do {
        System.out.println("""
                ===== MENU =====
                1) Ver jugadores
                2) Añadir jugador
                3) Editar jugador
                4) Borrar jugador
                5) Salir
                ===== ==== =====
                """);
        eleccion = sc.nextInt();
        sc.nextLine();

        switch (eleccion) {
            case 1:
                verJugadores();
                break;
            case 2:
                entrada();
                break;
            case 3:
                edicion();
                break;
            case 4:
                borrar();
                break;
        }
    } while (eleccion != 5);

}

public static void verJugadores() {

    if (jugadores.isEmpty()) {
        System.out.println("Añade algun jugador primero");
    } else {
        System.out.println("Lista de jugadores:");
        System.out.println(jugadores);
    }
}

public static void entrada() {

    boolean activo = false;

    do {
        try {

            System.out.println("Introduce el nombre del jugador:");
            String nombre = sc.nextLine();

            System.out.println("Introduce su posición:");
            String posicion = sc.nextLine();

            if (validarNombre(nombre) && validarPosicion(posicion)) {
                jugadores.put(nombre, posicion);
            }

            System.out.println("Añadir otro? (s/n)");
            String ans = sc.nextLine();

            if (ans.equalsIgnoreCase("s")) {
                System.out.println("Okey");
            } else {
                activo = true;
            }

        } catch (Exception e) {
            System.out.println("El dato introducido es incorrecto.");
        }


    } while (activo != true);

    System.out.println(jugadores);
}

public static boolean validarNombre(String nombre) {

    return nombre != null && !nombre.trim().isEmpty() && nombre.matches("^[A-Za-záéíóúÁÉÍÓÚñÑ ]+$");

}

public static boolean validarPosicion(String posicion) {

    if (posicion == null) return false;

    String[] tipos = {"delantero", "defensa", "portero", "centrocampista"};

    for (String tipo : tipos) {
        if (posicion.equalsIgnoreCase(tipo)) {
            return true;
        }
    }
    return false;

}

public static void edicion() {

    boolean activo = false;

    do {
        try {
            if (jugadores.isEmpty()) {
                System.out.println("Añade primero a algun jugador");
                break;

            } else {
                System.out.println("Esta es la lista de jugadores, escribe el nombre del que quieras MODIFICAR:");
                System.out.println(jugadores);
                String eleccion = sc.nextLine();

                System.out.println("Introduce el nombre del jugador:");
                String nombre = sc.nextLine();

                System.out.println("Introduce su posición:");
                String posicion = sc.nextLine();

                if (validarNombre(nombre) && validarPosicion(posicion)) {
                    jugadores.remove(eleccion);
                    jugadores.put(nombre, posicion);
                }

                System.out.println(jugadores);

                System.out.println("Modificar otro? (s/n)");
                String ans = sc.nextLine();

                if (ans.equalsIgnoreCase("s")) {
                    System.out.println("Okey");
                } else {
                    activo = true;
                }
            }
        } catch (Exception e) {
            System.out.println("Dato introducido incorrecto");
        }
    } while (activo != true);

}

public static void borrar() {

    boolean activo = false;

    do {
        try {

            System.out.println("Esta es la lista de jugadores, escribe el nombre del que quieras BORRAR:");
            System.out.println(jugadores);
            String eleccion = sc.nextLine();

            if (jugadores.containsKey(eleccion)) {
                jugadores.remove(eleccion);
                System.out.println("Jugador suprimido correctamente");
            } else {
                System.out.println("Comprueba que el nombre introducido sea correcto");
            }

            System.out.println("Eliminar otro? (s/n)");
            String ans = sc.nextLine();

            if (ans.equalsIgnoreCase("s")) {
                System.out.println("Okey");
            } else {
                activo = true;
            }

        } catch (Exception e) {
            System.out.println("Dato introducido incorrecto");
        }
    } while (activo != true);


}