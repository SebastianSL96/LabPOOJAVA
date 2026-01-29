
public class Pelicula {

    private String titulo;
    private String genero;
    private int duracionMinutos;
    private int entradasDisponibles;

    public Pelicula(String titulo, String genero, int duracionMinutos, int entradasDisponibles) {
        this.titulo = titulo;
        this.genero = genero;
        this.duracionMinutos = duracionMinutos;
        this.entradasDisponibles = entradasDisponibles;
    }

    public boolean venderEntrada() {
        if (entradasDisponibles > 0) {
            entradasDisponibles = entradasDisponibles - 1;
            return true;
        } else {
            return false;
        }
    }

    public void mostrarInformacion() {
        System.out.println("Película: " + titulo);
        System.out.println("Género: " + genero);
        System.out.println("Duración: " + duracionMinutos + " minutos");
        System.out.println("Entradas disponibles: " + entradasDisponibles);
    }
}
