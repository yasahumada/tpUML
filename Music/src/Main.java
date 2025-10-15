

public class Main {
    public static void main(String[] args) {
        Artista artista = new Artista("Soda Stereo", "Rock Nacional");
        Cancion cancion = new Cancion("De Música Ligera", artista);
        Reproductor reproductor = new Reproductor();

        reproductor.reproducir(cancion);
    }
}
