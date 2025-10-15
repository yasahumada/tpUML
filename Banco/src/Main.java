

public class Main {
    public static void main(String[] args) {
        Titular Titular = new Titular("Lucía Fernández", "40855222");
        CuentaBancaria cuenta = new CuentaBancaria("00112233445566778899", 250000, "CLV-9876", "2025-10-10");
        Titular titular = null;
        cuenta.setTitular(titular);

        cuenta.mostrarDatos();
        titular.mostrarDatos();
    }
}
