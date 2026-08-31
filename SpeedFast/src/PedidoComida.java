public class PedidoComida extends Pedido implements Despachable, Cancelable, Rastreable {

    //atributo propio de la subclase
    private int tiempoPreparacion; // atributo propio

    public PedidoComida(int id, String direccion, int tiempoPreparacion) {
        super(id, direccion);
        this.tiempoPreparacion = tiempoPreparacion;
    }

    @Override
    public int calcularTiempoEntrega() {
        // Ejemplo: 15 minutos base + tiempo de preparación
        return 15 + tiempoPreparacion;
    }

    @Override
    public void despachar() {
        System.out.println("[Comida] El pedido #" + id + " ha sido despachado.");
    }

    @Override
    public void cancelar() {
        System.out.println("Cancelando Pedido Comida #" + id + "... -> Pedido cancelado exitosamente.");
    }

    @Override
    public void verHistorial() {
        System.out.println("- PedidoComida #" + id + " – entregado por " + repartidor);
    }
}
