public class MainCafeteria {

    public static void main(String[] args) {
        // 1. Crear productos
        Producto cafe = new Producto("Café", 3.0);
        Producto te = new Producto("Té", 2.5);
        Producto pastel = new Producto("Pastel", 4.0);

        // 2. Crear pedidos
        Pedido p1 = new Pedido(1, cafe, 2);
        Pedido p2 = new Pedido(2, te, 1);
        Pedido p3 = new Pedido(3, pastel, 3);

        // 3. Crear cafetería
        Cafeteria cafeteria = new Cafeteria("Café Java");

        // 4. Agregar pedidos
        cafeteria.agregarPedido(p1);
        cafeteria.agregarPedido(p2);
        cafeteria.agregarPedido(p3);

        // 5. Entregar algunos pedidos
        p1.marcarEntregado();
        p3.marcarEntregado();

        // 6. Mostrar detalles y ventas
        cafeteria.mostrarPedidos();
        cafeteria.mostrarVentasTotales();

        System.out.println();
        cafe.mostrarInformacion();
        System.out.println();
        te.mostrarInformacion();
        System.out.println();
        pastel.mostrarInformacion();
    }
}
