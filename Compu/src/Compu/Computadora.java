package Compu;
public class Computadora {
    private String marca;
    private String numeroSerie;
    private final PlacaMadre placaMadre; // composición
    private Propietario propietario; // bidireccional

    public Computadora(String marca, String numeroSerie, String modeloPlaca, String chipsetPlaca) {
        this.marca = marca;
        this.numeroSerie = numeroSerie;
        this.placaMadre = new PlacaMadre(modeloPlaca, chipsetPlaca); // composición
    }

    public void setPropietario(Propietario propietario) {
        this.propietario = propietario;
        propietario.setComputadora(this);
    }

    @Override
    public String toString() {
        return "Computadora [marca=" + marca + ", nroSerie=" + numeroSerie + "]\n" +
               placaMadre + "\n" + propietario;
    }
}
