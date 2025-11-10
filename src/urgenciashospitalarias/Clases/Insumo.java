
package urgenciashospitalarias.Clases;

public class Insumo {
    private String nombre;
    private String unidadMedida;
    private int stock;
    private int minimoOperativo;

    public Insumo(String nombre, String unidadMedida, int stock, int minimoOperativo) {
        this.nombre = nombre;
        this.unidadMedida = unidadMedida;
        this.stock = stock;
        this.minimoOperativo = minimoOperativo;
    }
    public String getNombre() { 
        return nombre; 
    }
    public int getStock() { 
        return stock; 
    }
    public int getMinimoOperativo() {
        return minimoOperativo; 
    }

    public void usar(int cantidad){
        if (cantidad > stock) {
            System.out.println("Stock insuficiente para" + nombre);
        }
        stock -= cantidad;
        if(stock< minimoOperativo){
            System.out.println("ALERTA: Stock de " + nombre + " por debajo del minimo operativo");
        }
    }
    public void reponer(int cantidad) {
        stock += cantidad;
        System.out.println("Se repuso "+ cantidad +" "+ unidadMedida+ "de"+ nombre);
            
        }
}
