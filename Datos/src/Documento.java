package compu;

public class Documento {
    private String titulo;
    private String contenido;
    private FirmaDigital firma; // Composición

    public Documento(String titulo, String contenido, Usuario usuario) {
        this.titulo = titulo;
        this.contenido = contenido;
        this.firma = new FirmaDigital("HASH123", "2025-10-15", usuario);
    }

    public void mostrarDatos() {
        System.out.println("=== Documento ===");
        System.out.println("Título: " + titulo);
        System.out.println("Contenido: " + contenido);
        System.out.println("Firma: " + firma.getCodigoHash() + " - Fecha: " + firma.getFecha());
        System.out.println("Firmado por: " + firma.getUsuario().getNombre() + " (" + firma.getUsuario().getEmail() + ")");
    }
}
