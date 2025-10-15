
public class Reproductor {

    // Dependencia de uso: usa Cancion como parámetro
    public void reproducir(Cancion cancion) {
        System.out.println("🎵 Reproduciendo: " + cancion.getTitulo() + 
                           " - Artista: " + cancion.getArtista().getNombre());
    }
}
