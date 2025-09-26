public class Main {
    public static void main(String[] args) {
        // Creamos la Foto (Composición)
        Foto foto = new Foto("foto_juan.jpg", "JPG");

        // Creamos el Pasaporte con su Foto
        Pasaporte pasaporte = new Pasaporte("A123456", "26/09/2025", foto);

        // Creamos el Titular
        Titular titular = new Titular("Juan Pérez", "12345678");

        // Establecemos la relación bidireccional
        pasaporte.setTitular(titular);
        titular.setPasaporte(pasaporte);

        // Mostramos la información
        System.out.println(pasaporte);
        System.out.println(titular);
    }
}
