void main() {
    // Creacion de los estudios
    Estudio e1 = new Estudio("Universal","Los Angeles","USA",698230570);
    Estudio e2 = new Estudio("Warner Bros","California","USA",639683062);
    Estudio e3 = new Estudio("Walt Disney","Los Angeles","USA",623920763);
    Estudio e4 = new Estudio("Paramount","Los Angeles","USA",62163262);
    Estudio e5 = new Estudio("20Th Century Fox","Los Angeles","USA",69143774);

    // Creacion de las peliculas
    Pelicula p1 = new Pelicula("ET",1980,90,"Infantil");
    Pelicula p2 = new Pelicula("El rey leon",1994,97,"Infantil");
    Pelicula p3 = new Pelicula("Titanic",1997,180,"Romantica");
    Pelicula p4 = new Pelicula("Piratas del Caribe",2003,220,"Aventuras");
    Pelicula p5 = new Pelicula("El señor de los anillos",2003,113,"Ciencia ficcion");

    // Estudios de p1
    p1.añadirEstudios(e1); p1.añadirEstudios(e2);
    // Estudios de p2
    p2.añadirEstudios(e2);
    // Estudios de p3
    p3.añadirEstudios(e2); p3.añadirEstudios(e3);
    // Estudios de p4
    p4.añadirEstudios(e2); p4.añadirEstudios(e3); p4.añadirEstudios(e4); p4.añadirEstudios(e5);
    // Estudios de p5
    p5.añadirEstudios(e5);

    // Lista de todas las peliculas
    ArrayList<Pelicula> peliculas = new ArrayList<>();

    peliculas.add(p1);
    peliculas.add(p2);
    peliculas.add(p3);
    peliculas.add(p4);
    peliculas.add(p5);

    // Lista de todos los estudios
    ArrayList<Estudio> estudios = new ArrayList<>();

    estudios.add(e1);
    estudios.add(e2);
    estudios.add(e3);
    estudios.add(e4);
    estudios.add(e5);

    // Buscar la pelicula mas larga y mostrarla por pantalla
    Pelicula masLarga = peliculas.get(0);

    for (Pelicula p : peliculas) {
        if (p.getDuracion() > masLarga.getDuracion()) {
            masLarga = p;
        }
    }

    System.out.println("Pelicula mas larga: " + masLarga.getTitulo());
    System.out.println("Estudios que la han producido:");
    for (Estudio e : masLarga.getEstudios()) {
        System.out.println("- " + e.getNombre());
    }

    // Buscar el estudio con mas peliculas y mostrarlo por pantalla
    Estudio masCantidad = estudios.get(0);

    for (Estudio e : estudios) {
        if (e.getPeliculas().size() > masCantidad.getPeliculas().size() ) {
            masCantidad = e;
        }
    }

    System.out.println("Estudio con mas peliculas: " + masCantidad.getNombre());
}
