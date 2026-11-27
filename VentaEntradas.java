
public class VentaEntradas {

    private int entradasDisponibles;
    private int entradasVendidas;
    private int comprasRealizadas;
    private int entradasCanceladas;

    public VentaEntradas(int cantidad) {

        if (cantidad < 0) {
            throw new IllegalArgumentException(
                "La cantidad no puede ser negativa"
            );
        }

        this.entradasDisponibles = cantidad;
        this.entradasVendidas = 0;
        this.comprasRealizadas = 0;
        this.entradasCanceladas = 0;
    }

    // Comprar una entrada
    public synchronized boolean comprarEntrada() {

        if (entradasDisponibles <= 0) {
            return false;
        }

        entradasDisponibles--;
        entradasVendidas++;
        comprasRealizadas++;

        return true;
    }

    // Cancelar o devolver entradas
    public synchronized boolean cancelarCompra(int cantidad) {

        if (cantidad <= 0 || cantidad > entradasVendidas) {
            return false;
        }

        entradasDisponibles += cantidad;
        entradasVendidas -= cantidad;
        entradasCanceladas += cantidad;

        return true;
    }

    // Consultar entradas disponibles
    public synchronized int getEntradasDisponibles() {
        return entradasDisponibles;
    }

    // Consultar ventas netas
    public synchronized int getEntradasVendidas() {
        return entradasVendidas;
    }

    // Consultar compras realizadas
    public synchronized int getComprasRealizadas() {
        return comprasRealizadas;
    }

    // Consultar entradas canceladas
    public synchronized int getEntradasCanceladas() {
        return entradasCanceladas;
    }
}
