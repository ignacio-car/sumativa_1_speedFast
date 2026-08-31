public abstract class Pedido {

    protected int id;
    protected String direccion;
    protected String repartidor;

    public Pedido(int id, String direccion) {
        this.id = id;
        this.direccion = direccion;
        this.repartidor = "Sin asignar";
    }

    public void mostrarResumen() {
        System.out.println("Pedido #" + id);
        System.out.println("Dirección: " + direccion);
        System.out.println("Repartidor asignado: " + repartidor);
        System.out.println("Tiempo estimado: " + calcularTiempoEntrega() + " minutos");
    }

    public void asignarRepartidor() {
        this.repartidor = "Repartidor Automático (Sistema)";
        System.out.println("Se ha asignado un repartidor automáticamente al pedido #" + id);
    }

    public void asignarRepartidor(String nombre) {
        this.repartidor = nombre;
        System.out.println("Se ha asignado manualmente a " + nombre + " al pedido #" + id);
    }

    public abstract int calcularTiempoEntrega();
}