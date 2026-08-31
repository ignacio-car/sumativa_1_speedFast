public class PedidoEncomienda extends Pedido implements Despachable, Cancelable, Rastreable {

    //atribibuto propio de la subclase
    private int distanciaKm;

    public PedidoEncomienda(int id, String direccion, int distanciaKm) {
        super(id, direccion);
        this.distanciaKm = distanciaKm;
    }

    @Override
    public int calcularTiempoEntrega() {
        // 5 minutos por cada km
        return distanciaKm * 5;
    }

    @Override
    public void despachar() {
        System.out.println("[Encomienda] Pedido #" + id + " despachado correctamente.");
    }

    @Override
    public void cancelar() {
        System.out.println("Cancelando Pedido Encomienda #" + id + "... -> Pedido cancelado exitosamente.");
    }

    @Override
    public void verHistorial() {
        System.out.println("- PedidoEncomienda #" + id + " – entregado por " + repartidor);
    }
}