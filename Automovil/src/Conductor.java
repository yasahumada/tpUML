
public class Conductor {
    private String nombre;
    private String licencia;
    private Vehiculo vehiculo; // Asociación bidireccional

    public Conductor(String nombre, String licencia) {
        this.nombre = nombre;
        this.licencia = licencia;
    }

    public void setVehiculo(Vehiculo vehiculo) {
        this.vehiculo = vehiculo;
    }

    public void mostrarDatos() {
        System.out.println("=== Conductor ===");
        System.out.println("Nombre: " + nombre + " | Licencia: " + licencia);
        if (vehiculo != null)
            System.out.println("Conduce el vehículo: " + vehiculo.getPatente() + " (" + vehiculo.getModelo() + ")");
    }
}
