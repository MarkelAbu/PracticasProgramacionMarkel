public static Scanner sc = new Scanner(System.in);
public static Queue <String> nombreProd = new LinkedList <>();
public static Queue <LocalDate> fechaProd = new LinkedList <>();

void main() {

    entrada();
    caducado();

}

public static void entrada() {

    boolean activo = false;

    do {
        try {
            System.out.println("Introduce el nombre del producto:");
            String nombre = sc.nextLine();
            System.out.println("Introduce la fecha de caducidad:");
            String fechaString = sc.nextLine();

            validarYSubir(nombre, fechaString);

            System.out.println("Añadir otro? (s/n)");
            String ans = sc.nextLine();

            if (ans.equalsIgnoreCase("s")) {
                System.out.println("Okey");
            } else {
                activo = true;
            }

        } catch (Exception e) {
            System.out.println("Dato introducido incorrecto: " + e.getMessage());
        }
    } while (!activo);

}

public static void validarYSubir(String nombre, String fechaString) {
    try {
        DateTimeFormatter formatoFecha = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        LocalDate fechaValida = LocalDate.parse(fechaString, formatoFecha);

        if (!nombre.trim().isEmpty() && nombre.matches("^[A-Za-záéíóúÁÉÍÓÚñÑ ]+$")) {
            nombreProd.add(nombre);
            fechaProd.add(fechaValida);
        } else {
            System.out.println("Algo ha salido mal");
        }
    } catch (Exception e) {
        System.out.println("Fecha o nombre incorrectoos: " + e.getMessage());
    }

}

public static void caducado() {
    try {
        System.out.println("Introduce la fecha para conocer los productos disponibles:");
        String fechaString = sc.nextLine();

        DateTimeFormatter formatoFecha = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        LocalDate fechaCaducidad = LocalDate.parse(fechaString, formatoFecha);

        for (int i = 0; i < fechaProd.size(); i++) {
            if (fechaCaducidad.isAfter(fechaProd.stream().toList().get(i))) {
                fechaProd.remove(fechaProd.stream().toList().get(i));
                nombreProd.remove(nombreProd.stream().toList().get(i));
            }
        }
        System.out.println(nombreProd);


    } catch (Exception e) {
        System.out.println("Error relacionado con la fecha");
    }
}