
package urgenciashospitalarias.Clases;

public class Factura {
 
    private double total;
    private boolean coberturaAplicada;
    private String comprobante;

    public Factura() {
        total=0;
        coberturaAplicada=false;
    }

    public void agregarCosto(double monto) {
        total+=monto;
    }  
     // Aplicar cobertura de seguro (solo una vez)
    public double aplicarCobertura(CoberturaSeguro seguro) {
        if (coberturaAplicada) {
            System.out.println("Cobertura ya aplicada, no combinable con otros descuentos.");
            return total;
        }
        coberturaAplicada = true;
        total = total * (1 - seguro.getPorcentaje() / 100);
        return total;
    }

    // Emitir comprobante electrónico
    public void emitirComprobante(String ruc, String direccion) {
        System.out.println("Factura emitida a: " + ruc + ", " + direccion + " - Total: " + total);
    }  
     public double getTotal() {
        return total;
    }
}