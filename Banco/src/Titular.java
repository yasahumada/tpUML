

public class Titular {
    private String nombre;
    private String dni;
    private CuentaBancaria cuenta; // Asociación bidireccional

    public Titular(String nombre, String dni) {
        this.nombre = nombre;
        this.dni = dni;
    }

    public void setCuenta(CuentaBancaria cuenta) {
        this.cuenta = cuenta;
    }

    public void mostrarDatos() {
        System.out.println("=== Titular ===");
        System.out.println("Nombre: " + nombre + " | DNI: " + dni);
        if (cuenta != null) {
            System.out.println("Cuenta asociada: " + cuenta.getCbu());
        }
    }
}
