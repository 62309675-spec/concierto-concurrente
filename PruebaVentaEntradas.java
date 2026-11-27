

public class PruebaVentaEntradas {

    public static void main(String[] args)
            throws InterruptedException {

        // PRUEBA 1: No comprar sin stock
        VentaEntradas ventaVacia = new VentaEntradas(0);

        if (ventaVacia.comprarEntrada()) {
            throw new AssertionError(
                "ERROR: se compro sin stock"
            );
        }

        System.out.println("PRUEBA 1: OK");

        // PRUEBA 2: No permitir stock negativo
        boolean errorDetectado = false;

        try {
            new VentaEntradas(-1);

        } catch (IllegalArgumentException e) {
            errorDetectado = true;
        }

        if (!errorDetectado) {
            throw new AssertionError(
                "ERROR: se permitio stock negativo"
            );
        }

        System.out.println("PRUEBA 2: OK");

        // PRUEBA 3: No devolver mas entradas de las conservadas
        VentaEntradas ventaDevolucion = new VentaEntradas(3);

        Comprador compradorPrueba =
                new Comprador("Comprador de prueba", ventaDevolucion);

        compradorPrueba.comprar(2);

        if (compradorPrueba.devolver(3)) {
            throw new AssertionError(
                "ERROR: se devolvieron entradas no conservadas"
            );
        }

        System.out.println("PRUEBA 3: OK");

        // PRUEBA 4: Simular las tres fases con tres compradores
        for (int intento = 1; intento <= 20; intento++) {

            VentaEntradas venta = new VentaEntradas(6);

            Comprador comprador1 =
                    new Comprador("Comprador 1", venta);

            Comprador comprador2 =
                    new Comprador("Comprador 2", venta);

            Comprador comprador3 =
                    new Comprador("Comprador 3", venta);

            // FASE 1: Compras iniciales concurrentes
            ejecutarEnParalelo(
                () -> comprador1.comprar(3),
                () -> comprador2.comprar(2),
                () -> comprador3.comprar(1)
            );

            if (venta.getEntradasDisponibles() != 0
                    || venta.getEntradasVendidas() != 6) {
                throw new AssertionError(
                    "ERROR en fase 1, simulacion " + intento
                );
            }

            // FASE 2: Devoluciones concurrentes
            ejecutarEnParalelo(
                () -> comprador1.devolver(2),
                () -> comprador2.devolver(1),
                () -> comprador3.devolver(0)
            );

            if (venta.getEntradasDisponibles() != 3
                    || venta.getEntradasVendidas() != 3) {
                throw new AssertionError(
                    "ERROR en fase 2, simulacion " + intento
                );
            }

            // FASE 3: Segunda compra concurrente
            ejecutarEnParalelo(
                () -> comprador1.comprar(1),
                () -> comprador2.comprar(1),
                () -> comprador3.comprar(1)
            );

            // Verificar resultados finales
            if (venta.getComprasRealizadas() != 9
                    || venta.getEntradasCanceladas() != 3
                    || venta.getEntradasVendidas() != 6
                    || venta.getEntradasDisponibles() != 0) {

                throw new AssertionError(
                    "ERROR en resultado final, simulacion " + intento
                );
            }

            // Verificar limite de cada comprador
            if (comprador1.getComprasRealizadas() > 4
                    || comprador2.getComprasRealizadas() > 4
                    || comprador3.getComprasRealizadas() > 4) {

                throw new AssertionError(
                    "ERROR: un comprador supero el limite"
                );
            }
        }

        System.out.println("PRUEBA 4: OK");

        System.out.println(
            "\nTODAS LAS PRUEBAS FUERON SUPERADAS"
        );
    }

    // Ejecutar tres operaciones al mismo tiempo
    private static void ejecutarEnParalelo(Runnable... operaciones)
            throws InterruptedException {

        Thread[] hilos = new Thread[operaciones.length];

        for (int i = 0; i < operaciones.length; i++) {
            hilos[i] = new Thread(operaciones[i]);
            hilos[i].start();
        }

        for (Thread hilo : hilos) {
            hilo.join();
        }
    }
}

