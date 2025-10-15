
public class Vehiculo {
    private String patente;
    private String modelo;
    private Motor motor;        
    private Conductor conductor; 

    public Vehiculo(String patente, String modelo, Motor motor) {
        this.patente = patente;
        this.modelo = modelo;
        this.motor = motor;
    }

    public String getPatente() {
        return patente;
    }

    public String getModelo() {
        return modelo;
    }

    public void setConductor(Conductor conductor) {
        this.conductor = conductor;
        conductor.setVehiculo(this);
    }

    public void mostrarDatos() {
        System.out.println("=== Vehículo ===");
        System.out.println("Patente: " + patente + " | Modelo: " + modelo);
        System.out.println("Motor: " + motor.getTipo() + " - Serie: " + motor.getNumeroSerie());
        if (conductor != null)
            System.out.println("Conductor asignado: " + conductor);
    }
}
