
package urgenciashospitalarias.Clases;

public class Paciente {
    private String nombre;
    private CoberturaSeguro seguro;

    public Paciente(String nombre, CoberturaSeguro seguro) {
        this.nombre = nombre;
        this.seguro = seguro;
    }

    public String getNombre() { 
        return nombre; 
    }
    public CoberturaSeguro getSeguro() { 
        return seguro; 
    }
}
