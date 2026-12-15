void main() {
    try {
        Scanner sc = new Scanner(System.in);

        // Recogida del dato
        System.out.println("Valor del radio:");
        int radio = sc.nextInt();
        sc.nextLine();

        // Creacion del objeto
        Circunferencia c1 = new Circunferencia(radio);

        // Ultilizar diferentes metodos creados
        c1.calcArea();
        c1.calcLongitud();
        c1.calcVolumen();
    } catch (Exception e) {System.out.println("Valor del dato incorrecto.");
    }
}