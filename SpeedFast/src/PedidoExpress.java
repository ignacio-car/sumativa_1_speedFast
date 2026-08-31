public class PedidoExpress extends Pedido implements Despachable, Cancelable, Rastreable {

    public PedidoExpress(int id, String direccion) {
        super(id, direccion);
    }

    @Override
    public int calcularTiempoEntrega() {
        // estimando que pedido deberia demorar 15 min como maximo
        return 15;
    }

    @Override
    public void despachar() {
        System.out.println("[Express] Pedido #" + id + " despachado con máxima prioridad.");
    }

    @Override
    public void cancelar() {
        System.out.println("Cancelando Pedido Express #" + id );
    }

    @Override
    public void verHistorial() {
        System.out.println("- PedidoExpress #" + id + " – entregado por " + repartidor);
    }
}