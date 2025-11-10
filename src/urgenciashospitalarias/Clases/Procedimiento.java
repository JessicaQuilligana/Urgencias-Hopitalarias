
package urgenciashospitalarias.Clases;

import urgenciashospitalarias.enumeraciones.TipoProcedimiento;

public class Procedimiento {
    private TipoProcedimiento tipo;
    private String codigo;
    private double costo;
    private String resultado;

    public Procedimiento(TipoProcedimiento tipo, String codigo, double costo) {
        this.tipo = tipo;
        this.codigo = codigo;
        this.costo = costo;
    }
 public TipoProcedimiento getTipo() { 
     return tipo; 
    }
    public String getCodigo() {
        return codigo; 
    }
    public double getCosto() {
        return costo; 
    }
    public String getResultados() { 
        return resultado;
    }
    public void setResultados(String resultado) { 
        this.resultado = resultado; 
    }
}
