import java.util.ArrayList;

public class Pelicula {
    // Atributos
    private String titulo;
    private int año;
    private int duracion;
    private String genero;
    private ArrayList<Estudio> estudios = new ArrayList<>();

    // Constructor
    public Pelicula(String titulo, int año, int duracion, String genero) {
        this.titulo = titulo;
        this.año = año;
        this.duracion = duracion;
        this.genero = genero;
    }

    // Get y Set
    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public int getAño() {
        return año;
    }

    public void setAño(int año) {
        this.año = año;
    }

    public int getDuracion() {
        return duracion;
    }

    public void setDuracion(int duracion) {
        this.duracion = duracion;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public ArrayList<Estudio> getEstudios() {
        return estudios;
    }

    // Metodos
    public void añadirEstudios(Estudio e) {
        estudios.add(e);
        e.añadirPelicula(this);
    }

    // ToString
    @Override
    public String toString() {
        return "Pelicula{" +
                "titulo='" + titulo + '\'' +
                ", año=" + año +
                ", duracion=" + duracion +
                ", genero='" + genero + '\'' +
                ", estudios=" + estudios +
                '}';
    }
}
