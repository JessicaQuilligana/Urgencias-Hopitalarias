
package urgenciashospitalarias.Clases;

public class CoberturaSeguro {
    private double porcentaje;
    private boolean aplicada;

    public CoberturaSeguro(double porcentaje) {
        this.porcentaje = porcentaje;
        this.aplicada = false;
    }

    public double getPorcentaje() {
        return porcentaje;
    }

    public boolean Aplicada() {
        return aplicada;
    }

    public void aplicar() {
        aplicada = true;
    }
}
