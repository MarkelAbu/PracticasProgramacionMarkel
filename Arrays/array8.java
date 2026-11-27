import java.util.InputMismatchException;
import java.util.Scanner;

public static Scanner sc = new Scanner(System.in);

private static double[][] notas;

void main() {
    int numAlumnos = solicitarEnteroPositivo("Número de alumnos");
    int numAsignaturas = solicitarEnteroPositivo("Número de asignaturas");

    notas = new double[numAlumnos][numAsignaturas];

    pedirNotas();
    mostrarNotas();
    mediasPorAlumno();
    mediasPorAsignatura();
    notaMaxMin();
}

// Pide un entero mayor que 0 y repite hasta que sea válido
public static int solicitarEnteroPositivo(String mensaje) {
    int n = 0;
    boolean valido = false;
    do {
        try {
            System.out.println(mensaje + ":");
            n = sc.nextInt();
            sc.nextLine();
            if (n > 0)
                valido = true;
            else
                System.out.println("Debe ser mayor que 0.");
        } catch (InputMismatchException e) {
            sc.nextLine();
            System.out.println("Eso no es un número entero.");
        }
    } while (!valido);
    return n;
}

// Pide una nota entre 0 y 10 y repite hasta que sea válida
public static double solicitarNota(String mensaje) {
    double nota = 0;
    boolean valido = false;
    do {
        try {
            System.out.println(mensaje);
            nota = sc.nextDouble();
            sc.nextLine();
            if (nota >= 0 && nota <= 10)
                valido = true;
            else
                System.out.println("La nota debe estar entre 0 y 10.");
        } catch (InputMismatchException e) {
            sc.nextLine();
            System.out.println("Eso no es un número.");
        }
    } while (!valido);
    return nota;
}

public static void pedirNotas() {
    for (int i = 0; i < notas.length; i++) {
        for (int j = 0; j < notas[i].length; j++) {
            notas[i][j] = solicitarNota("Nota del alumno " + (i + 1) + " en la asignatura " + (j + 1));
        }
    }
}

public static void mostrarNotas() {
    System.out.println("\nNotas (filas = alumnos, columnas = asignaturas):");
    for (double[] fila : notas) {
        for (double nota : fila) {
            System.out.printf("%6.2f", nota);
        }
        System.out.println();
    }
}

public static void mediasPorAlumno() {
    System.out.println("\nMedia de cada alumno:");
    for (int i = 0; i < notas.length; i++) {
        double suma = 0;
        for (int j = 0; j < notas[i].length; j++)
            suma += notas[i][j];
        System.out.printf("Alumno %d: %.2f%n", i + 1, suma / notas[i].length);
    }
}

public static void mediasPorAsignatura() {
    System.out.println("\nMedia de cada asignatura:");
    for (int j = 0; j < notas[0].length; j++) {
        double suma = 0;
        for (int i = 0; i < notas.length; i++)
            suma += notas[i][j];
        System.out.printf("Asignatura %d: %.2f%n", j + 1, suma / notas.length);
    }
}

public static void notaMaxMin() {
    double max = notas[0][0];
    double min = notas[0][0];
    for (double[] fila : notas) {
        for (double nota : fila) {
            if (nota > max) max = nota;
            if (nota < min) min = nota;
        }
    }
    System.out.printf("%nNota más alta: %.2f%nNota más baja: %.2f%n", max, min);
}