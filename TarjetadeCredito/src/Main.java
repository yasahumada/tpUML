public class Main {
    public static void main(String[] args) {
        Banco banco = new Banco("Banco Nación", "30-12345678-9");
        Cliente cliente = new Cliente("Alicia Ahumada", "40123456");

        TarjetaDeCredito tarjeta = new TarjetaDeCredito("1234-5678-9999-0000", "12/28", banco);
        tarjeta.setCliente(cliente);

        System.out.println(tarjeta);
    }
}
