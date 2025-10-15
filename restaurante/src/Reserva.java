public class Reserva {
    private String fecha;
    private String hora;
    private Cliente cliente; // Asociación unidireccional
    private Mesa mesa;       // Agregación

    public Reserva(String fecha, String hora, Cliente cliente, Mesa mesa) {
        this.fecha = fecha;
        this.hora = hora;
        this.cliente = cliente;
        this.mesa = mesa;
    }

    public void mostrarDatos() {
        System.out.println("=== Reserva ===");
        System.out.println("Fecha: " + fecha + " | Hora: " + hora);
        System.out.println("Cliente: " + cliente.getNombre() + " - Tel: " + cliente.getTelefono());
        System.out.println("Mesa Nº " + mesa.getNumero() + " (Capacidad: " + mesa.getCapacidad() + ")");
    }
}
