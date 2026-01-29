public class Reserva {

    private Pelicula pelicula;
    private Sala sala;
    private String nombreCliente;
    private boolean procesada;

    public Reserva(Pelicula pelicula, Sala sala, String nombreCliente) {
        this.pelicula = pelicula;
        this.sala = sala;
        this.nombreCliente = nombreCliente;
        this.procesada = false;
    }

    public void procesarReserva() {
        boolean entradaVendida = pelicula.venderEntrada();
        boolean asientoOcupado = sala.ocuparAsiento();

        if (entradaVendida && asientoOcupado) {
            procesada = true;
            System.out.println("Reserva procesada para " + nombreCliente);
        } else {
            System.out.println("No se pudo procesar la reserva de " + nombreCliente);
        }
    }

    public void mostrarDetalle() {
        System.out.println("Reserva del cliente: " + nombreCliente);
        System.out.println("Procesada: " + procesada);
    }
}
