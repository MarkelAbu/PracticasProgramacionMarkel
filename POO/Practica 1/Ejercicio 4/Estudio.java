import java.time.LocalDate;
import java.util.ArrayList;

public class Estudio {
    // Atributos
    private String nombre;
    private String ciudad;
    private String direccion;
    private String direccionWeb;
    private LocalDate fechaFundacion;
    private String pais;
    private int telefono;
    private ArrayList<Pelicula> peliculas = new ArrayList<>();

    // Constructor
    public Estudio(String nombre, String ciudad, String pais, int telefono) {
        this.nombre = nombre;
        this.ciudad = ciudad;
        this.pais = pais;
        this.telefono = telefono;
    }

    // Get y Set
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCiudad() {
        return ciudad;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getDireccionWeb() {
        return direccionWeb;
    }

    public void setDireccionWeb(String direccionWeb) {
        this.direccionWeb = direccionWeb;
    }

    public LocalDate getFechaFundacion() {
        return fechaFundacion;
    }

    public void setFechaFundacion(LocalDate fechaFundacion) {
        this.fechaFundacion = fechaFundacion;
    }

    public String getPais() {
        return pais;
    }

    public void setPais(String pais) {
        this.pais = pais;
    }

    public int getTelefono() {
        return telefono;
    }

    public void setTelefono(int telefono) {
        this.telefono = telefono;
    }

    public ArrayList<Pelicula> getPeliculas() {
        return peliculas;
    }

    // Metodos
    public void añadirPelicula(Pelicula p) { peliculas.add(p); }

    // ToString

    @Override
    public String toString() {
        return "Estudio{" +
                "nombre='" + nombre + '\'' +
                ", ciudad='" + ciudad + '\'' +
                ", direccion='" + direccion + '\'' +
                ", direccionWeb='" + direccionWeb + '\'' +
                ", fechaFundacion=" + fechaFundacion +
                ", pais='" + pais + '\'' +
                ", telefono=" + telefono +
                '}';
    }
}