

public class Principal6 {
    public static void main(String[] args) {
        Cliente cliente = new Cliente("Juan Pérez", "123456789");
        Mesa mesa = new Mesa(5, 4);
        Reserva reserva = new Reserva("2025-10-20", "21:00", cliente, mesa);
        reserva.mostrarDatos();
    }
}
