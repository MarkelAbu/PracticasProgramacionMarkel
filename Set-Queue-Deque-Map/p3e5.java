public static Scanner sc = new Scanner(System.in);
public static String [] especies = {"perro", "gato", "conejo", "loro", "tortuga"};
public static ArrayList<String> rescatados;
public static Map<String, String> animalCuidador;
public static Deque <String > adopcion;

void main() {
    rescatados = new ArrayList<>();
    animalCuidador = new HashMap<>();
    adopcion = new ArrayDeque<>();

    menu();
}

public static void menu() {
    String ans = "";

    do {
        try {
            System.out.println("""
                    ======== REFUGIO DE ANIMALES ========
                    a) Ver especies aceptadas
                    b) Agregar nuevo animal al listado de rescatados
                    c) Asignar cuidador a animal
                    d) Pasar animal a la cola de espera de adopcion
                    e) Adoptar un animal
                    f) Lista de animales y sus cuidadores
                    g) Salir
                    """);
            ans = sc.nextLine();

            switch (ans) {
                case "a": verEspecies();
            }
        } catch (Exception e) {}
    } while (!ans.equalsIgnoreCase("g"));
}

public static void verEspecies() {
    System.out.println("Especies permitidas:");
    for (int i = 0; i < especies.length; i++) {
        System.out.println("- " + especies[i]);
    }
    System.out.println("===== === === =====");
}