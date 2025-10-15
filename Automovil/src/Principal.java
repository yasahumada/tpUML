
public class Principal {
    public static void main(String[] args) {
        Motor motor = new Motor("Nafta", "M12345");
        Vehiculo vehiculo = new Vehiculo("ABC123", "Toyota Corolla", motor);
        Conductor conductor = new Conductor("Laura Gómez", "LZ-9876");
        vehiculo.setConductor(conductor);

        vehiculo.mostrarDatos();
        conductor.mostrarDatos();
    }
}
