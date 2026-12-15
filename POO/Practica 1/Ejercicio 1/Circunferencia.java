public class Circunferencia {
    // Atributos
    private double radio;

    // Constructor
    public Circunferencia(double radio) {
        this.radio = radio;
    }

    // Set y Get
    public double getRadio() {
        return radio;
    }

    public void setRadio(double radio) {
        this.radio = radio;
    }

    // Metodos
    public void calcLongitud() {
        double longitud = (2 * Math.PI * radio);
        System.out.println("Longitud: " + longitud);
    }

    public void calcArea() {
        double area = (Math.PI * radio * radio);
        System.out.println("Area: " + area);
    }

    public void calcVolumen() {
        double volumen = (4 * Math.PI * radio * radio * (radio/3));
        System.out.println("Volumen: " + volumen);
    }
}
