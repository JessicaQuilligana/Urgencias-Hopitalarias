
package urgenciashospitalarias.Clases;

import urgenciashospitalarias.enumeraciones.*;
public class Atencion {
   
    private String id;
    private Paciente paciente;
    private EstadoAtencion estado;
    private Prioridad prioridad;
    private Factura factura;
    // Vector para los elementos 
    private String [] elementos; 
    private int contador;

    public Atencion(String id, Paciente paciente) {
        this.id = id;
        this.paciente = paciente;
        this.estado= EstadoAtencion.REGISTRADA;
        this.factura=new Factura();
        this.elementos = new String[10]; 
        this.contador = 0;
    }
  //Cambiar estado 
    public boolean cambiarEstado(EstadoAtencion nuevoEstado, String motivo) {
        if (nuevoEstado == EstadoAtencion.ALTA_EMITIDA && estado != EstadoAtencion.LISTA_PARA_ALTA) {
            System.out.println("No se puede emitir Alta sin pasar por Lista Para Alta");
            return false;
        }
        if (nuevoEstado == EstadoAtencion.CANCELADA) {
            if (estado != EstadoAtencion.REGISTRADA && estado != EstadoAtencion.EN_TRIAJE) {
                System.out.println("Cancelada solo desde Registrada o En Triaje");
                return false;
            }
            if (motivo == null || motivo.equals("")) {
                System.out.println("Motivo obligatorio para cancelar la Atencion");
                return false;
            }
            agregarElemento("Atencion cancelada. Motivo: " + motivo);
        }
        estado = nuevoEstado;
        return true;
    }

    // Agregar procedimiento, medicacion, observacion, evento
    public void agregarElemento(String descripcion) {
        if (contador >= elementos.length) {
            System.out.println("No se pueden agregar mas elementos");
            return;
        }
        elementos[contador] = descripcion;
        contador++;
        System.out.println("Elemento agregado: " + descripcion);
    }

    public void agregarProcedimiento(String codigo, double costo) {
        if (estado == EstadoAtencion.EN_ATENCION) {
            System.out.println("No se puede agregar procedimientos en EnAtencion");
            return;
        }
        agregarElemento("Procedimiento: " + codigo + " $" + costo);
        factura.agregarCosto(costo);
    }

    public void agregarMedicacion(String nombre, double dosis) {
        if (estado == EstadoAtencion.EN_ATENCION) {
            System.out.println("No se puede cambiar dosis en En Atencion");
            return;
        }
        agregarElemento("Medicacion: " + nombre + " " + dosis + "mg");
    }

    public void mostrarElementos() {
        System.out.println("Elementos de la atencion:"+ id+";");
        for (int i = 0; i < contador; i++) {
            System.out.println("- " + elementos[i]);
        }
    }

    public Factura getFactura() { 
        return factura; 
        }
    public EstadoAtencion getEstado() { 
        return estado; 
        }
}