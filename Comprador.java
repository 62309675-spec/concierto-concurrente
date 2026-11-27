
public class Comprador extends Thread {

    private String nombre;
    private VentaEntradas venta;

    private int comprasRealizadas;
    private int entradasConservadas;
    private int entradasDevueltas;

    private static final int LIMITE_COMPRAS = 4;

    public Comprador(String nombre, VentaEntradas venta) {

        super();

        this.nombre = nombre;
        this.venta = venta;

        this.comprasRealizadas = 0;
        this.entradasConservadas = 0;
        this.entradasDevueltas = 0;
    }

    // Comprar entradas
    public synchronized int comprar(int cantidad) {

        if (cantidad <= 0) {
            return 0;
        }

        int permitidas = LIMITE_COMPRAS - comprasRealizadas;
        int cantidadCompra = Math.min(cantidad, permitidas);

        int realizadas = 0;

        for (int i = 0; i < cantidadCompra; i++) {

            if (venta.comprarEntrada()) {

                comprasRealizadas++;
                entradasConservadas++;
                realizadas++;

                System.out.println(
                    nombre + " compró una entrada"
                );
            } else {
                break;
            }
        }

        return realizadas;
    }

    // Devolver entradas
    public synchronized boolean devolver(int cantidad) {

        if (cantidad <= 0 || cantidad > entradasConservadas) {
            System.out.println(
                nombre + " no puede devolver esa cantidad"
            );
            return false;
        }

        if (venta.cancelarCompra(cantidad)) {

            entradasConservadas -= cantidad;
            entradasDevueltas += cantidad;

            System.out.println(
                nombre + " devolvió " + cantidad + " entradas"
            );

            return true;
        }

        return false;
    }

    public synchronized int getComprasRealizadas() {
        return comprasRealizadas;
    }

    public synchronized int getEntradasConservadas() {
        return entradasConservadas;
    }

    public synchronized int getEntradasDevueltas() {
        return entradasDevueltas;
    }

    public String getNombre() {
        return nombre;
    }
}
