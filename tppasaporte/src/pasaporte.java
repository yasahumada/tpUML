public class Pasaporte {
    private String numero;
    private String fechaEmision;
    private Foto foto;       // composición
    private Titular titular; // asociación bidireccional

    // Constructor que usamos en Main
    public Pasaporte(String numero, String fechaEmision, Foto foto) {
        this.numero = numero;
        this.fechaEmision = fechaEmision;
        this.foto = foto;
    }

    // Getters y setters
    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public String getFechaEmision() {
        return fechaEmision;
    }

    public void setFechaEmision(String fechaEmision) {
        this.fechaEmision = fechaEmision;
    }

    public Foto getFoto() {
        return foto;
    }

    public void setFoto(Foto foto) {
        this.foto = foto;
    }

    public Titular getTitular() {
        return titular;
    }

    public void setTitular(Titular titular) {
        this.titular = titular;
    }

    @Override
    public String toString() {
        return "Pasaporte [numero=" + numero +
               ", fechaEmision=" + fechaEmision +
               ", foto=" + foto +
               ", titular=" + (titular != null ? titular.getNombre() : "Sin titular") + "]";
    }
}
