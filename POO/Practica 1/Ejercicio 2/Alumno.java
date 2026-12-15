public class Alumno {
    // Atributos
    private int codigo;
    private String nombre;
    private String domicilio;
    private int telefono;

    // Constructor
    public Alumno(int codigo, String nombre, String domicilio, int telefono) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.domicilio = domicilio;
        this.telefono = telefono;
    }

    // Set y Get
    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDomicilio() {
        return domicilio;
    }

    public void setDomicilio(String domicilio) {
        this.domicilio = domicilio;
    }

    public int getTelefono() {
        return telefono;
    }

    public void setTelefono(int telefono) {
        this.telefono = telefono;
    }

    // ToString
    @Override
    public String toString() {
        return "\nDatos del alumno: " + nombre +
                "\nNombre = '" + nombre + "' | Codigo = " + codigo +
                "\nDomicilio = '" + domicilio + "' | Telefono = " + telefono + "\n";
    }
}