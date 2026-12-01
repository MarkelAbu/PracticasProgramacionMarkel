public static Scanner sc = new Scanner(System.in);

void main() {

    String[] asignaturasValidas = new String[8];
    asignaturasValidas = new String[]{"PROG", "LM", "ED", "BD", "I", "IPEI1", "DIGI", "SOS"};

    ArrayList<String> nombres = new ArrayList<>(2);
    arrayAlumnos(nombres);

    ArrayList<ArrayList<String>> asignaturas = new ArrayList<>(3);
    asignarAsignaturas(asignaturas, asignaturasValidas);

    ArrayList<ArrayList<Integer>> notas = new ArrayList<>(3);
    pedirNotas(nombres, asignaturas, notas);

}

public static void arrayAlumnos(ArrayList<String> nombres) {

    nombres.addAll(Arrays.asList("AlumnoUno", "AlumnoDos", "AlumnoTres"));

}

public static void asignarAsignaturas(ArrayList<ArrayList<String>> asignaturas, String[] asignaturasValidas) {

    asignaturas.add(new ArrayList<>(Arrays.asList("PROG", "LM", "ED", "BD", "I", "IPEI1", "DIGI", "SOS")));
    asignaturas.add(new ArrayList<>(Arrays.asList("PROG", "LM", "ED", "BD", "I", "IPEI1", "DIGI", "SOS")));
    asignaturas.add(new ArrayList<>(Arrays.asList("PROG", "BD")));
}

public static void pedirNotas(ArrayList<String> nombres, ArrayList<ArrayList<String>> asignaturas, ArrayList<ArrayList<Integer>> notas) {

    try {
        for (int i = 0; i < nombres.size(); i++) {

            notas.add(new ArrayList<>());

            System.out.println("Notas del Alumno: " + nombres.get(i));

            for (int n = 0; n < asignaturas.get(i).size(); n++) {
                try {
                    System.out.println("Asignatura: " + asignaturas.get(i).get(n));
                    System.out.println("Nota asignada: ");
                    int nota = sc.nextInt();
                    sc.nextLine();
                    notas.get(i).add(nota);
                } catch (Exception e) {
                    System.out.println("El dato introducido no es valido.");
                }
            }

        }
    } catch (Exception e) {
        System.out.println("Dato incorrecto. " + e.getMessage());
    }


}