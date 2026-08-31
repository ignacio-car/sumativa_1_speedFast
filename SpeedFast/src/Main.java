
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        PedidoComida p1 = new PedidoComida(101, "Av. Italia 123", 20);
        PedidoEncomienda p2 = new PedidoEncomienda(102, "Av. Santa Rosa 567", 7);
        PedidoExpress p3 = new PedidoExpress(103, "Los Leones 890");

        System.out.println("=== ASIGNACIÓN DE REPARTIDORES ===");
        // Asignación automática (sobrecarga sin parámetros)
        p1.asignarRepartidor();
        p1.asignarRepartidor("Luis Díaz"); // Asignacion manual

        // Asignacion manual
        p2.asignarRepartidor("Daniela Tapia");
        p3.asignarRepartidor("Carlos Pérez");

        System.out.println("\n=== RESUMEN Y TIEMPOS ESTIMADOS ===");
        p2.mostrarResumen();

        System.out.println("\n=== PROCESO DE DESPACHO ===");
        p1.despachar();
        p2.despachar();

        System.out.println("\n=== CANCELACIÓN ===");
        p3.cancelar();

        System.out.println("\n=== HISTORIAL ===");
        // se crea un arraylist y se recorre
        List<Rastreable> historial = new ArrayList<>();
        historial.add(p1);
        historial.add(p2);

        System.out.println("Historial:");
        for (Rastreable elemento : historial) {
            elemento.verHistorial();
        }
    }
}