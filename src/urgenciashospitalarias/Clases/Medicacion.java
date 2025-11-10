
package urgenciashospitalarias.Clases;

public class Medicacion {
    private String nombre;
    private double dosis;
    private String indicaciones;
    public Medicacion (String nombre, double dosis, String indicaciones) {
        this.nombre = nombre;
        this.dosis = dosis;
        this.indicaciones=indicaciones;
    }

    public String getNombre() { 
        return nombre; 
    }
    public double getDosis() { 
        return dosis; 
    }
    public String getIndicaciones() { 
        return indicaciones;
    }
}   

