
package urgenciashospitalarias.Clases;

public class Inventario {
 private String[] insumos;  
    private int contador;       

    // Constructor
    public Inventario() {
        insumos = new String[10]; 
        contador = 0;
    }

    // Metodo privado para duplicar tamaño si se llena
    private void asegurarCapacidad() {
        if (contador >= insumos.length) {
             // duplicar tamaño
            String[] nuevo = new String[insumos.length * 2];
            for (int i = 0; i < insumos.length; i++) {
                nuevo[i] = insumos[i];
            }
            insumos = nuevo;
        }
    }

    // Agregar un nuevo insumo
     public void agregarInsumo(String nombre, int stock, String unidad, int minimo) {
        asegurarCapacidad();
        insumos[contador++] = nombre + "," + stock + "," + unidad + "," + minimo;
        System.out.println("Insumo agregado: " + nombre);
    }

    // Mostrar inventario
    public void mostrarInventario() {
        System.out.println("Inventario de insumos:");
        for (int i = 0; i < contador; i++) {
            String[] partes = insumos[i].split(",");
            System.out.println("- " + partes[0] + ": " + partes[1] + " " + partes[2] + " (minimo: " + partes[3] + ")");
        }
    }
     // Usar insumo 
    public void usarInsumo(String nombre, int cantidad) {
        for (int i = 0; i < contador; i++) {
            String[] partes = insumos[i].split(",");
            if (partes[0].equals(nombre)) {
                int stock = Integer.parseInt(partes[1]);
                stock -= cantidad;
                if (stock < Integer.parseInt(partes[3])) {
                    System.out.println("ALERTA: Stock de " + nombre + " por debajo del minimo");
                }
                partes[1] = String.valueOf(stock);
                insumos[i] = String.join(",", partes);
                System.out.println("Se usaron " + cantidad + " de " + nombre);
                return;
            }
        }
        System.out.println("Insumo no encontrado: " + nombre);
    }

    // Reponer insumo
    public void reponerInsumo(String nombre, int cantidad) {
        for (int i = 0; i < contador; i++) {
            String[] partes = insumos[i].split(",");
            if (partes[0].equals(nombre)) {
                int stock = Integer.parseInt(partes[1]);
                stock += cantidad;
                partes[1] = String.valueOf(stock);
                insumos[i] = String.join(",", partes);
                System.out.println("Se repuso " + cantidad + " de " + nombre);
                return;
                }
        }
        System.out.println("Insumo no encontrado: " + nombre);
    }
}