public class Persona {
    // Atributos
    private String nombre;
    private int diaNacimiento;
    private int mesNacimiento;
    private int añoNacimiento;
    private String direccion;
    private int numPostal;
    private String cuidad;

    // Constructor
    public Persona(String nombre, int diaNacimiento, int mesNacimiento, int añoNacimiento, String direccion, int numPostal, String cuidad) {
        this.nombre = nombre;
        this.diaNacimiento = diaNacimiento;
        this.mesNacimiento = mesNacimiento;
        this.añoNacimiento = añoNacimiento;
        this.direccion = direccion;
        this.numPostal = numPostal;
        this.cuidad = cuidad;
    }

    // Get y Set
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getDiaNacimiento() {
        return diaNacimiento;
    }

    public void setDiaNacimiento(int diaNacimiento) {
        this.diaNacimiento = diaNacimiento;
    }

    public int getMesNacimiento() {
        return mesNacimiento;
    }

    public void setMesNacimiento(int mesNacimiento) {
        this.mesNacimiento = mesNacimiento;
    }

    public int getAñoNacimiento() {
        return añoNacimiento;
    }

    public void setAñoNacimiento(int añoNacimiento) {
        this.añoNacimiento = añoNacimiento;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public int getNumPostal() {
        return numPostal;
    }

    public void setNumPostal(int numPostal) {
        this.numPostal = numPostal;
    }

    public String getCuidad() {
        return cuidad;
    }

    public void setCuidad(String cuidad) {
        this.cuidad = cuidad;
    }


}
