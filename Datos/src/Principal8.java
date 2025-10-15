
public class Principal8 {
    public static void main(String[] args) {
        Usuario usuario = new Usuario("María López", "maria@mail.com");
        Documento doc = new Documento("Contrato", "Contenido del contrato...", usuario);
        doc.mostrarDatos();
    }
}
