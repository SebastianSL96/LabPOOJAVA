public class Sala {

    private String identificador;
    private String tipoSala; // 2D, 3D, IMAX...
    private int capacidadTotal;
    private int asientosOcupados;

    public Sala(String identificador, String tipoSala, int capacidadTotal, int asientosOcupados) {
        this.identificador = identificador;
        this.tipoSala = tipoSala;
        this.capacidadTotal = capacidadTotal;
        this.asientosOcupados = asientosOcupados;
    }

    public boolean ocuparAsiento() {
        if (asientosOcupados < capacidadTotal) {
            asientosOcupados = asientosOcupados + 1;
            return true;
        } else {
            return false;
        }
    }

    public void mostrarEstado() {
        System.out.println("Sala: " + identificador);
        System.out.println("Tipo: " + tipoSala);
        System.out.println("Capacidad total: " + capacidadTotal);
        System.out.println("Asientos ocupados: " + asientosOcupados);
    }
}
