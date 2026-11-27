

public class Main {

    public static void main(String[] args) {

        // Cantidades establecidas antes de iniciar la simulacion
        final int STOCK_INICIAL = 6;

        final int COMPRA_INICIAL_1 = 3;
        final int COMPRA_INICIAL_2 = 2;
        final int COMPRA_INICIAL_3 = 1;

        final int DEVOLUCION_1 = 2;
        final int DEVOLUCION_2 = 1;
        final int DEVOLUCION_3 = 0;

        final int SEGUNDA_COMPRA = 1;

        VentaEntradas venta = new VentaEntradas(STOCK_INICIAL);

        Comprador comprador1 = new Comprador("Comprador 1", venta);
        Comprador comprador2 = new Comprador("Comprador 2", venta);
        Comprador comprador3 = new Comprador("Comprador 3", venta);

        // FASE 1: COMPRAS INICIALES
        System.out.println("\n========== FASE 1: COMPRAS INICIALES ==========");

        ejecutarCompra(comprador1, COMPRA_INICIAL_1);
        ejecutarCompra(comprador2, COMPRA_INICIAL_2);
        ejecutarCompra(comprador3, COMPRA_INICIAL_3);

        mostrarEstado(venta);

        // FASE 2: CANCELACIONES
        System.out.println("\n========== FASE 2: CANCELACIONES ==========");

        comprador1.devolver(DEVOLUCION_1);
        comprador2.devolver(DEVOLUCION_2);
        comprador3.devolver(DEVOLUCION_3);

        mostrarEstado(venta);

        // FASE 3: SEGUNDA COMPRA
        System.out.println("\n========== FASE 3: SEGUNDA COMPRA ==========");

        ejecutarCompra(comprador1, SEGUNDA_COMPRA);
        ejecutarCompra(comprador2, SEGUNDA_COMPRA);
        ejecutarCompra(comprador3, SEGUNDA_COMPRA);

        mostrarEstado(venta);

        // RESULTADO FINAL
        System.out.println("\n========== RESULTADO FINAL ==========");

        System.out.println("Compras realizadas: "
                + venta.getComprasRealizadas());

        System.out.println("Entradas canceladas: "
                + venta.getEntradasCanceladas());

        System.out.println("Entradas vendidas netas: "
                + venta.getEntradasVendidas());

        System.out.println("Entradas disponibles: "
                + venta.getEntradasDisponibles());

        System.out.println("\nCOMPRAS POR COMPRADOR:");

        mostrarComprador(comprador1);
        mostrarComprador(comprador2);
        mostrarComprador(comprador3);
    }

    private static void ejecutarCompra(
            Comprador comprador, int cantidad) {

        comprador.comprar(cantidad);
    }

    private static void mostrarEstado(VentaEntradas venta) {

        System.out.println("\nStock disponible: "
                + venta.getEntradasDisponibles());

        System.out.println("Ventas netas: "
                + venta.getEntradasVendidas());
    }

    private static void mostrarComprador(Comprador comprador) {

        System.out.println(
                comprador.getNombre()
                + " | Compras: " + comprador.getComprasRealizadas()
                + " | Conservadas: " + comprador.getEntradasConservadas()
                + " | Devueltas: " + comprador.getEntradasDevueltas()
        );
    }
}
