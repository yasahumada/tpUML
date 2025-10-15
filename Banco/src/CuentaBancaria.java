

public class CuentaBancaria {
    private String cbu;
    private double saldo;
    private ClaveSeguridad clave; // Composición
    private Titular titular;      // Asociación bidireccional

    public CuentaBancaria(String cbu, double saldo, String codigoClave, String fechaModificacion) {
        this.cbu = cbu;
        this.saldo = saldo;
        this.clave = new ClaveSeguridad(codigoClave, fechaModificacion);
    }

    public void setTitular(Titular titular) {
        this.titular = titular;
        titular.setCuenta(this);
    }

    public String getCbu() {
        return cbu;
    }

    public void mostrarDatos() {
        System.out.println("=== Cuenta Bancaria ===");
        System.out.println("CBU: " + cbu + " | Saldo: $" + saldo);
        System.out.println("Clave: " + clave.getCodigo() + " | Última modificación: " + clave.getUltimaModificacion());
        if (titular != null) {
            System.out.println("Titular: " + titular);
        }
    }
}
