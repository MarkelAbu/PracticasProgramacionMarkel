void main() {
    ArrayList<Persona> personas = new ArrayList<>();

    Persona p1 = new Persona("Markel",12,8,2008,"Mi casa",01010,"Vitoria");
    Persona p2 = new Persona("Pepee",11,1,2001,"Su casa",01013,"Elche");

    personas.add(p1); personas.add(p2);

    buscarPersonaMayor(personas);
}


public static void buscarPersonaMayor(ArrayList<Persona> personas) {
    int edadMayor = 0;
    String nombreMayor = "";

    for (int i = 0; i < personas.size(); i++) {
        if (personas.get(i).getAñoNacimiento() > edadMayor) {
            edadMayor = personas.get(i).getAñoNacimiento();
            nombreMayor = personas.get(i).getNombre();
        }
    }

    System.out.println(nombreMayor + " es la persona mas mayor.");
}

// Calcular quien es mayor, programa para dos personas
public static void personaMayorEdad(Persona p1, Persona p2) {
    if (p1.getAñoNacimiento() > p2.getAñoNacimiento()) {
        System.out.println(p1.getNombre() + " es el mas mayor");
    } else if (p1.getAñoNacimiento() == p2.getAñoNacimiento()) {
        if (p1.getMesNacimiento() > p2.getMesNacimiento()) {
            System.out.println(p1.getNombre() + " es el mas mayor");
        } else if (p1.getMesNacimiento() == p2.getMesNacimiento()) {
            if (p1.getDiaNacimiento() > p2.getDiaNacimiento()) {
                System.out.println(p1.getNombre() + " es el mas mayor");
            } else if (p1.getDiaNacimiento() == p2.getDiaNacimiento()) {
                System.out.println(p1.getNombre() + " y " + p2.getNombre() + " cumplen el mismo dia");
            } else {
                System.out.println(p2.getNombre() + " es el mas mayor");
            }
        } else {
            System.out.println(p2.getNombre() + " es el mas mayor");
        }
    } else {
        System.out.println(p2.getNombre() + " es el mas mayor");
    }
}