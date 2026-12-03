public static Scanner sc = new Scanner(System.in);

void main() {

    entrada();

}

public static void entrada() {

    Map<String, String> jugadores = new HashMap<>();

    boolean activo = false;

    do {
        try {

            System.out.println("Introduce el nombre del jugador:");
            String nombre = sc.nextLine();
            validarNombre(nombre);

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