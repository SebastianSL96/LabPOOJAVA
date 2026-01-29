public class MainCine {

    public static void main(String[] args) {
        // 1. Crear una película
        Pelicula pelicula = new Pelicula(
                "La Aventura Java",
                "Acción",
                120,
                3
        );

        // 2. Crear una sala
        Sala sala = new Sala(
                "Sala 1",
                "2D",
                3,
                0
        );

        // 3. Crear varias reservas
        Reserva r1 = new Reserva(pelicula, sala, "Cliente 1");
        Reserva r2 = new Reserva(pelicula, sala, "Cliente 2");
        Reserva r3 = new Reserva(pelicula, sala, "Cliente 3");
        Reserva r4 = new Reserva(pelicula, sala, "Cliente 4");

        // 4. Procesar las reservas
        r1.procesarReserva();
        r2.procesarReserva();
        r3.procesarReserva();
        r4.procesarReserva();

        System.out.println();

        // 5. Mostrar información actualizada
        pelicula.mostrarInformacion();
        System.out.println();
        sala.mostrarEstado();
        System.out.println();
        r1.mostrarDetalle();
        r2.mostrarDetalle();
        r3.mostrarDetalle();
        r4.mostrarDetalle();
    }
}
